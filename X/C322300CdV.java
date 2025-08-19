package X;

/* renamed from: X.0CdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322300CdV {
    public static int LIZ = -1;
    public static long LIZIZ;

    public static boolean LIZ(int i, long j) {
        if (LIZ != i) {
            LIZ = i;
            LIZIZ = 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZIZ < j) {
            return true;
        }
        LIZIZ = jCurrentTimeMillis;
        return false;
    }
}
