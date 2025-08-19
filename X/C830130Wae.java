package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0Wae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830130Wae extends RecyclerView.ItemDecoration {
    public final int a;

    public C830130Wae(int i) {
        this.a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i = this.a;
        rect.left = i;
        rect.right = i;
        rect.bottom = i;
        if (recyclerView.getChildPosition(view) == 0) {
            rect.top = this.a;
        }
    }
}
