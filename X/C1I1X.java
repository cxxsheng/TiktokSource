package X;

import android.os.SystemClock;

/* renamed from: X.1I1X, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I1X {
    public static int LJIIL;
    public static C1I1X LJIILIIL;
    public C1I1X LIZ;
    public int LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public C03XO LJ;
    public boolean LJFF;
    public long LJI;
    public final C13BW LJII = new C13BW();
    public int LJIIIIZZ;
    public int LJIIIZ;
    public long LJIIJ;
    public int LJIIJJI;

    public final String toString() {
        return "[Sampler]:" + this.LIZIZ + " sc: " + this.LIZJ + " to: " + this.LIZLLL + " df: " + this.LJIIJJI + " " + this.LJII;
    }

    public final void LIZ(boolean z) {
        float f;
        if (this.LJ != null) {
            C13BW c13bw = this.LJII;
            c13bw.LIZ = this.LJIIIIZZ;
            c13bw.LIZIZ = this.LJIIIZ;
            int i = C1I1U.LIZJ().LJFF;
            long j = this.LJIIJ;
            int i2 = this.LJIIJJI;
            float f2 = (j * i) / 1000.0f;
            float f3 = 0.0f;
            if (f2 <= 0.0f) {
                f = 0.0f;
            } else {
                f = i2 / f2;
            }
            C13BW c13bw2 = this.LJII;
            float f4 = i;
            float f5 = (1.0f - f) * f4;
            if (f5 >= 0.0f) {
                if (f5 > f4) {
                    f3 = f4;
                } else {
                    f3 = f5;
                }
            }
            c13bw2.LIZJ = C1268570j0W.LIZ(f3);
            this.LJII.LIZLLL = C1268570j0W.LIZ(f);
            C13BW c13bw3 = this.LJII;
            c13bw3.LJ = this.LJIIJ;
            c13bw3.LJFF = SystemClock.elapsedRealtime() - this.LJI;
            this.LJ.LIZ(z, this.LJII);
        }
        this.LJFF = false;
        this.LIZIZ = 0;
        this.LIZJ = "";
        this.LIZLLL = 0L;
        this.LJI = 0L;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0;
        this.LJIIJJI = 0;
        this.LJIIJ = 0L;
        this.LJ = null;
        int i3 = LJIIL;
        if (i3 < 4) {
            this.LIZ = LJIILIIL;
            LJIILIIL = this;
            LJIIL = i3 + 1;
        }
    }
}
