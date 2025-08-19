package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0BLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290960BLv extends RecyclerView.ItemDecoration {
    public int a = Math.max(1, 2);
    public final int b = 0;
    public final int c;

    public C290960BLv(int i) {
        this.c = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.a;
        if (i <= 1) {
            return;
        }
        int i2 = childAdapterPosition % i;
        int i3 = this.c;
        rect.left = (i2 * i3) / i;
        rect.right = i3 - (((i2 + 1) * i3) / i);
        rect.bottom = this.b;
    }
}
