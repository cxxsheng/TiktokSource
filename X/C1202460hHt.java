package X;

import android.os.SystemClock;

/* renamed from: X.0hHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202460hHt {
    public static long LIZ;

    public static boolean LIZ() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - LIZ;
        if (j > 500) {
            LIZ = jElapsedRealtime;
            return false;
        }
        if (j < 0) {
            LIZ = 0L;
            return true;
        }
        return true;
    }
}
