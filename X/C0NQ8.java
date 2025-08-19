package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NQ8, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NQ8 extends RecyclerView.ItemDecoration {
    public final int a;

    public C0NQ8(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        GridLayoutManager gridLayoutManager;
        GridLayoutManager.SpanSizeLookup spanSizeLookup;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null && (spanSizeLookup = gridLayoutManager.getSpanSizeLookup()) != null) {
            int childAdapterPosition = parent.getChildAdapterPosition(view);
            int spanCount = gridLayoutManager.getSpanCount();
            int i = this.a;
            if (i % spanCount != 0) {
                i = (i + spanCount) - (i % spanCount);
            }
            if (spanSizeLookup.getSpanSize(childAdapterPosition) == 1) {
                int spanIndex = spanSizeLookup.getSpanIndex(childAdapterPosition, spanCount);
                outRect.left = (spanIndex * i) / spanCount;
                outRect.right = i - (((spanIndex + 1) * i) / spanCount);
                if (spanSizeLookup.getSpanGroupIndex(childAdapterPosition, spanCount) > 0) {
                    outRect.top = i;
                }
            }
        }
    }
}
