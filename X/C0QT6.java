package X;

/* renamed from: X.0QT6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QT6 {
    public static int LIZ = -1;
    public static long LIZIZ;

    public static boolean LIZ(int i) {
        if (LIZ != i) {
            LIZ = i;
            LIZIZ = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ < 500) {
            return true;
        }
        LIZIZ = jCurrentTimeMillis;
        return false;
    }
}
