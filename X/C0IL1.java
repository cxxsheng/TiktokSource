package X;

import android.os.SystemClock;

/* renamed from: X.0IL1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IL1 {
    public int LIZ = 2;
    public int LIZIZ;
    public long LIZJ;

    public final void LIZ() {
        this.LIZIZ = 0;
        if (this.LIZ == 1) {
            this.LIZJ = SystemClock.elapsedRealtime();
        }
    }

    public final void LIZJ() {
        if (this.LIZ == 2) {
            this.LIZJ = SystemClock.elapsedRealtime();
            this.LIZ = 1;
        }
    }

    public final int LIZIZ() {
        if (this.LIZ == 1) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.LIZJ;
            int i = (int) (jElapsedRealtime - j);
            if (i >= 0 && j > 0) {
                this.LIZIZ += i;
            }
            this.LIZJ = jElapsedRealtime;
        }
        return this.LIZIZ;
    }

    public final void LIZLLL() {
        if (this.LIZ == 1) {
            this.LIZ = 2;
            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.LIZJ);
            if (iElapsedRealtime >= 0) {
                this.LIZIZ += iElapsedRealtime;
            }
        }
    }
}
