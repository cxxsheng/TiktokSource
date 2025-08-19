package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1405505Vi extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;

    public C1405505Vi(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition < 0) {
            return;
        }
        boolean z2 = true;
        if (childAdapterPosition == 0) {
            z = true;
        } else {
            z = false;
        }
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter == null || childAdapterPosition != adapter.getItemCount() - 1) {
            z2 = false;
        }
        if (z) {
            i = this.a;
        } else {
            i = this.b;
        }
        outRect.left = i;
        if (z2) {
            outRect.right = this.a;
        }
    }
}
