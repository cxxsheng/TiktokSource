package X;

import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0OC7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OC7 extends RecyclerView.ItemDecoration {
    public static final int a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int spanSize;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof GridLayoutManager.LayoutParams) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
            GridLayoutManager.LayoutParams layoutParams3 = (GridLayoutManager.LayoutParams) layoutParams2;
            spanSize = layoutParams3.getSpanSize();
            layoutParams3.getSpanIndex();
        } else if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager.LayoutParams");
            StaggeredGridLayoutManager.LayoutParams layoutParams5 = (StaggeredGridLayoutManager.LayoutParams) layoutParams4;
            if (layoutParams5.isFullSpan()) {
                spanSize = 2;
            } else {
                spanSize = 1;
            }
            layoutParams5.getSpanIndex();
        } else {
            super.getItemOffsets(outRect, view, parent, state);
            return;
        }
        if (spanSize == 2) {
            if (parent.getChildAdapterPosition(view) == 0) {
                int i = a;
                outRect.set(i * (-2), 0, i * (-2), i * 2);
                return;
            } else {
                int i2 = a;
                outRect.set(i2 * (-2), i2 * 2, i2 * (-2), i2 * 2);
                return;
            }
        }
        int i3 = a;
        outRect.set(i3 * 2, i3 * 2, i3 * 2, i3 * 2);
    }
}
