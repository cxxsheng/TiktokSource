package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPC, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NPC extends RecyclerView.ItemDecoration {
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        C0NL6 c0nl6;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.ViewHolder viewHolderFindContainingViewHolder = parent.findContainingViewHolder(view);
        if ((viewHolderFindContainingViewHolder instanceof C0NL6) && (c0nl6 = (C0NL6) viewHolderFindContainingViewHolder) != null) {
            Rect rectM2 = c0nl6.m2(childAdapterPosition);
            outRect.top = rectM2.top;
            outRect.left = rectM2.left;
            outRect.right = rectM2.right;
            outRect.bottom = rectM2.bottom;
            return;
        }
        super.getItemOffsets(outRect, view, parent, state);
    }
}
