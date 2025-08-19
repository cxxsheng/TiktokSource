package X;

/* renamed from: X.1Iyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405071Iyk {
    public final short[] LIZ;
    public final int LIZIZ;

    public C2405071Iyk(int i) {
        this.LIZIZ = i;
        this.LIZ = new short[1 << i];
    }

    public final int LIZ(C2405051Iyi c2405051Iyi) {
        int iLIZ = 1;
        for (int i = this.LIZIZ; i != 0; i--) {
            iLIZ = c2405051Iyi.LIZ(this.LIZ, iLIZ) + (iLIZ << 1);
        }
        return iLIZ - (1 << this.LIZIZ);
    }
}
