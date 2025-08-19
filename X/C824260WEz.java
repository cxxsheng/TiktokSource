package X;

import android.os.SystemClock;

/* renamed from: X.0WEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824260WEz {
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
