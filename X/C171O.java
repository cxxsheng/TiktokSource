package X;

import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.171O, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171O {
    public static final void LIZ(C171K lynxViewParams, FrameLayout.LayoutParams lp, int i, int i2) {
        int iLJIIZILJ;
        int iLIZIZ;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(lynxViewParams, "lynxViewParams");
        Intrinsics.checkNotNullParameter(lp, "lp");
        if (lynxViewParams.LJIILLIIL() > 0) {
            iLJIIZILJ = C1621630sBy.LIZJ(lynxViewParams.LJIILLIIL());
        } else {
            iLJIIZILJ = (int) (lynxViewParams.LJIIZILJ() * i);
        }
        if (lynxViewParams.LIZ() > 0) {
            iLIZIZ = C1621630sBy.LIZJ(lynxViewParams.LIZ());
        } else {
            iLIZIZ = (int) (lynxViewParams.LIZIZ() * i2);
        }
        lp.width = iLJIIZILJ;
        lp.height = iLIZIZ;
        int iLIZJ = lynxViewParams.LIZJ();
        if (iLIZJ != 2) {
            if (iLIZJ != 3) {
                i3 = 3;
            } else {
                i3 = 5;
            }
        } else {
            i3 = 1;
        }
        int iLJIILL = lynxViewParams.LJIILL();
        if (iLJIILL != 2) {
            if (iLJIILL != 3) {
                i4 = 48;
            } else {
                i4 = 80;
            }
        } else {
            i4 = 16;
        }
        lp.gravity = i3 | i4;
        lp.leftMargin = C1621630sBy.LIZJ(lynxViewParams.LJII());
        lp.topMargin = C1621630sBy.LIZJ(lynxViewParams.LJIIJJI());
        lp.rightMargin = C1621630sBy.LIZJ(lynxViewParams.LJIIIZ());
        lp.bottomMargin = C1621630sBy.LIZJ(lynxViewParams.LJFF());
    }
}
