package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OC2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OC2 extends RecyclerView.ItemDecoration {
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        GridLayoutManager gridLayoutManager;
        Integer numValueOf;
        Integer numValueOf2;
        int itemCount;
        int spanSize;
        float f;
        int i;
        GridLayoutManager.SpanSizeLookup spanSizeLookup;
        GridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        Integer numValueOf3 = null;
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        } else {
            gridLayoutManager = null;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
            numValueOf = Integer.valueOf(layoutParams.getSpanIndex());
        } else {
            numValueOf = null;
        }
        if (gridLayoutManager != null) {
            numValueOf2 = Integer.valueOf(gridLayoutManager.getSpanCount());
        } else {
            numValueOf2 = null;
        }
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        if (childAdapterPosition < itemCount && gridLayoutManager != null && (spanSizeLookup = gridLayoutManager.getSpanSizeLookup()) != null) {
            spanSize = spanSizeLookup.getSpanSize(childAdapterPosition);
        } else {
            spanSize = 0;
        }
        RecyclerView.Adapter adapter2 = parent.getAdapter();
        if (adapter2 != null && childAdapterPosition == adapter2.getItemCount() - 1) {
            f = 32.0f;
        } else {
            f = 16.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(9.0f);
        if (numValueOf != null && numValueOf.intValue() == 0) {
            i = iDip2Px;
        } else {
            i = iDip2Px / 2;
        }
        outRect.left = i;
        if (numValueOf != null) {
            numValueOf3 = Integer.valueOf(numValueOf.intValue() + spanSize);
        }
        if (!Intrinsics.areEqual(numValueOf3, numValueOf2)) {
            iDip2Px /= 2;
        }
        outRect.right = iDip2Px;
        outRect.bottom = (int) UIUtils.dip2Px(f);
    }
}
