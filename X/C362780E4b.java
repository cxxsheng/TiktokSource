package X;

/* renamed from: X.0E4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362780E4b {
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
