package X;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1Gos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347991Gos extends C2347971Goq {
    public boolean LJJLIIIJILLIZJL;
    public C2348121Gp5 LJJLIIIJJIZ;
    public final C2348061Goz LJJLIIIJJI = new C2348061Goz();
    public int LJJLIIIJL = 0;
    public int LJJLIIIJLJLI = 0;
    public C2348111Gp4[] LJJLIIIJLLLLLLLZ = new C2348111Gp4[4];
    public C2348111Gp4[] LJJLIIJ = new C2348111Gp4[4];
    public final List<C2348031Gow> LJJLIL = new ArrayList();
    public boolean LJJLJ = false;
    public boolean LJJLJLI = false;
    public boolean LJJLL = false;
    public int LJJZ = 0;
    public int LJJZZI = 0;
    public int LJJZZIII = 7;
    public boolean LJL = false;
    public boolean LJLI = false;
    public boolean LJLIIIL = false;

    @Override // X.C2347971Goq, androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LJIILJJIL() {
        this.LJJLIIIJJI.LJIILLIIL();
        ((ArrayList) this.LJJLIL).clear();
        this.LJL = false;
        super.LJIILJJIL();
    }

    public final void LJJIIJZLJL() {
        C2348051Goy c2348051Goy = LJFF(ConstraintAnchor.Type.LEFT).LIZ;
        C2348051Goy c2348051Goy2 = LJFF(ConstraintAnchor.Type.TOP).LIZ;
        c2348051Goy.LJIIJ(null, 0.0f);
        c2348051Goy2.LJIIJ(null, 0.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x01e8, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01eb, code lost:
    
        if (r12 >= r2.LJIIIIZZ) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01ed, code lost:
    
        r0 = r2.LJ[r12];
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f1, code lost:
    
        r0.LIZ.LIZLLL = r0.LIZIZ;
        r12 = r12 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0206, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x026e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0332  */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.constraintlayout.solver.widgets.ConstraintWidget] */
    @Override // X.C2347971Goq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI() {
        /*
            Method dump skipped, instructions count: 1117
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2347991Gos.LJJIFFI():void");
    }

    public final boolean LJJIIJ(int i) {
        if ((this.LJJZZIII & i) == i) {
            return true;
        }
        return false;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LIZJ(int i) {
        super.LIZJ(i);
        int size = this.LJJLIIIJ.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.LJJLIIIJ.get(i2).LIZJ(i);
        }
    }

    public final void LJJIII(C2348061Goz c2348061Goz) {
        LIZ(c2348061Goz);
        int size = this.LJJLIIIJ.size();
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = this.LJJLIIIJ.get(i);
            if (constraintWidget instanceof C2347991Gos) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.LJJIIJ;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour3) {
                    constraintWidget.LJIJI(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    constraintWidget.LJIJJLI(ConstraintWidget.DimensionBehaviour.FIXED);
                }
                constraintWidget.LIZ(c2348061Goz);
                if (dimensionBehaviour == dimensionBehaviour3) {
                    constraintWidget.LJIJI(dimensionBehaviour);
                }
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    constraintWidget.LJIJJLI(dimensionBehaviour2);
                }
            } else {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.LJJIIJ[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour4 != dimensionBehaviour5 && constraintWidget.LJJIIJ[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    int i2 = constraintWidget.LJIJ.LJ;
                    int iLJIIJ = LJIIJ() - constraintWidget.LJIJJ.LJ;
                    ConstraintAnchor constraintAnchor = constraintWidget.LJIJ;
                    constraintAnchor.LJIIIIZZ = c2348061Goz.LJIIIZ(constraintAnchor);
                    ConstraintAnchor constraintAnchor2 = constraintWidget.LJIJJ;
                    constraintAnchor2.LJIIIIZZ = c2348061Goz.LJIIIZ(constraintAnchor2);
                    c2348061Goz.LIZLLL(constraintWidget.LJIJ.LJIIIIZZ, i2);
                    c2348061Goz.LIZLLL(constraintWidget.LJIJJ.LJIIIIZZ, iLJIIJ);
                    constraintWidget.LIZ = 2;
                    constraintWidget.LJJIJIIJIL = i2;
                    int i3 = iLJIIJ - i2;
                    constraintWidget.LJJIIZ = i3;
                    int i4 = constraintWidget.LJJJJ;
                    if (i3 < i4) {
                        constraintWidget.LJJIIZ = i4;
                    }
                }
                if (this.LJJIIJ[1] != dimensionBehaviour5 && constraintWidget.LJJIIJ[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                    int i5 = constraintWidget.LJIJI.LJ;
                    int iLJI = LJI() - constraintWidget.LJIJJLI.LJ;
                    ConstraintAnchor constraintAnchor3 = constraintWidget.LJIJI;
                    constraintAnchor3.LJIIIIZZ = c2348061Goz.LJIIIZ(constraintAnchor3);
                    ConstraintAnchor constraintAnchor4 = constraintWidget.LJIJJLI;
                    constraintAnchor4.LJIIIIZZ = c2348061Goz.LJIIIZ(constraintAnchor4);
                    c2348061Goz.LIZLLL(constraintWidget.LJIJI.LJIIIIZZ, i5);
                    c2348061Goz.LIZLLL(constraintWidget.LJIJJLI.LJIIIIZZ, iLJI);
                    if (constraintWidget.LJJJIL > 0 || constraintWidget.LJJJJLL == 8) {
                        ConstraintAnchor constraintAnchor5 = constraintWidget.LJIL;
                        constraintAnchor5.LJIIIIZZ = c2348061Goz.LJIIIZ(constraintAnchor5);
                        c2348061Goz.LIZLLL(constraintWidget.LJIL.LJIIIIZZ, constraintWidget.LJJJIL + i5);
                    }
                    constraintWidget.LIZIZ = 2;
                    constraintWidget.LJJIJIL = i5;
                    int i6 = iLJI - i5;
                    constraintWidget.LJJIIZI = i6;
                    int i7 = constraintWidget.LJJJJI;
                    if (i6 < i7) {
                        constraintWidget.LJJIIZI = i7;
                    }
                }
                constraintWidget.LIZ(c2348061Goz);
            }
        }
        if (this.LJJLIIIJL > 0) {
            C2348011Gou.LIZ(this, c2348061Goz, 0);
        }
        if (this.LJJLIIIJLJLI > 0) {
            C2348011Gou.LIZ(this, c2348061Goz, 1);
        }
    }

    public final void LJJII(int i, ConstraintWidget constraintWidget) {
        if (i == 0) {
            int i2 = this.LJJLIIIJL + 1;
            C2348111Gp4[] c2348111Gp4Arr = this.LJJLIIJ;
            if (i2 >= c2348111Gp4Arr.length) {
                this.LJJLIIJ = (C2348111Gp4[]) Arrays.copyOf(c2348111Gp4Arr, c2348111Gp4Arr.length * 2);
            }
            C2348111Gp4[] c2348111Gp4Arr2 = this.LJJLIIJ;
            int i3 = this.LJJLIIIJL;
            c2348111Gp4Arr2[i3] = new C2348111Gp4(constraintWidget, 0, this.LJJLIIIJILLIZJL);
            this.LJJLIIIJL = i3 + 1;
            return;
        }
        if (i != 1) {
            return;
        }
        int i4 = this.LJJLIIIJLJLI + 1;
        C2348111Gp4[] c2348111Gp4Arr3 = this.LJJLIIIJLLLLLLLZ;
        if (i4 >= c2348111Gp4Arr3.length) {
            this.LJJLIIIJLLLLLLLZ = (C2348111Gp4[]) Arrays.copyOf(c2348111Gp4Arr3, c2348111Gp4Arr3.length * 2);
        }
        C2348111Gp4[] c2348111Gp4Arr4 = this.LJJLIIIJLLLLLLLZ;
        int i5 = this.LJJLIIIJLJLI;
        c2348111Gp4Arr4[i5] = new C2348111Gp4(constraintWidget, 1, this.LJJLIIIJILLIZJL);
        this.LJJLIIIJLJLI = i5 + 1;
    }
}
