package X;

import android.os.SystemClock;

/* renamed from: X.06bI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1680506bI {
    public static long LIZ;

    public static boolean LIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - LIZ;
        LIZ = jUptimeMillis;
        if (j > 500) {
            return true;
        }
        return false;
    }
}
