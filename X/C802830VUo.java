package X;

/* renamed from: X.0VUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802830VUo {
    public static long LIZ;
    public static long LIZIZ;

    public static int LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = LIZ;
        if (j > 0) {
            jCurrentTimeMillis = (j + jCurrentTimeMillis) - LIZIZ;
        }
        return (int) (jCurrentTimeMillis / 1000);
    }
}
