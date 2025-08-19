package X;

/* renamed from: X.06TT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06TT {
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
