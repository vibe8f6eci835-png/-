package com.hego.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class GameItem(val name: String, val count: String, val color: Color, val icon: ImageVector)
data class RoomItem(val title: String, val users: String, val tag: String, val country: String)
val DeepOrange = androidx.compose.ui.graphics.Color(0xFFFF5722)

val White70 = androidx.compose.ui.graphics.Color(0xB3FFFFFF)

@androidx.compose.runtime.Composable
fun ListTile(
    title: @androidx.compose.runtime.Composable () -> Unit,
    subtitle: (@androidx.compose.runtime.Composable () -> Unit)? = null,
    leading: (@androidx.compose.runtime.Composable () -> Unit)? = null,
    trailing: (@androidx.compose.runtime.Composable () -> Unit)? = null,
    modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier
) {
    androidx.compose.foundation.layout.Row(
        modifier = modifier,
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        if (leading != null) {
            leading()
        }
        androidx.compose.foundation.layout.Column(
            modifier = androidx.compose.ui.Modifier.weight(1f)
        ) {
            title()
            if (subtitle != null) {
                subtitle()
            }
        }
        if (trailing != null) {
            trailing()
        }
    }
}

        }
    }
}

}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                MaterialTheme(
                    colorScheme = lightColorScheme(
                        primary = Color(0xFFF57C00),
                        background = Color(0xFFF6F7FB),
                        surface = Color.White
                    )
                ) {
                    HegoMainShell()
                }
            }
        }
    }
}

@Composable
fun HegoMainShell() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var activeRoom by remember { mutableStateOf<String?>(null) }
    val ownerName = "المنشئ"
    val ownerLevel = 99
    val infiniteCoinsLabel = "∞"

    if (activeRoom != null) {
        VoiceRoomScreen(
            roomTitle = activeRoom!!,
            ownerName = ownerName,
            onLeave = { activeRoom = null }
        )
        return
    }

    Scaffold(
        containerColor = Color(0xFFF6F7FB),
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(if (selectedTab == 0) Icons.Filled.Home else Icons.Outlined.Home, null) },
                    label = { Text("الرئيسية") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(if (selectedTab == 1) Icons.Filled.Mic else Icons.Outlined.Mic, null) },
                    label = { Text("الغرف") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(if (selectedTab == 2) Icons.Filled.ChatBubble else Icons.Outlined.ChatBubbleOutline, null) },
                    label = { Text("الرسائل") }
                )
                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = { selectedTab = 3 },
                    icon = { Icon(if (selectedTab == 3) Icons.Filled.Person else Icons.Outlined.PersonOutline, null) },
                    label = { Text("حسابي") }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (selectedTab) {
                0 -> HomeScreen(
                    ownerName = ownerName,
                    ownerLevel = ownerLevel,
                    coinsLabel = infiniteCoinsLabel,
                    onOpenRoom = { activeRoom = it }
                )
                1 -> SimpleCenterScreen("غرف الدردشة الصوتية", "اختر غرفة من الرئيسية أو اضغط إنشاء")
                2 -> SimpleCenterScreen("الرسائل", "لا توجد رسائل جديدة حالياً")
                3 -> ProfileScreen(ownerName = ownerName, ownerLevel = ownerLevel, coinsLabel = infiniteCoinsLabel)
            }
        }
    }
}

@Composable
fun HomeScreen(
    ownerName: String,
    ownerLevel: Int,
    coinsLabel: String,
    onOpenRoom: (String) -> Unit
) {
    val filters = listOf("جذاب", "خصيصاً لك", "سوريا", "غرفة ألعاب")
    var selectedFilter by remember { mutableStateOf(filters.first()) }

    val games = remember {
        listOf(
            GameItem("ليدو", "1313", Color(0xFF8BC34A), Icons.Filled.Casino),
            GameItem("دومينو", "946", Color(0xFF26C6DA), Icons.Filled.GridView),
            GameItem("UNO", "457", Color(0xFF29B6F6), Icons.Filled.Style),
            GameItem("Carrom Pool", "1795", Color(0xFFFF7043), Icons.Filled.Adjust),
            GameItem("EightBall", "546", Color(0xFF42A5F5), Icons.Filled.SportsCricket),
            GameItem("Okey 101", "21", Color(0xFFFFA726), Icons.Filled.Layers),
        )
    }

    val rooms = remember {
        listOf(
            RoomItem("سهرة الشباب نورتوا", "49", "PK", "سوريا"),
            RoomItem("دردشة صوتية رايقة", "53", "VIP", "سوريا"),
            RoomItem("تحدي ليدو مباشر", "82", "ألعاب", "عام"),
            RoomItem("غرفة المنشئ الرسمية", "120", "مؤسس", "سوريا"),
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFFFE082), Color(0xFFFFF8E1), Color(0xFFF6F7FB))
                )
            ),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(contentAlignment = Alignment.BottomCenter) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFFB300)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.Person, null, tint = Color.White, modifier = Modifier.size(30.dp))
                    }
                    Surface(color = Color.DeepOrange, shape = RoundedCornerShape(10.dp)) {
                        Text(
                            "LV.$ownerLevel",
                            color = Color.White,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    shadowElevation = 2.dp,
                    modifier = Modifier.weight(1f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.MonetizationOn, null, tint = Color(0xFFFFB300))
                        Spacer(Modifier.width(6.dp))
                        Text(coinsLabel, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Spacer(Modifier.width(4.dp))
                        Text("لانهائي", fontSize = 11.sp, color = Color(0xFFF57C00))
                    }
                }

                Surface(color = Color(0xFF7E57C2), shape = RoundedCornerShape(16.dp)) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.Verified, null, tint = Color.AmberAccent, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(ownerName, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                QuickCard("التصنيفات", "الأعلى نقاطاً", listOf(Color(0xFFFFB74D), Color(0xFFFFCA28)), Icons.Filled.EmojiEvents, Modifier.weight(1f))
                QuickCard("مهمة النمو", "10x مكافآت", listOf(Color(0xFF64B5F6), Color(0xFF90CAF9)), Icons.Filled.TrendingUp, Modifier.weight(1f))
                QuickCard("الإنجازات", "مستوى $ownerLevel", listOf(Color(0xFF7E57C2), Color(0xFFAB47BC)), Icons.Filled.WorkspacePremium, Modifier.weight(1f))
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("هيا بنا نلعب", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                TextButton(onClick = { onOpenRoom("غرفة المنشئ الجديدة") }) {
                    Icon(Icons.Outlined.AddHomeWork, null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("إنشاء")
                }
            }
        }

        items(games.chunked(2)) { pair ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { g ->
                    Surface(
                        color = g.color,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(68.dp)
                            .clickable { onOpenRoom("غرفة لعبة ${g.name}") }
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(g.icon, null, tint = Color.White, modifier = Modifier.size(28.dp))
                            Spacer(Modifier.width(8.dp))
                            Column {
                                Text(g.name, color = Color.White, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(g.count, color = Color.White.copy(alpha = 0.85f), fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }

        item {
            Text("اكتشف", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filters) { f ->
                    FilterChip(
                        selected = f == selectedFilter,
                        onClick = { selectedFilter = f },
                        label = { Text(f) }
                    )
                }
            }
        }

        itemsIndexed(rooms.chunked(2)) { rowIdx, pair ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEachIndexed { colIdx, r ->
                    val grad = if ((rowIdx + colIdx) % 2 == 0) {
                        listOf(Color(0xFF455A64), Color(0xFF263238))
                    } else {
                        listOf(Color(0xFF6A1B9A), Color(0xFF311B92))
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(155.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Brush.linearGradient(grad))
                            .clickable { onOpenRoom(r.title) }
                            .padding(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(color = Color.Black.copy(alpha = 0.35f), shape = RoundedCornerShape(10.dp)) {
                                Text(r.country, color = Color.White, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                            Surface(color = Color.RedAccent, shape = RoundedCornerShape(10.dp)) {
                                Text(r.tag, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                            }
                        }
                        Column(modifier = Modifier.align(Alignment.BottomStart)) {
                            Text(r.title, color = Color.White, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                            Spacer(Modifier.height(4.dp))
                            Text("${r.users} مستمع", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickCard(
    title: String,
    subtitle: String,
    colors: List<Color>,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(76.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(Brush.horizontalGradient(colors))
            .padding(10.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(18.dp))
        }
        Text(subtitle, color = Color.White.copy(alpha = 0.85f), fontSize = 11.sp, modifier = Modifier.align(Alignment.BottomStart))
    }
}

@Composable
fun VoiceRoomScreen(roomTitle: String, ownerName: String, onLeave: () -> Unit) {
    var muted by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(roomTitle, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(16.dp))
        Text("المتحدثون • المضيف: $ownerName", color = Color.White70)
        Spacer(Modifier.weight(1f))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { muted = !muted }) {
                Icon(if (muted) Icons.Filled.MicOff else Icons.Filled.Mic, null)
                Spacer(Modifier.width(6.dp))
                Text(if (muted) "إلغاء الكتم" else "كتم")
            }
            OutlinedButton(onClick = onLeave) {
                Icon(Icons.Filled.CallEnd, null, tint = Color.RedAccent)
                Spacer(Modifier.width(6.dp))
                Text("مغادرة", color = Color.RedAccent)
            }
        }
    }
}

@Composable
fun ProfileScreen(ownerName: String, ownerLevel: Int, coinsLabel: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(88.dp).clip(CircleShape).background(Color(0xFFFFB300)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Person, null, tint = Color.White, modifier = Modifier.size(48.dp))
        }
        Spacer(Modifier.height(12.dp))
        Text(ownerName, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("مؤسس التطبيق • LV.$ownerLevel", color = Color(0xFF7E57C2), fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(20.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            ListTile(
                leading = { Icon(Icons.Filled.MonetizationOn, null, tint = Color(0xFFFFB300)) },
                title = { Text("رصيد النقاط / العملات") },
                subtitle = { Text("$coinsLabel نقطة لا نهائية") }
            )
        }
    }
}

@Composable
fun SimpleCenterScreen(title: String, subtitle: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = Color.Gray)
    }
}

private val Color.Companion.AmberAccent: Color get() = Color(0xFFFFD740)
private val Color.Companion.RedAccent: Color get() = Color(0xFFFF5252)
