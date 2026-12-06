package com.sgupta.shareui

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
