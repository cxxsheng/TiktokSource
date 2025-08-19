package X;

import android.view.View;
import com.ss.ugc.android.editor.preview.editor.helper.CanvasAdsorptionState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IQH, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IQH {
    public int LIZIZ;
    public boolean LIZLLL;
    public boolean LIZ = true;
    public final float LIZJ = C0SOF.LIZIZ(1.0f);

    static {
        C0SOF.LIZJ();
    }

    public final void LIZ(View parentView, float f, float f2, C730210Sds materialRect) {
        float f3;
        float f4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int value;
        int value2;
        int value3;
        int value4;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(materialRect, "materialRect");
        if (!this.LIZ) {
            return;
        }
        float f5 = 2;
        float measuredWidth = (parentView.getMeasuredWidth() - f) / f5;
        float f6 = f + measuredWidth;
        float measuredHeight = (parentView.getMeasuredHeight() - f2) / f5;
        float f7 = f2 + measuredHeight;
        int iAbs = Math.abs(materialRect.LJ);
        if (iAbs % 90 != 0) {
            this.LIZIZ = 0;
            this.LIZLLL = false;
            return;
        }
        if ((iAbs / 90) % 2 == 0) {
            f3 = materialRect.LIZ;
            f4 = materialRect.LIZIZ;
        } else {
            f3 = materialRect.LIZIZ;
            f4 = materialRect.LIZ;
        }
        float f8 = f3 / f5;
        if (Math.abs((materialRect.LIZJ - f8) - measuredWidth) <= this.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (Math.abs((materialRect.LIZJ + f8) - f6) <= this.LIZJ) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f9 = f4 / f5;
        if (Math.abs((materialRect.LIZLLL - f9) - measuredHeight) <= this.LIZJ) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (Math.abs((materialRect.LIZLLL + f9) - f7) <= this.LIZJ) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z) {
            value = this.LIZIZ | CanvasAdsorptionState.TO_LEFT.getValue();
        } else {
            int i = this.LIZIZ;
            CanvasAdsorptionState canvasAdsorptionState = CanvasAdsorptionState.TO_LEFT;
            if ((i & canvasAdsorptionState.getValue()) != 0) {
                value = this.LIZIZ ^ canvasAdsorptionState.getValue();
            } else {
                value = this.LIZIZ;
            }
        }
        this.LIZIZ = value;
        if (z2) {
            value2 = value | CanvasAdsorptionState.TO_RIGHT.getValue();
        } else {
            CanvasAdsorptionState canvasAdsorptionState2 = CanvasAdsorptionState.TO_RIGHT;
            if ((value & canvasAdsorptionState2.getValue()) != 0) {
                value2 = this.LIZIZ ^ canvasAdsorptionState2.getValue();
            } else {
                value2 = this.LIZIZ;
            }
        }
        this.LIZIZ = value2;
        if (z3) {
            value3 = value2 | CanvasAdsorptionState.TO_TOP.getValue();
        } else {
            CanvasAdsorptionState canvasAdsorptionState3 = CanvasAdsorptionState.TO_TOP;
            if ((value2 & canvasAdsorptionState3.getValue()) != 0) {
                value3 = this.LIZIZ ^ canvasAdsorptionState3.getValue();
            } else {
                value3 = this.LIZIZ;
            }
        }
        this.LIZIZ = value3;
        if (z4) {
            value4 = value3 | CanvasAdsorptionState.TO_BOTTOM.getValue();
        } else {
            CanvasAdsorptionState canvasAdsorptionState4 = CanvasAdsorptionState.TO_BOTTOM;
            if ((value3 & canvasAdsorptionState4.getValue()) != 0) {
                value4 = this.LIZIZ ^ canvasAdsorptionState4.getValue();
            } else {
                value4 = this.LIZIZ;
            }
        }
        this.LIZIZ = value4;
        if (!z && !z2 && !z3 && !z4) {
            this.LIZLLL = false;
        } else {
            if (this.LIZLLL) {
                return;
            }
            C714400RtT.LIZIZ(parentView);
            this.LIZLLL = true;
        }
    }
}
