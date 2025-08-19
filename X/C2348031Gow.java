package X;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.1Gow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348031Gow {
    public final List<ConstraintWidget> LIZ;
    public boolean LIZIZ;
    public final int[] LIZJ;
    public final List<ConstraintWidget> LIZLLL;
    public final List<ConstraintWidget> LJ;
    public final HashSet<ConstraintWidget> LJFF;
    public final HashSet<ConstraintWidget> LJI;
    public final List<ConstraintWidget> LJII;
    public final List<ConstraintWidget> LJIIIIZZ;

    public C2348031Gow(List<ConstraintWidget> list) {
        this.LIZJ = new int[]{-1, -1};
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new HashSet<>();
        this.LJI = new HashSet<>();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LIZ = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008f A[PHI: r4
      0x008f: PHI (r4v1 boolean) = (r4v0 boolean), (r4v7 boolean) binds: [B:36:0x008c, B:33:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(androidx.constraintlayout.solver.widgets.ConstraintWidget r6) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2348031Gow.LIZJ(androidx.constraintlayout.solver.widgets.ConstraintWidget):void");
    }

    public final void LIZ(int i, ConstraintWidget constraintWidget) {
        if (i == 0) {
            this.LJFF.add(constraintWidget);
        } else {
            if (i != 1) {
                return;
            }
            this.LJI.add(constraintWidget);
        }
    }

    public C2348031Gow(List list, int i) {
        this.LIZJ = new int[]{-1, -1};
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = new HashSet<>();
        this.LJI = new HashSet<>();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LIZ = list;
        this.LIZIZ = true;
    }

    public static void LIZIZ(ArrayList arrayList, ConstraintWidget constraintWidget) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget.LJJJLL) {
            return;
        }
        arrayList.add(constraintWidget);
        constraintWidget.LJJJLL = true;
        if (constraintWidget.LJIILIIL()) {
            return;
        }
        if (constraintWidget instanceof C2347951Goo) {
            C2347951Goo c2347951Goo = (C2347951Goo) constraintWidget;
            int i = c2347951Goo.LJJLIIIJILLIZJL;
            for (int i2 = 0; i2 < i; i2++) {
                LIZIZ(arrayList, c2347951Goo.LJJLIIIJ[i2]);
            }
        }
        int length = constraintWidget.LJJII.length;
        for (int i3 = 0; i3 < length; i3++) {
            ConstraintAnchor constraintAnchor = constraintWidget.LJJII[i3].LIZLLL;
            if (constraintAnchor != null && (constraintWidget2 = constraintAnchor.LIZIZ) != constraintWidget.LJJIIJZLJL) {
                LIZIZ(arrayList, constraintWidget2);
            }
        }
    }
}
