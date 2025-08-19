package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292380BRh extends RecyclerView.ItemDecoration {
    public int a = 0;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = parent.findContainingViewHolder(view);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        int adapterPosition = -1;
        if (layoutManager != null) {
            itemCount = layoutManager.getItemCount();
        } else {
            itemCount = -1;
        }
        if (viewHolderFindContainingViewHolder != null) {
            adapterPosition = viewHolderFindContainingViewHolder.getAdapterPosition();
        }
        if (adapterPosition >= 0 && adapterPosition < itemCount - 1) {
            outRect.right = this.a;
        } else {
            outRect.right = 0;
        }
    }
}
