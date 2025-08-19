package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1426405bP extends RecyclerView.ItemDecoration {
    public final int a;
    public int b;

    public C1426405bP(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = -1;
        }
        if (this.b == 0) {
            if (itemCount == 1) {
                outRect.left = 0;
                outRect.right = 0;
                return;
            }
            if (childAdapterPosition == 0) {
                outRect.left = 0;
                outRect.right = this.a / 2;
                return;
            } else if (childAdapterPosition == itemCount - 1) {
                outRect.left = this.a / 2;
                outRect.right = 0;
                return;
            } else {
                int i = this.a;
                outRect.left = i / 2;
                outRect.right = i / 2;
                return;
            }
        }
        if (itemCount == 1) {
            outRect.top = 0;
            outRect.bottom = 0;
            return;
        }
        if (childAdapterPosition == 0) {
            outRect.top = 0;
            outRect.bottom = this.a / 2;
        } else if (childAdapterPosition == itemCount - 1) {
            outRect.top = this.a / 2;
            outRect.bottom = 0;
        } else {
            int i2 = this.a;
            outRect.top = i2 / 2;
            outRect.bottom = i2 / 2;
        }
    }
}
