package com.example.musicplayer.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.musicplayer.R


val CenturyGothic = FontFamily(
    Font(R.font.gothic_regular),
    Font(R.font.gothic_bold, FontWeight.Bold)
)

// Set of Material typography styles to start with
val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 27.sp,
        color = AquaTertiary
    ),
    displayMedium = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        color = TextLight
    ),
    titleLarge = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
    ),
    titleMedium = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
    ),
    titleSmall = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        color = TextMuted
    ),
    labelMedium = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        color = TextLight
    ),
    labelSmall = TextStyle(
        fontFamily = CenturyGothic,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        color = AquaTertiary
    ),
)