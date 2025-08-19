package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179910ghW extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public int c;

    public C1179910ghW(int i, int i2) {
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
        if (childAdapterPosition == 0) {
            outRect.left = this.a;
        } else {
            if (childAdapterPosition != this.c - 1) {
                return;
            }
            outRect.right = this.b;
        }
    }
}
