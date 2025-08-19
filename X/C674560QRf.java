package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0QRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674560QRf extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public int c;
    public final boolean d;

    public C674560QRf(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.d = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        recyclerView.getAdapter();
        int i2 = this.a;
        int i3 = childAdapterPosition % i2;
        if (this.d) {
            int i4 = this.b;
            rect.left = i4 - ((i3 * i4) / i2);
            rect.right = ((i3 + 1) * i4) / i2;
            if (childAdapterPosition < i2) {
                rect.top = i4;
            }
            rect.bottom = i4;
        } else {
            int i5 = this.b;
            rect.left = (i3 * i5) / i2;
            rect.right = i5 - (((i3 + 1) * i5) / i2);
            if (childAdapterPosition >= i2) {
                rect.top = i5;
            }
        }
        if (recyclerView.getAdapter() != null) {
            int itemCount = recyclerView.getAdapter().getItemCount();
            int i6 = this.a;
            int i7 = itemCount % i6;
            if (i7 != 0) {
                i6 = i7;
            }
            if ((childAdapterPosition + i6) - itemCount >= 0 && (i = this.c) != 0) {
                rect.bottom += i;
            }
        }
    }
}
