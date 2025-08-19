package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.08kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2250008kx extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;

    public C2250008kx(int i, int i2) {
        this.a = i;
        this.b = i2 / 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == 0) {
            rect.left = this.a;
        } else {
            rect.left = this.b;
        }
        if (childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1) {
            rect.right = this.a;
        } else {
            rect.right = this.b;
        }
    }
}
