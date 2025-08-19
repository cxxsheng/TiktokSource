package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WPQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WPQ {
    public static int LIZ = -1;
    public static String LIZIZ = "";
    public static long LIZJ;

    public static boolean LIZ(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LIZJ < j) {
            return true;
        }
        LIZJ = jCurrentTimeMillis;
        return false;
    }

    public static boolean LIZIZ(int i) {
        if (LIZ != i) {
            LIZ = i;
            LIZJ = 0L;
        }
        return LIZ(500L);
    }

    public static boolean LIZJ(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        if (!Intrinsics.areEqual(LIZIZ, className)) {
            LIZIZ = className;
            LIZJ = 0L;
        }
        return LIZ(1000L);
    }
}
