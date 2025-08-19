package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0BQW, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BQW extends RecyclerView.ItemDecoration {
    public final int a;

    public C0BQW(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getChildLayoutPosition(view) == 0) {
            int i = this.a;
            rect.left = i;
            rect.right = i / 2;
        } else if (recyclerView.getChildLayoutPosition(view) == recyclerView.getAdapter().getItemCount() - 1) {
            int i2 = this.a;
            rect.left = i2 / 2;
            rect.right = i2;
        } else {
            int i3 = this.a;
            rect.left = i3 / 2;
            rect.right = i3 / 2;
        }
    }
}
