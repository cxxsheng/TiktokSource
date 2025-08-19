package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2260408md extends RecyclerView.ItemDecoration {
    public int a = 0;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            if (parent.getChildAdapterPosition(view) == adapter.getItemCount() - 1) {
                outRect.bottom = this.a;
            }
        }
    }
}
