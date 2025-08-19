package X;

/* renamed from: X.1Iyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public class C2405041Iyh {
    public final short[] LIZ = new short[2];
    public final C2405071Iyk[] LIZIZ = new C2405071Iyk[16];
    public final C2405071Iyk[] LIZJ = new C2405071Iyk[16];
    public final C2405071Iyk LIZLLL = new C2405071Iyk(8);
    public int LJ = 0;

    public final void LIZJ() {
        C2405051Iyi.LIZIZ(this.LIZ);
        for (int i = 0; i < this.LJ; i++) {
            C2405051Iyi.LIZIZ(this.LIZIZ[i].LIZ);
            C2405051Iyi.LIZIZ(this.LIZJ[i].LIZ);
        }
        C2405051Iyi.LIZIZ(this.LIZLLL.LIZ);
    }

    public final void LIZ(int i) {
        while (true) {
            int i2 = this.LJ;
            if (i2 < i) {
                this.LIZIZ[i2] = new C2405071Iyk(3);
                this.LIZJ[this.LJ] = new C2405071Iyk(3);
                this.LJ++;
            } else {
                return;
            }
        }
    }

    public final int LIZIZ(C2405051Iyi c2405051Iyi, int i) {
        int iLIZ;
        if (c2405051Iyi.LIZ(this.LIZ, 0) == 0) {
            return this.LIZIZ[i].LIZ(c2405051Iyi);
        }
        if (c2405051Iyi.LIZ(this.LIZ, 1) == 0) {
            iLIZ = this.LIZJ[i].LIZ(c2405051Iyi);
        } else {
            iLIZ = this.LIZLLL.LIZ(c2405051Iyi) + 8;
        }
        return iLIZ + 8;
    }
}
