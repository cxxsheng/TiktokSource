package X;

import android.os.SystemClock;

/* renamed from: X.08Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2150408Nv {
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
