package X;

/* renamed from: X.0weP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1793020weP {
    public final C1793050weS[] LIZ;

    public C1793020weP(long[] jArr) {
        if (jArr != null) {
            if (jArr.length > 1) {
                this.LIZ = new C1793050weS[jArr.length / 2];
                for (int i = 1; i < jArr.length; i++) {
                    C1793050weS c1793050weS = new C1793050weS();
                    c1793050weS.LIZ = jArr[i - 1];
                    c1793050weS.LIZIZ = jArr[i];
                    c1793050weS.LIZJ = -1L;
                    this.LIZ[i / 2] = c1793050weS;
                }
            }
        }
    }
}
