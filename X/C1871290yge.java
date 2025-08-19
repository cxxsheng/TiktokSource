package X;

import android.view.View;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.facebook.yoga.YogaMeasureFunction;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import java.lang.ref.Reference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1871290yge implements YogaMeasureFunction {
    @Override // com.facebook.yoga.YogaMeasureFunction
    public final long measure(YogaNode node, float f, YogaMeasureMode widthMode, float f2, YogaMeasureMode heightMode) {
        Object obj;
        NodeViewHolder nodeViewHolder;
        int i;
        int paddingLeft;
        int paddingRight;
        int i2;
        int i3;
        int paddingTop;
        int paddingBottom;
        C1870540yfR c1870540yfRLJIJI;
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(widthMode, "widthMode");
        Intrinsics.checkNotNullParameter(heightMode, "heightMode");
        Reference reference = (Reference) node.getData();
        View viewLJIILL = null;
        if (reference != null) {
            obj = reference.get();
        } else {
            obj = null;
        }
        if (obj instanceof NodeViewHolder) {
            nodeViewHolder = (NodeViewHolder) obj;
            if (nodeViewHolder != null) {
                viewLJIILL = nodeViewHolder.LJIILL();
            }
        } else {
            nodeViewHolder = null;
        }
        if (Float.isInfinite(f)) {
            i = 0;
        } else {
            i = (int) f;
        }
        if (viewLJIILL != null) {
            paddingLeft = viewLJIILL.getPaddingLeft();
        } else {
            paddingLeft = 0;
        }
        int i4 = i + paddingLeft;
        if (viewLJIILL != null) {
            paddingRight = viewLJIILL.getPaddingRight();
        } else {
            paddingRight = 0;
        }
        int i5 = i4 + paddingRight;
        int[] iArr = C0E3U.LIZ;
        int i6 = iArr[widthMode.ordinal()];
        int i7 = 1073741824;
        if (i6 != 1) {
            if (i6 != 2) {
                i2 = 0;
            } else {
                i2 = 1073741824;
            }
        } else {
            i2 = Integer.MIN_VALUE;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, i2);
        if (Float.isInfinite(f2)) {
            i3 = 0;
        } else {
            i3 = (int) f2;
        }
        if (viewLJIILL != null) {
            paddingTop = viewLJIILL.getPaddingTop();
        } else {
            paddingTop = 0;
        }
        int i8 = i3 + paddingTop;
        if (viewLJIILL != null) {
            paddingBottom = viewLJIILL.getPaddingBottom();
        } else {
            paddingBottom = 0;
        }
        int i9 = i8 + paddingBottom;
        int i10 = iArr[heightMode.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                i7 = 0;
            }
        } else {
            i7 = Integer.MIN_VALUE;
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, i7);
        if (nodeViewHolder != null && (c1870540yfRLJIJI = nodeViewHolder.LJIJI(iMakeMeasureSpec, iMakeMeasureSpec2)) != null && viewLJIILL != null) {
            return YogaMeasureOutput.make((c1870540yfRLJIJI.LIZ - viewLJIILL.getPaddingLeft()) - viewLJIILL.getPaddingRight(), (c1870540yfRLJIJI.LIZIZ - viewLJIILL.getPaddingTop()) - viewLJIILL.getPaddingBottom());
        }
        return YogaMeasureOutput.make(0, 0);
    }
}
