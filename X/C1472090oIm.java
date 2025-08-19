package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0oIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472090oIm extends RecyclerView.ItemDecoration {
    public int a;
    public final int b;
    public final boolean c;

    public C1472090oIm(int i, int i2, boolean z) {
        this.b = i;
        this.a = i2;
        this.c = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childPosition = recyclerView.getChildPosition(view);
        int i = this.b;
        if (i == 0) {
            if (childPosition != 0) {
                rect.left = this.a;
            }
        } else {
            if (1 != i) {
                return;
            }
            if (this.c) {
                if (childPosition == 0) {
                    return;
                }
                rect.top = this.a;
                return;
            }
            rect.top = this.a;
        }
    }
}
