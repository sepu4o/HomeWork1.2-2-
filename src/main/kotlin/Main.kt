package ru.netology

fun main() {
    val likes = 15376

    val lastDigit = likes % 10
    val lastTwoDigits = likes % 100

    val result = if (lastDigit == 1 && lastTwoDigits != 11) {
       println("Понравилось $likes человеку")
    } else {
     println("Понравилось $likes людям")
    }


}