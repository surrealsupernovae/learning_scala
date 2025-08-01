package Hello_world
import scala.io.StdIn.readLine

@main def hello(): Unit =
  println("hello")
  val name = readLine()
  println( "test" + name)