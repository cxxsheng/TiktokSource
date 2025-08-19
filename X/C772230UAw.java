package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C772230UAw extends RecyclerView.ItemDecoration {
    public final int a;
    public final boolean b = true;
    public int c = -1;

    public C772230UAw(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.getChildViewHolder(view) instanceof C772250UAy) {
            this.c = parent.getChildAdapterPosition(view);
        }
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (this.b) {
            childAdapterPosition--;
        }
        int i = C772240UAx.LIZ;
        int i2 = C772240UAx.LIZ;
        outRect.left = i2 / 2;
        outRect.right = i2 / 2;
        if (childAdapterPosition >= this.a || this.c != -1) {
            outRect.top = C772240UAx.LIZIZ;
        }
    }
}
