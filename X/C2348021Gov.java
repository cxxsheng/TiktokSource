package X;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* renamed from: X.1Gov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348021Gov extends ConstraintWidget {
    public float LJJLIIIJ = -1.0f;
    public int LJJLIIIJILLIZJL = -1;
    public int LJJLIIIJJI = -1;
    public ConstraintAnchor LJJLIIIJJIZ = this.LJIJI;
    public int LJJLIIIJL;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean LIZIZ() {
        return true;
    }

    public C2348021Gov() {
        this.LJJIII.clear();
        this.LJJIII.add(this.LJJLIIIJJIZ);
        int length = this.LJJII.length;
        for (int i = 0; i < length; i++) {
            this.LJJII[i] = this.LJJLIIIJJIZ;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final ConstraintAnchor LJFF(ConstraintAnchor.Type type) {
        switch (C2348141Gp7.LIZ[type.ordinal()]) {
            case 1:
            case 2:
                if (this.LJJLIIIJL == 1) {
                    return this.LJJLIIIJJIZ;
                }
                break;
            case 3:
            case 4:
                if (this.LJJLIIIJL == 0) {
                    return this.LJJLIIIJJIZ;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(type.name());
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LJJI(C2348061Goz c2348061Goz) {
        if (this.LJJIIJZLJL == null) {
            return;
        }
        int iLJIIL = C2348061Goz.LJIIL(this.LJJLIIIJJIZ);
        if (this.LJJLIIIJL == 1) {
            this.LJJIJIIJIL = iLJIIL;
            this.LJJIJIL = 0;
            LJIJ(this.LJJIIJZLJL.LJI());
            LJIL(0);
            return;
        }
        this.LJJIJIIJIL = 0;
        this.LJJIJIL = iLJIIL;
        LJIL(this.LJJIIJZLJL.LJIIJ());
        LJIJ(0);
    }

    public final void LJJIFFI(int i) {
        if (this.LJJLIIIJL == i) {
            return;
        }
        this.LJJLIIIJL = i;
        this.LJJIII.clear();
        if (this.LJJLIIIJL == 1) {
            this.LJJLIIIJJIZ = this.LJIJ;
        } else {
            this.LJJLIIIJJIZ = this.LJIJI;
        }
        this.LJJIII.add(this.LJJLIIIJJIZ);
        int length = this.LJJII.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.LJJII[i2] = this.LJJLIIIJJIZ;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LIZ(C2348061Goz c2348061Goz) {
        boolean z;
        ConstraintWidget constraintWidget = this.LJJIIJZLJL;
        if (constraintWidget == null) {
            return;
        }
        ConstraintAnchor constraintAnchorLJFF = constraintWidget.LJFF(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorLJFF2 = constraintWidget.LJFF(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget2 = this.LJJIIJZLJL;
        boolean z2 = true;
        if (constraintWidget2 != null && constraintWidget2.LJJIIJ[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            z = true;
        } else {
            z = false;
        }
        if (this.LJJLIIIJL == 0) {
            constraintAnchorLJFF = constraintWidget.LJFF(ConstraintAnchor.Type.TOP);
            constraintAnchorLJFF2 = constraintWidget.LJFF(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget3 = this.LJJIIJZLJL;
            if (constraintWidget3 == null || constraintWidget3.LJJIIJ[1] != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                z2 = false;
            }
            z = z2;
        }
        if (this.LJJLIIIJILLIZJL != -1) {
            SolverVariable solverVariableLJIIIZ = c2348061Goz.LJIIIZ(this.LJJLIIIJJIZ);
            c2348061Goz.LJ(solverVariableLJIIIZ, c2348061Goz.LJIIIZ(constraintAnchorLJFF), this.LJJLIIIJILLIZJL, 6);
            if (z) {
                c2348061Goz.LJFF(c2348061Goz.LJIIIZ(constraintAnchorLJFF2), solverVariableLJIIIZ, 0, 5);
                return;
            }
            return;
        }
        if (this.LJJLIIIJJI != -1) {
            SolverVariable solverVariableLJIIIZ2 = c2348061Goz.LJIIIZ(this.LJJLIIIJJIZ);
            SolverVariable solverVariableLJIIIZ3 = c2348061Goz.LJIIIZ(constraintAnchorLJFF2);
            c2348061Goz.LJ(solverVariableLJIIIZ2, solverVariableLJIIIZ3, -this.LJJLIIIJJI, 6);
            if (!z) {
                return;
            }
            c2348061Goz.LJFF(solverVariableLJIIIZ2, c2348061Goz.LJIIIZ(constraintAnchorLJFF), 0, 5);
            c2348061Goz.LJFF(solverVariableLJIIIZ3, solverVariableLJIIIZ2, 0, 5);
            return;
        }
        if (this.LJJLIIIJ == -1.0f) {
            return;
        }
        SolverVariable solverVariableLJIIIZ4 = c2348061Goz.LJIIIZ(this.LJJLIIIJJIZ);
        SolverVariable solverVariableLJIIIZ5 = c2348061Goz.LJIIIZ(constraintAnchorLJFF);
        SolverVariable solverVariableLJIIIZ6 = c2348061Goz.LJIIIZ(constraintAnchorLJFF2);
        float f = this.LJJLIIIJ;
        C2348081Gp1 c2348081Gp1LJIIJ = c2348061Goz.LJIIJ();
        c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariableLJIIIZ4, -1.0f);
        c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariableLJIIIZ5, 1.0f - f);
        c2348081Gp1LJIIJ.LIZJ.LJFF(solverVariableLJIIIZ6, f);
        c2348061Goz.LIZJ(c2348081Gp1LJIIJ);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LIZJ(int i) {
        ConstraintWidget constraintWidget = this.LJJIIJZLJL;
        if (constraintWidget == null) {
            return;
        }
        if (this.LJJLIIIJL == 1) {
            this.LJIJI.LIZ.LJI(constraintWidget.LJIJI.LIZ, 0);
            this.LJIJJLI.LIZ.LJI(constraintWidget.LJIJI.LIZ, 0);
            int i2 = this.LJJLIIIJILLIZJL;
            if (i2 != -1) {
                this.LJIJ.LIZ.LJI(constraintWidget.LJIJ.LIZ, i2);
                this.LJIJJ.LIZ.LJI(constraintWidget.LJIJ.LIZ, this.LJJLIIIJILLIZJL);
                return;
            }
            int i3 = this.LJJLIIIJJI;
            if (i3 != -1) {
                this.LJIJ.LIZ.LJI(constraintWidget.LJIJJ.LIZ, -i3);
                this.LJIJJ.LIZ.LJI(constraintWidget.LJIJJ.LIZ, -this.LJJLIIIJJI);
                return;
            }
            float f = this.LJJLIIIJ;
            if (f == -1.0f || constraintWidget.LJJIIJ[0] != ConstraintWidget.DimensionBehaviour.FIXED) {
                return;
            }
            int i4 = (int) (constraintWidget.LJJIIZ * f);
            this.LJIJ.LIZ.LJI(constraintWidget.LJIJ.LIZ, i4);
            this.LJIJJ.LIZ.LJI(constraintWidget.LJIJ.LIZ, i4);
            return;
        }
        this.LJIJ.LIZ.LJI(constraintWidget.LJIJ.LIZ, 0);
        this.LJIJJ.LIZ.LJI(constraintWidget.LJIJ.LIZ, 0);
        int i5 = this.LJJLIIIJILLIZJL;
        if (i5 != -1) {
            this.LJIJI.LIZ.LJI(constraintWidget.LJIJI.LIZ, i5);
            this.LJIJJLI.LIZ.LJI(constraintWidget.LJIJI.LIZ, this.LJJLIIIJILLIZJL);
            return;
        }
        int i6 = this.LJJLIIIJJI;
        if (i6 != -1) {
            this.LJIJI.LIZ.LJI(constraintWidget.LJIJJLI.LIZ, -i6);
            this.LJIJJLI.LIZ.LJI(constraintWidget.LJIJJLI.LIZ, -this.LJJLIIIJJI);
            return;
        }
        float f2 = this.LJJLIIIJ;
        if (f2 == -1.0f || constraintWidget.LJJIIJ[1] != ConstraintWidget.DimensionBehaviour.FIXED) {
            return;
        }
        int i7 = (int) (constraintWidget.LJJIIZI * f2);
        this.LJIJI.LIZ.LJI(constraintWidget.LJIJI.LIZ, i7);
        this.LJIJJLI.LIZ.LJI(constraintWidget.LJIJI.LIZ, i7);
    }
}
