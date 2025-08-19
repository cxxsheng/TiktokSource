package X;

import android.view.View;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ed6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289731Ed6 implements InterfaceC2289741Ed7 {
    public static final C2289731Ed6 LIZ = new C2289731Ed6();

    @Override // X.InterfaceC2289741Ed7
    public final int LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getMeasuredWidth();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LIZIZ(FlexItem flexItem) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        return flexItem.getMarginLeft() + flexItem.getMarginRight();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getMeasuredHeight();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LJ(FlexItem flexItem) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        return flexItem.getMaxWidth();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LJFF(FlexItem flexItem) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        return flexItem.getMarginTop() + flexItem.getMarginBottom();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LJI(FlexItem flexItem) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        return flexItem.getMinWidth();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LIZLLL(FlexboxHelper helper, long j) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        helper.getClass();
        return (int) (j >> 32);
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LJII(FlexboxHelper helper, long j) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        helper.getClass();
        return (int) j;
    }

    @Override // X.InterfaceC2289741Ed7
    public final Pair<Integer, Integer> LJIIIIZZ(InterfaceC2289701Ed3 flexContainer, C2289721Ed5 helper, C14P1 childMeasureSpecParam, FlexItem flexItem, int i) {
        Intrinsics.checkNotNullParameter(flexContainer, "flexContainer");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(childMeasureSpecParam, "childMeasureSpecParam");
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        int i2 = childMeasureSpecParam.LIZIZ;
        helper.getClass();
        int childHeightMeasureSpec = flexContainer.getChildHeightMeasureSpec(i2, flexContainer.getPaddingTop() + flexContainer.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(childHeightMeasureSpec);
        if (size > flexItem.LJJJJLI()) {
            childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(flexItem.LJJJJLI(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        } else if (size < flexItem.getMinHeight()) {
            childHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(childHeightMeasureSpec));
        }
        return TuplesKt.to(Integer.valueOf(View.MeasureSpec.makeMeasureSpec(childMeasureSpecParam.LIZ, 1073741824)), Integer.valueOf(childHeightMeasureSpec));
    }
}
