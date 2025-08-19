package X;

import android.os.SystemClock;

/* renamed from: X.0KOO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KOO {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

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
