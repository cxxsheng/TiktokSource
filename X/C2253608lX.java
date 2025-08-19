package X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2253608lX extends RecyclerView.ItemDecoration {
    public final int a;
    public Drawable b;
    public int c;
    public final Rect d;

    public C2253608lX(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
        int[] iArr = {R.attr.listDivider};
        this.d = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.b = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        this.c = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        int height;
        int paddingTop;
        int width;
        int paddingLeft;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.getLayoutManager() != null && this.b != null) {
            int i = 0;
            if (this.c == this.a) {
                c.save();
                if (parent.getClipToPadding()) {
                    paddingLeft = parent.getPaddingLeft();
                    width = parent.getWidth() - parent.getPaddingRight();
                    c.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
                } else {
                    width = parent.getWidth();
                    paddingLeft = 0;
                }
                int childCount = parent.getChildCount() - 1;
                while (i < childCount) {
                    View childAt = parent.getChildAt(i);
                    parent.getDecoratedBoundsWithMargins(childAt, this.d);
                    int iRound = this.d.bottom + Math.round(childAt.getTranslationY());
                    Drawable drawable = this.b;
                    Intrinsics.checkNotNull(drawable);
                    int intrinsicHeight = iRound - drawable.getIntrinsicHeight();
                    Drawable drawable2 = this.b;
                    Intrinsics.checkNotNull(drawable2);
                    drawable2.setBounds(paddingLeft, intrinsicHeight, width, iRound);
                    Drawable drawable3 = this.b;
                    Intrinsics.checkNotNull(drawable3);
                    drawable3.draw(c);
                    i++;
                }
                c.restore();
                return;
            }
            c.save();
            if (parent.getClipToPadding()) {
                paddingTop = parent.getPaddingTop();
                height = parent.getHeight() - parent.getPaddingBottom();
                c.clipRect(parent.getPaddingLeft(), paddingTop, parent.getWidth() - parent.getPaddingRight(), height);
            } else {
                height = parent.getHeight();
                paddingTop = 0;
            }
            int childCount2 = parent.getChildCount() - 1;
            while (i < childCount2) {
                View childAt2 = parent.getChildAt(i);
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager);
                layoutManager.getDecoratedBoundsWithMargins(childAt2, this.d);
                int iRound2 = this.d.right + Math.round(childAt2.getTranslationX());
                Drawable drawable4 = this.b;
                Intrinsics.checkNotNull(drawable4);
                int intrinsicWidth = iRound2 - drawable4.getIntrinsicWidth();
                Drawable drawable5 = this.b;
                Intrinsics.checkNotNull(drawable5);
                drawable5.setBounds(intrinsicWidth, paddingTop, iRound2, height);
                Drawable drawable6 = this.b;
                Intrinsics.checkNotNull(drawable6);
                drawable6.draw(c);
                i++;
            }
            c.restore();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Drawable drawable = this.b;
        if (drawable == null) {
            outRect.set(0, 0, 0, 0);
        } else if (this.c == this.a) {
            Intrinsics.checkNotNull(drawable);
            outRect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            Intrinsics.checkNotNull(drawable);
            outRect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }
}
