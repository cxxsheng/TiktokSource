package X;

import android.os.SystemClock;

/* renamed from: X.10lq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19384310lq {
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LIZ = -1;
    public long LJ = -1;

    public final void LIZ() {
        this.LJ = SystemClock.elapsedRealtime();
        if (this.LIZ == -1) {
            this.LIZ = SystemClock.elapsedRealtime();
        }
    }

    public final void LIZIZ() {
        if (this.LJ >= 0.0f) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJ;
            if (jElapsedRealtime > 0) {
                this.LIZIZ += jElapsedRealtime;
            }
            this.LJ = -1L;
        }
    }

    public final void LIZJ() {
        this.LIZJ = SystemClock.elapsedRealtime() - this.LIZ;
        this.LIZLLL = this.LIZIZ;
        this.LIZ = -1L;
        this.LIZIZ = 0L;
    }
}
