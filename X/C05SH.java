package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05SH, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05SH extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final Drawable c;

    public C05SH(int i, int i2, Drawable drawable) {
        this.a = i;
        this.b = i2;
        this.c = drawable;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Drawable drawable = this.c;
        if (drawable != null) {
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = parent.getChildAt(i);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int left = childAt.getLeft() - marginLayoutParams.leftMargin;
                int right = childAt.getRight() + marginLayoutParams.rightMargin + this.b;
                int bottom = childAt.getBottom() + marginLayoutParams.bottomMargin;
                drawable.setBounds(left, bottom, right, this.b + bottom);
                drawable.draw(c);
            }
            Drawable drawable2 = this.c;
            int childCount2 = parent.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = parent.getChildAt(i2);
                ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                int top = childAt2.getTop() - marginLayoutParams2.topMargin;
                int bottom2 = childAt2.getBottom() + marginLayoutParams2.bottomMargin;
                int right2 = childAt2.getRight() + marginLayoutParams2.rightMargin;
                int i3 = this.b + right2;
                if (drawable2 != null) {
                    drawable2.setBounds(right2, top, i3, bottom2);
                    drawable2.draw(c);
                }
            }
        }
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
        int i4 = this.b;
        outRect.left = (i2 * i4) / i;
        outRect.right = i4 - (((i2 + 1) * i4) / i);
        outRect.top = (i3 * i4) / i;
        outRect.bottom = i4 - (((i3 + 1) * i4) / i);
    }
}
