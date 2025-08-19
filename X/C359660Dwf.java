package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359660Dwf extends RecyclerView.ItemDecoration {
    public final int a;

    public C359660Dwf(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        GridLayoutManager gridLayoutManager;
        GridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
                int spanCount = gridLayoutManager.getSpanCount();
                if (1 == layoutParams.getSpanSize()) {
                    int spanIndex = layoutParams.getSpanIndex();
                    int i = this.a;
                    outRect.left = (spanIndex * i) / spanCount;
                    outRect.right = i - (((spanIndex + 1) * i) / spanCount);
                    outRect.top = i;
                }
            }
        }
    }
}
