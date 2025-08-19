package X;

import android.os.SystemClock;

/* renamed from: X.0YTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879120YTz {
    public final int LIZ = 1;
    public long LIZIZ;
    public final long LIZJ;

    static {
        new Object() { // from class: X.0YU1
        };
    }

    public C879120YTz() {
        this.LIZJ = 17L;
        this.LIZJ = 17L;
    }

    public final boolean LIZ() {
        if (this.LIZ != 0 && this.LIZJ > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - this.LIZIZ < this.LIZJ) {
                return true;
            }
            this.LIZIZ = jUptimeMillis;
            return false;
        }
        return false;
    }
}
