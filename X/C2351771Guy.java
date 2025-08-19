package X;

import java.util.Arrays;

/* renamed from: X.1Guy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351771Guy {
    public final C2351791Gv0[] LIZ;
    public int LIZIZ;
    public final C2351791Gv0[][] LIZJ;
    public final int[] LIZLLL;
    public final /* synthetic */ C2351751Guw LJ;

    public final void LIZ(int i) {
        int[] iArr = this.LIZLLL;
        if (iArr[i] == 0) {
            iArr[i] = 1;
            for (C2351791Gv0 c2351791Gv0 : this.LIZJ[i]) {
                LIZ(c2351791Gv0.LIZ.LIZIZ);
                C2351791Gv0[] c2351791Gv0Arr = this.LIZ;
                int i2 = this.LIZIZ;
                this.LIZIZ = i2 - 1;
                c2351791Gv0Arr[i2] = c2351791Gv0;
            }
            this.LIZLLL[i] = 2;
        }
    }

    public C2351771Guy(C2351751Guw c2351751Guw, C2351791Gv0[] c2351791Gv0Arr) {
        this.LJ = c2351751Guw;
        int length = c2351791Gv0Arr.length;
        this.LIZ = new C2351791Gv0[length];
        this.LIZIZ = length - 1;
        int iLJFF = c2351751Guw.LJFF() + 1;
        C2351791Gv0[][] c2351791Gv0Arr2 = new C2351791Gv0[iLJFF][];
        int[] iArr = new int[iLJFF];
        for (C2351791Gv0 c2351791Gv0 : c2351791Gv0Arr) {
            int i = c2351791Gv0.LIZ.LIZ;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < iLJFF; i2++) {
            c2351791Gv0Arr2[i2] = new C2351791Gv0[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (C2351791Gv0 c2351791Gv02 : c2351791Gv0Arr) {
            int i3 = c2351791Gv02.LIZ.LIZ;
            C2351791Gv0[] c2351791Gv0Arr3 = c2351791Gv0Arr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            c2351791Gv0Arr3[i4] = c2351791Gv02;
        }
        this.LIZJ = c2351791Gv0Arr2;
        this.LIZLLL = new int[this.LJ.LJFF() + 1];
    }
}
