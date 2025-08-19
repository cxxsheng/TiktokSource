package X;

import android.os.SystemClock;
import com.bytedance.keva.Keva;

/* renamed from: X.0XOP, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOP {
    public static C0XOT LIZ;
    public static Keva LIZIZ;

    public static C0XOT LIZ() {
        C0XOT c0xot = LIZ;
        long j = -1;
        if (c0xot != null && c0xot.LJ >= 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C0XOT c0xot2 = LIZ;
            if (c0xot2 != null) {
                j = c0xot2.LJ;
            }
            if (jElapsedRealtime - j <= C0XOL.LIZIZ.LJFF() * 1000) {
                return LIZ;
            }
            return null;
        }
        return null;
    }
}
