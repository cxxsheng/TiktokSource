package X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRU, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BRU extends C0BRT {
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BRU(LinkWindowLayoutConfig layoutConfig, int i, Drawable drawable) {
        super(drawable);
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        this.b = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Drawable drawable = this.a;
        if (drawable != null) {
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = parent.getChildAt(i);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                drawable.setBounds(childAt.getLeft() - marginLayoutParams.leftMargin, childAt.getBottom(), childAt.getRight() + marginLayoutParams.rightMargin + this.b, childAt.getBottom() + marginLayoutParams.bottomMargin + this.b);
                drawable.draw(c);
            }
            int childCount2 = parent.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt2 = parent.getChildAt(i2);
                ViewGroup.LayoutParams layoutParams2 = childAt2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                drawable.setBounds(childAt2.getRight(), childAt2.getTop() - marginLayoutParams2.topMargin, childAt2.getRight() + marginLayoutParams2.rightMargin + this.b, childAt2.getBottom() + marginLayoutParams2.bottomMargin);
                drawable.draw(c);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        outRect.left = 0;
        outRect.top = 0;
        outRect.right = 0;
        outRect.bottom = 0;
    }
}
