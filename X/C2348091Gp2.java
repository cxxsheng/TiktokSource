package X;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* renamed from: X.1Gp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348091Gp2 {
    public static final boolean[] LIZ = new boolean[3];

    public static boolean LIZ(int i, ConstraintWidget constraintWidget) {
        if (constraintWidget.LJJIIJ[i] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || constraintWidget.LJJIJ != 0.0f) {
            return false;
        }
        if (i == 0) {
            if (constraintWidget.LJ != 0 || constraintWidget.LJII != 0 || constraintWidget.LJIIIIZZ != 0) {
                return false;
            }
        } else if (constraintWidget.LJFF != 0 || constraintWidget.LJIIJ != 0 || constraintWidget.LJIIJJI != 0) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(ConstraintWidget constraintWidget, int i, int i2) {
        int i3 = i * 2;
        int i4 = i3 + 1;
        ConstraintAnchor[] constraintAnchorArr = constraintWidget.LJJII;
        C2348051Goy c2348051Goy = constraintAnchorArr[i3].LIZ;
        c2348051Goy.LJFF = constraintWidget.LJJIIJZLJL.LJIJ.LIZ;
        c2348051Goy.LJI = i2;
        c2348051Goy.LIZIZ = 1;
        C2348051Goy c2348051Goy2 = constraintAnchorArr[i4].LIZ;
        c2348051Goy2.LJFF = c2348051Goy;
        c2348051Goy2.LJI = constraintWidget.LJII(i);
        constraintWidget.LJJII[i4].LIZ.LIZIZ = 1;
    }
}
