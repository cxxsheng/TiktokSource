package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.vlayout.LayoutManagerHelper;

/* renamed from: X.0OBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C619390OBa extends C0OBZ {
    public int LJIILIIL;
    public boolean LJIILJJIL;

    public C619390OBa() {
        this(0, 0);
    }

    public C619390OBa(int i, int i2) {
        this.LJIIJJI = i2;
        this.LJIILIIL = i < 0 ? 0 : i;
    }

    @Override // com.bytedance.android.ec.vlayout.LayoutHelper
    public final void LIZJ(RecyclerView.State state, C619450OBg c619450OBg, LayoutManagerHelper layoutManagerHelper) {
        this.LJIILJJIL = true;
    }

    @Override // X.AbstractC594090NBs, com.bytedance.android.ec.vlayout.LayoutHelper
    public final int LJ(int i, boolean z, boolean z2, LayoutManagerHelper layoutManagerHelper) {
        boolean z3;
        int i2;
        int i3;
        if (layoutManagerHelper.getOrientation() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z) {
            if (i != this.LJIIJJI - 1) {
                return 0;
            }
            if (z3) {
                i3 = this.LJI;
            } else {
                i3 = this.LJ;
            }
            return 0 + i3;
        }
        if (i != 0) {
            return 0;
        }
        if (z3) {
            i2 = this.LJFF;
        } else {
            i2 = this.LIZLLL;
        }
        return 0 - i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01fd A[PHI: r1
      0x01fd: PHI (r1v2 boolean) = (r1v1 boolean), (r1v31 boolean) binds: [B:100:0x01f9, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e A[PHI: r1
      0x004e: PHI (r1v30 boolean) = (r1v1 boolean), (r1v31 boolean) binds: [B:100:0x01f9, B:17:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c8 A[PHI: r1 r10
      0x01c8: PHI (r1v28 int) = (r1v27 int), (r1v27 int), (r1v29 int), (r1v29 int) binds: [B:86:0x01bc, B:87:0x01be, B:80:0x01a0, B:79:0x019e] A[DONT_GENERATE, DONT_INLINE]
      0x01c8: PHI (r10v16 int) = (r10v13 int), (r10v13 int), (r10v19 int), (r10v21 int) binds: [B:86:0x01bc, B:87:0x01be, B:80:0x01a0, B:79:0x019e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cb  */
    @Override // X.C0OBZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(androidx.recyclerview.widget.RecyclerView.Recycler r20, androidx.recyclerview.widget.RecyclerView.State r21, X.C619560OBr r22, X.C619540OBp r23, com.bytedance.android.ec.vlayout.LayoutManagerHelper r24) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C619390OBa.LJIJJLI(androidx.recyclerview.widget.RecyclerView$Recycler, androidx.recyclerview.widget.RecyclerView$State, X.0OBr, X.0OBp, com.bytedance.android.ec.vlayout.LayoutManagerHelper):void");
    }
}
