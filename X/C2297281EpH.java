package X;

import java.util.Arrays;

/* renamed from: X.1EpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297281EpH {
    public int LIZ = 1;
    public final C2297261EpF LIZIZ;
    public C2297261EpF LIZJ;
    public C2297261EpF LIZLLL;
    public int LJ;
    public int LJFF;
    public final boolean LJI;
    public final int[] LJII;

    public final void LIZ() {
        this.LIZ = 1;
        this.LIZJ = this.LIZIZ;
        this.LJFF = 0;
    }

    public final boolean LIZIZ() {
        C2297321EpL c2297321EpLLIZJ = this.LIZJ.LIZIZ.LIZJ();
        int iLIZ = c2297321EpLLIZJ.LIZ(6);
        if ((iLIZ != 0 && c2297321EpLLIZJ.LIZIZ.get(iLIZ + c2297321EpLLIZJ.LIZ) != 0) || this.LJ == 65039) {
            return true;
        }
        if (this.LJI) {
            if (this.LJII == null) {
                return true;
            }
            if (Arrays.binarySearch(this.LJII, this.LIZJ.LIZIZ.LIZ(0)) < 0) {
                return true;
            }
        }
        return false;
    }

    public C2297281EpH(C2297261EpF c2297261EpF, boolean z, int[] iArr) {
        this.LIZIZ = c2297261EpF;
        this.LIZJ = c2297261EpF;
        this.LJI = z;
        this.LJII = iArr;
    }
}
