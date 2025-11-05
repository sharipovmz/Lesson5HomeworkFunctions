import kotlin.random.Random

fun main() {
    val maxNum = maxOfThree(2, 4, 7)
    println(maxNum)

    greetUser("Mahmudjon", true)

    println("Угадай чётное число")
    val randomNum = Random.nextInt(1,11)
    print("Это число чётное или нечётное? (четное/нечетное): ")
    val optionUser = readlnOrNull() ?: return
    if (isEven(randomNum) && optionUser.lowercase() == "четное")
        println("Вы угадали! Число $randomNum четное!")
    else if (!isEven(randomNum) && optionUser.lowercase() == "нечетное")
        println("Вы угадали! Число $randomNum нечетное!")
    else println("Неверно, число было $randomNum")
}

fun maxOfThree(a: Int, b: Int, c: Int): Int {
    val maxNum =
        if (a > b && a > c) a
        else if (b > a && b > c) b
    else c
    return maxNum
}

fun greetUser(name: String, isMorning: Boolean) {
    if (isMorning) println("Доброе утро, $name")
    else println("Добрый день, $name")
}

fun isEven(num: Int) = num % 2 == 0