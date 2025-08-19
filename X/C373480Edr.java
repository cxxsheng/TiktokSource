package X;

import androidx.compose.ui.node.LayoutNode;

/* renamed from: X.0Edr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373480Edr {
    public final LayoutNode LIZ;
    public final C373470Edq LIZIZ;
    public final C373490Eds LIZJ = new C373490Eds();
    public final C392280FJn LIZLLL = new C392280FJn();
    public boolean LJ;

    public final void LIZIZ() {
        if (!this.LJ) {
            this.LIZJ.LIZ.clear();
            C373470Edq c373470Edq = this.LIZIZ;
            C392820FLp<C373450Edo> c392820FLp = c373470Edq.LIZIZ.LIZ;
            int i = c392820FLp.c;
            if (i > 0) {
                C373450Edo[] c373450EdoArr = c392820FLp.a;
                int i2 = 0;
                do {
                    c373450EdoArr[i2].LIZLLL();
                    i2++;
                } while (i2 < i);
            }
            c373470Edq.LIZIZ.LIZ.LJFF();
        }
    }

    public C373480Edr(LayoutNode layoutNode) {
        this.LIZ = layoutNode;
        this.LIZIZ = new C373470Edq(layoutNode.x.LIZIZ);
    }

    public final int LIZ(C373540Edx c373540Edx, InterfaceC373550Edy interfaceC373550Edy, boolean z) {
        boolean z2;
        int i;
        boolean z3;
        if (this.LJ) {
            return 0;
        }
        try {
            this.LJ = true;
            C373500Edt c373500EdtLIZ = this.LIZJ.LIZ(c373540Edx, interfaceC373550Edy);
            int size = c373500EdtLIZ.LIZ.size();
            for (int i2 = 0; i2 < size; i2++) {
                C373240EdT c373240EdTValueAt = c373500EdtLIZ.LIZ.valueAt(i2);
                if (c373240EdTValueAt.LIZLLL || c373240EdTValueAt.LJII) {
                    z2 = false;
                    break;
                }
            }
            z2 = true;
            int size2 = c373500EdtLIZ.LIZ.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C373240EdT c373240EdTValueAt2 = c373500EdtLIZ.LIZ.valueAt(i3);
                if (z2 || C371320EaN.LIZ(c373240EdTValueAt2)) {
                    if (c373240EdTValueAt2.LJIIIIZZ == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.LIZ.LJJIIJ(c373240EdTValueAt2.LIZJ, this.LIZLLL, z3, true);
                    if (!this.LIZLLL.isEmpty()) {
                        this.LIZIZ.LIZ(c373240EdTValueAt2.LIZ, this.LIZLLL);
                        this.LIZLLL.clear();
                    }
                }
            }
            this.LIZIZ.LIZIZ.LIZJ();
            boolean zLIZIZ = this.LIZIZ.LIZIZ(c373500EdtLIZ, z);
            int size3 = c373500EdtLIZ.LIZ.size();
            int i4 = 0;
            while (true) {
                if (i4 < size3) {
                    C373240EdT c373240EdTValueAt3 = c373500EdtLIZ.LIZ.valueAt(i4);
                    if (!(!C0EYM.LIZIZ(C371320EaN.LJFF(c373240EdTValueAt3, true), C0EYM.LIZIZ)) || !c373240EdTValueAt3.LIZIZ()) {
                        i4++;
                    } else {
                        i = 2;
                        break;
                    }
                } else {
                    i = 0;
                    break;
                }
            }
            return i | (zLIZIZ ? 1 : 0);
        } finally {
            this.LJ = false;
        }
    }
}
