package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08kZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2247608kZ extends RecyclerView.ItemDecoration {
    public final int a = 2;
    public final int b;
    public final int c;

    public C2247608kZ(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i = this.a;
        int i2 = childAdapterPosition % i;
        int i3 = childAdapterPosition / i;
        if (i2 % 2 == 0) {
            outRect.right = this.b / 2;
        } else {
            outRect.left = this.b / 2;
        }
        if (i3 != 0) {
            outRect.top = this.c;
        }
    }
}
