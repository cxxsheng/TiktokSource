package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674630QRm extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;

    public C674630QRm(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        boolean z;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        if (childAdapterPosition < 0) {
            return;
        }
        int i = this.a;
        boolean z2 = false;
        if (i != 1 && (childAdapterPosition + 1) % i != 1) {
            z = false;
        } else {
            z = true;
        }
        if ((childAdapterPosition + 1) % i == 0) {
            z2 = true;
        }
        if (z) {
            outRect.left = this.b;
        }
        if (z2) {
            outRect.right = this.b;
        } else {
            outRect.right = this.c;
        }
    }
}
