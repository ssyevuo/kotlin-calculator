package org.example

fun main() {
    print("Enter your name: ")
    val name = readLine() ?: "Friend"
    println("Hello $name welcome to Kotlin")
}