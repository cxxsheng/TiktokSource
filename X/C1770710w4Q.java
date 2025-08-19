package X;

import android.os.SystemClock;

/* renamed from: X.0w4Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770710w4Q {
    public boolean LIZ;
    public long LIZIZ;

    public final boolean LIZIZ() {
        if (this.LIZ && SystemClock.elapsedRealtime() - this.LIZIZ < 1000) {
            return true;
        }
        return false;
    }

    public final void LIZ(boolean z) {
        long jElapsedRealtime;
        this.LIZ = z;
        if (z) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        this.LIZIZ = jElapsedRealtime;
    }
}
