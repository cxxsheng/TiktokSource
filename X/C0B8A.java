package X;

import android.os.SystemClock;

/* renamed from: X.0B8A, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B8A {
    public static long LIZ;

    public static boolean LIZ() {
        if (SystemClock.elapsedRealtime() - LIZ < 1000) {
            return false;
        }
        LIZ = SystemClock.elapsedRealtime();
        return true;
    }
}
