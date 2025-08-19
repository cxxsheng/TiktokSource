package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1404505Uy extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;

    public C1404505Uy(int i, int i2, int i3) {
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
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        int i = this.a;
        int i2 = childAdapterPosition % i;
        if (childAdapterPosition / i != 0) {
            outRect.top = this.c;
        }
        float f = (((i - 1) * r3) * 1.0f) / i;
        float f2 = i2 * (this.b - f);
        outRect.left = Math.round(f2);
        outRect.right = Math.round(f - f2);
    }
}
