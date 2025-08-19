package X;

import android.view.View;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import java.lang.ref.Reference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ygf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871300ygf implements YogaMeasureFunction {
    @Override // com.facebook.yoga.YogaMeasureFunction
    public final long measure(YogaNode node, float f, YogaMeasureMode widthMode, float f2, YogaMeasureMode heightMode) {
        Object obj;
        int paddingLeft;
        int paddingRight;
        int i;
        int paddingTop;
        int paddingBottom;
        C1869010ycy c1869010ycyLJJII;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(widthMode, "widthMode");
        Intrinsics.checkNotNullParameter(heightMode, "heightMode");
        Reference reference = (Reference) node.getData();
        View viewLJIL = null;
        if (reference != null) {
            obj = reference.get();
        } else {
            obj = null;
        }
        if (!(obj instanceof AbstractC1870930yg4)) {
            obj = null;
        }
        AbstractC1870930yg4 abstractC1870930yg4 = (AbstractC1870930yg4) obj;
        if (abstractC1870930yg4 != null) {
            viewLJIL = abstractC1870930yg4.LJIL();
        }
        int i2 = (int) f;
        if (viewLJIL != null) {
            paddingLeft = viewLJIL.getPaddingLeft();
        } else {
            paddingLeft = 0;
        }
        int i3 = i2 + paddingLeft;
        if (viewLJIL != null) {
            paddingRight = viewLJIL.getPaddingRight();
        } else {
            paddingRight = 0;
        }
        int i4 = i3 + paddingRight;
        int[] iArr = C0E3T.LIZ;
        int i5 = iArr[widthMode.ordinal()];
        int i6 = 1073741824;
        if (i5 != 1) {
            if (i5 != 2) {
                i = 0;
            } else {
                i = 1073741824;
            }
        } else {
            i = Integer.MIN_VALUE;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, i);
        int i7 = (int) f2;
        if (viewLJIL != null) {
            paddingTop = viewLJIL.getPaddingTop();
        } else {
            paddingTop = 0;
        }
        int i8 = i7 + paddingTop;
        if (viewLJIL != null) {
            paddingBottom = viewLJIL.getPaddingBottom();
        } else {
            paddingBottom = 0;
        }
        int i9 = i8 + paddingBottom;
        int i10 = iArr[heightMode.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                i6 = 0;
            }
        } else {
            i6 = Integer.MIN_VALUE;
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, i6);
        if (abstractC1870930yg4 != null && (c1869010ycyLJJII = abstractC1870930yg4.LJJII(iMakeMeasureSpec, iMakeMeasureSpec2)) != null && viewLJIL != null) {
            return YogaMeasureOutput.make((c1869010ycyLJJII.LIZ - viewLJIL.getPaddingLeft()) - viewLJIL.getPaddingRight(), (c1869010ycyLJJII.LIZIZ - viewLJIL.getPaddingTop()) - viewLJIL.getPaddingBottom());
        }
        return YogaMeasureOutput.make(0, 0);
    }
}
