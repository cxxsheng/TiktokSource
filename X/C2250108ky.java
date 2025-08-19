package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2250108ky extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;

    public C2250108ky(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            int iIntValue = Integer.valueOf(adapter.getItemCount()).intValue();
            if (childAdapterPosition == 0) {
                outRect.left = this.b;
                outRect.right = this.a;
            } else if (childAdapterPosition == iIntValue - 1) {
                outRect.right = this.b;
                outRect.left = this.a;
            } else {
                int i = this.a;
                outRect.right = i;
                outRect.left = i;
            }
        }
    }
}
