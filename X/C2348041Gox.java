package X;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: X.1Gox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348041Gox extends C2347951Goo {
    public int LJJLIIIJJI;
    public final ArrayList<C2348051Goy> LJJLIIIJJIZ = new ArrayList<>(4);
    public boolean LJJLIIIJL = true;

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final boolean LIZIZ() {
        return true;
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LJIILL() {
        super.LJIILL();
        this.LJJLIIIJJIZ.clear();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LJIIZILJ() {
        C2348051Goy c2348051Goy;
        float f;
        int i = this.LJJLIIIJJI;
        float f2 = Float.MAX_VALUE;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    } else {
                        c2348051Goy = this.LJIJJLI.LIZ;
                    }
                } else {
                    c2348051Goy = this.LJIJI.LIZ;
                }
            } else {
                c2348051Goy = this.LJIJJ.LIZ;
            }
            f2 = 0.0f;
        } else {
            c2348051Goy = this.LJIJ.LIZ;
        }
        int size = this.LJJLIIIJJIZ.size();
        C2348051Goy c2348051Goy2 = null;
        for (int i2 = 0; i2 < size; i2++) {
            C2348051Goy c2348051Goy3 = this.LJJLIIIJJIZ.get(i2);
            if (c2348051Goy3.LIZIZ != 1) {
                return;
            }
            int i3 = this.LJJLIIIJJI;
            if (i3 != 0 && i3 != 2) {
                f = c2348051Goy3.LJI;
                if (f > f2) {
                    c2348051Goy2 = c2348051Goy3.LJFF;
                    f2 = f;
                }
            } else {
                f = c2348051Goy3.LJI;
                if (f < f2) {
                    c2348051Goy2 = c2348051Goy3.LJFF;
                    f2 = f;
                }
            }
        }
        c2348051Goy.LJFF = c2348051Goy2;
        c2348051Goy.LJI = f2;
        c2348051Goy.LIZIZ();
        int i4 = this.LJJLIIIJJI;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        return;
                    }
                    this.LJIJI.LIZ.LJIIJ(c2348051Goy2, f2);
                    return;
                }
                this.LJIJJLI.LIZ.LJIIJ(c2348051Goy2, f2);
                return;
            }
            this.LJIJ.LIZ.LJIIJ(c2348051Goy2, f2);
            return;
        }
        this.LJIJJ.LIZ.LJIIJ(c2348051Goy2, f2);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LIZJ(int i) {
        C2348051Goy c2348051Goy;
        C2348051Goy c2348051Goy2;
        ConstraintWidget constraintWidget = this.LJJIIJZLJL;
        if (constraintWidget == null || !((C2347991Gos) constraintWidget).LJJIIJ(2)) {
            return;
        }
        int i2 = this.LJJLIIIJJI;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    } else {
                        c2348051Goy = this.LJIJJLI.LIZ;
                    }
                } else {
                    c2348051Goy = this.LJIJI.LIZ;
                }
            } else {
                c2348051Goy = this.LJIJJ.LIZ;
            }
        } else {
            c2348051Goy = this.LJIJ.LIZ;
        }
        c2348051Goy.LJII = 5;
        if (i2 != 0 && i2 != 1) {
            this.LJIJ.LIZ.LJIIJ(null, 0.0f);
            this.LJIJJ.LIZ.LJIIJ(null, 0.0f);
        } else {
            this.LJIJI.LIZ.LJIIJ(null, 0.0f);
            this.LJIJJLI.LIZ.LJIIJ(null, 0.0f);
        }
        this.LJJLIIIJJIZ.clear();
        for (int i3 = 0; i3 < this.LJJLIIIJILLIZJL; i3++) {
            ConstraintWidget constraintWidget2 = this.LJJLIIIJ[i3];
            if (this.LJJLIIIJL || constraintWidget2.LIZIZ()) {
                int i4 = this.LJJLIIIJJI;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 == 3) {
                                c2348051Goy2 = constraintWidget2.LJIJJLI.LIZ;
                            }
                        } else {
                            c2348051Goy2 = constraintWidget2.LJIJI.LIZ;
                        }
                    } else {
                        c2348051Goy2 = constraintWidget2.LJIJJ.LIZ;
                    }
                } else {
                    c2348051Goy2 = constraintWidget2.LJIJ.LIZ;
                }
                if (c2348051Goy2 != null) {
                    this.LJJLIIIJJIZ.add(c2348051Goy2);
                    c2348051Goy2.LIZ(c2348051Goy);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void LIZ(C2348061Goz c2348061Goz) {
        ConstraintAnchor[] constraintAnchorArr;
        boolean z;
        ConstraintAnchor[] constraintAnchorArr2 = this.LJJII;
        constraintAnchorArr2[0] = this.LJIJ;
        constraintAnchorArr2[2] = this.LJIJI;
        constraintAnchorArr2[1] = this.LJIJJ;
        constraintAnchorArr2[3] = this.LJIJJLI;
        int i = 0;
        while (true) {
            constraintAnchorArr = this.LJJII;
            if (i >= constraintAnchorArr.length) {
                break;
            }
            ConstraintAnchor constraintAnchor = constraintAnchorArr[i];
            constraintAnchor.LJIIIIZZ = c2348061Goz.LJIIIZ(constraintAnchor);
            i++;
        }
        int i2 = this.LJJLIIIJJI;
        if (i2 >= 0 && i2 < 4) {
            ConstraintAnchor constraintAnchor2 = constraintAnchorArr[i2];
            for (int i3 = 0; i3 < this.LJJLIIIJILLIZJL; i3++) {
                ConstraintWidget constraintWidget = this.LJJLIIIJ[i3];
                if (this.LJJLIIIJL || constraintWidget.LIZIZ()) {
                    int i4 = this.LJJLIIIJJI;
                    if (i4 != 0 && i4 != 1) {
                        if ((i4 == 2 || i4 == 3) && constraintWidget.LJJIIJ[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            z = true;
                            break;
                        }
                    } else if (constraintWidget.LJJIIJ[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            int i5 = this.LJJLIIIJJI;
            if (i5 == 0 || i5 == 1 ? this.LJJIIJZLJL.LJJIIJ[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT : this.LJJIIJZLJL.LJJIIJ[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                z = false;
            }
            for (int i6 = 0; i6 < this.LJJLIIIJILLIZJL; i6++) {
                ConstraintWidget constraintWidget2 = this.LJJLIIIJ[i6];
                if (this.LJJLIIIJL || constraintWidget2.LIZIZ()) {
                    SolverVariable solverVariableLJIIIZ = c2348061Goz.LJIIIZ(constraintWidget2.LJJII[this.LJJLIIIJJI]);
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget2.LJJII;
                    int i7 = this.LJJLIIIJJI;
                    constraintAnchorArr3[i7].LJIIIIZZ = solverVariableLJIIIZ;
                    if (i7 != 0 && i7 != 2) {
                        SolverVariable solverVariable = constraintAnchor2.LJIIIIZZ;
                        C2348081Gp1 c2348081Gp1LJIIJ = c2348061Goz.LJIIJ();
                        SolverVariable solverVariableLJIIJJI = c2348061Goz.LJIIJJI();
                        solverVariableLJIIJJI.LIZJ = 0;
                        c2348081Gp1LJIIJ.LIZIZ(solverVariable, solverVariableLJIIIZ, solverVariableLJIIJJI, 0);
                        if (z) {
                            c2348081Gp1LJIIJ.LIZJ.LJFF(c2348061Goz.LJIIIIZZ(1), (int) (c2348081Gp1LJIIJ.LIZJ.LIZJ(solverVariableLJIIJJI) * (-1.0f)));
                        }
                        c2348061Goz.LIZJ(c2348081Gp1LJIIJ);
                    } else {
                        SolverVariable solverVariable2 = constraintAnchor2.LJIIIIZZ;
                        C2348081Gp1 c2348081Gp1LJIIJ2 = c2348061Goz.LJIIJ();
                        SolverVariable solverVariableLJIIJJI2 = c2348061Goz.LJIIJJI();
                        solverVariableLJIIJJI2.LIZJ = 0;
                        c2348081Gp1LJIIJ2.LIZJ(solverVariable2, solverVariableLJIIIZ, solverVariableLJIIJJI2, 0);
                        if (z) {
                            c2348081Gp1LJIIJ2.LIZJ.LJFF(c2348061Goz.LJIIIIZZ(1), (int) (c2348081Gp1LJIIJ2.LIZJ.LIZJ(solverVariableLJIIJJI2) * (-1.0f)));
                        }
                        c2348061Goz.LIZJ(c2348081Gp1LJIIJ2);
                    }
                }
            }
            int i8 = this.LJJLIIIJJI;
            if (i8 == 0) {
                c2348061Goz.LJ(this.LJIJJ.LJIIIIZZ, this.LJIJ.LJIIIIZZ, 0, 6);
                if (!z) {
                    c2348061Goz.LJ(this.LJIJ.LJIIIIZZ, this.LJJIIJZLJL.LJIJJ.LJIIIIZZ, 0, 5);
                    return;
                }
                return;
            }
            if (i8 == 1) {
                c2348061Goz.LJ(this.LJIJ.LJIIIIZZ, this.LJIJJ.LJIIIIZZ, 0, 6);
                if (z) {
                    return;
                }
                c2348061Goz.LJ(this.LJIJ.LJIIIIZZ, this.LJJIIJZLJL.LJIJ.LJIIIIZZ, 0, 5);
                return;
            }
            if (i8 == 2) {
                c2348061Goz.LJ(this.LJIJJLI.LJIIIIZZ, this.LJIJI.LJIIIIZZ, 0, 6);
                if (z) {
                    return;
                }
                c2348061Goz.LJ(this.LJIJI.LJIIIIZZ, this.LJJIIJZLJL.LJIJJLI.LJIIIIZZ, 0, 5);
                return;
            }
            if (i8 != 3) {
                return;
            }
            c2348061Goz.LJ(this.LJIJI.LJIIIIZZ, this.LJIJJLI.LJIIIIZZ, 0, 6);
            if (z) {
                return;
            }
            c2348061Goz.LJ(this.LJIJI.LJIIIIZZ, this.LJJIIJZLJL.LJIJI.LJIIIIZZ, 0, 5);
        }
    }
}
