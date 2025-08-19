package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1426305bO extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;

    public C1426305bO(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            outRect.left = this.b;
        } else if (childAdapterPosition == state.getItemCount() - 1) {
            outRect.left = this.a;
            outRect.right = this.c;
        } else {
            outRect.left = this.a;
        }
    }
}
