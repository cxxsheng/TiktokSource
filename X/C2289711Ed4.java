package X;

import android.view.View;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexboxHelper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ed4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289711Ed4 implements InterfaceC2289741Ed7 {
    public static final C2289711Ed4 LIZ = new C2289711Ed4();

    @Override // X.InterfaceC2289741Ed7
    public final int LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getMeasuredHeight();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LIZIZ(FlexItem flexItem) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        return flexItem.getMarginLeft() + flexItem.getMarginRight();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return view.getMeasuredWidth();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LJ(FlexItem flexItem) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        return flexItem.LJJJJLI();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LJFF(FlexItem flexItem) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        return flexItem.getMarginTop() + flexItem.getMarginBottom();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LJI(FlexItem flexItem) {
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        return flexItem.getMinHeight();
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LIZLLL(FlexboxHelper helper, long j) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        helper.getClass();
        return (int) j;
    }

    @Override // X.InterfaceC2289741Ed7
    public final int LJII(FlexboxHelper helper, long j) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        helper.getClass();
        return (int) (j >> 32);
    }

    @Override // X.InterfaceC2289741Ed7
    public final Pair<Integer, Integer> LJIIIIZZ(InterfaceC2289701Ed3 flexContainer, C2289721Ed5 helper, C14P1 childMeasureSpecParam, FlexItem flexItem, int i) {
        Intrinsics.checkNotNullParameter(flexContainer, "flexContainer");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(childMeasureSpecParam, "childMeasureSpecParam");
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(childMeasureSpecParam.LIZ, 1073741824);
        int i2 = childMeasureSpecParam.LIZIZ;
        helper.getClass();
        int childWidthMeasureSpec = flexContainer.getChildWidthMeasureSpec(i2, flexContainer.getPaddingLeft() + flexContainer.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(childWidthMeasureSpec);
        if (size > flexItem.getMaxWidth()) {
            childWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        } else if (size < flexItem.getMinWidth()) {
            childWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(childWidthMeasureSpec));
        }
        return TuplesKt.to(Integer.valueOf(childWidthMeasureSpec), Integer.valueOf(iMakeMeasureSpec));
    }
}
