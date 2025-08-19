package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.view.ViewKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08lW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2253508lW extends RecyclerView.ItemDecoration {
    public final Context a;
    public final int b;
    public Drawable c;
    public final Rect d;

    public C2253508lW(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = 1;
        this.d = new Rect();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        int width;
        int paddingLeft;
        int intrinsicHeight;
        int height;
        int paddingTop;
        int intrinsicWidth;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.c != null) {
            if (parent.getLayoutManager() != null) {
                if (this.b == 0) {
                    c.save();
                    if (parent.getClipToPadding()) {
                        paddingTop = parent.getPaddingTop();
                        height = parent.getHeight() - parent.getPaddingBottom();
                        c.clipRect(parent.getPaddingLeft(), paddingTop, parent.getWidth() - parent.getPaddingRight(), height);
                    } else {
                        height = parent.getHeight();
                        paddingTop = 0;
                    }
                    int i = 0;
                    for (Object obj : ViewKt.getChildren(parent)) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view = (View) obj;
                        if (i < parent.getChildCount() - 1) {
                            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                            if (layoutManager != null) {
                                layoutManager.getDecoratedBoundsWithMargins(view, this.d);
                            }
                            int iRoundToInt = this.d.right + MathKt__MathJVMKt.roundToInt(view.getTranslationX());
                            Drawable drawable = this.c;
                            if (drawable != null) {
                                intrinsicWidth = drawable.getIntrinsicWidth();
                            } else {
                                intrinsicWidth = 0;
                            }
                            int i3 = iRoundToInt - intrinsicWidth;
                            Drawable drawable2 = this.c;
                            if (drawable2 != null) {
                                drawable2.setBounds(i3, paddingTop, iRoundToInt, height);
                            }
                            Drawable drawable3 = this.c;
                            if (drawable3 != null) {
                                drawable3.draw(c);
                            }
                        }
                        i = i2;
                    }
                    c.restore();
                }
                if (this.b == 1) {
                    c.save();
                    if (parent.getClipToPadding()) {
                        paddingLeft = parent.getPaddingLeft();
                        width = parent.getWidth() - parent.getPaddingRight();
                        c.clipRect(paddingLeft, parent.getPaddingTop(), width, parent.getHeight() - parent.getPaddingBottom());
                    } else {
                        width = parent.getWidth();
                        paddingLeft = 0;
                    }
                    int i4 = 0;
                    for (Object obj2 : ViewKt.getChildren(parent)) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        View view2 = (View) obj2;
                        if (i4 < parent.getChildCount() - 1) {
                            parent.getDecoratedBoundsWithMargins(view2, this.d);
                            int iRoundToInt2 = this.d.bottom + MathKt__MathJVMKt.roundToInt(view2.getTranslationY());
                            Drawable drawable4 = this.c;
                            if (drawable4 != null) {
                                intrinsicHeight = drawable4.getIntrinsicHeight();
                            } else {
                                intrinsicHeight = 0;
                            }
                            int i6 = iRoundToInt2 - intrinsicHeight;
                            Drawable drawable5 = this.c;
                            if (drawable5 != null) {
                                drawable5.setBounds(paddingLeft, i6, width, iRoundToInt2);
                            }
                            Drawable drawable6 = this.c;
                            if (drawable6 != null) {
                                drawable6.draw(c);
                            }
                        }
                        i4 = i5;
                    }
                    c.restore();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Drawable must not be null");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int intrinsicHeight;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        Drawable drawable = this.c;
        if (drawable == null) {
            outRect.set(0, 0, 0, 0);
            return;
        }
        if (this.b == 0) {
            outRect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
        if (this.b == 1) {
            Drawable drawable2 = this.c;
            if (drawable2 != null) {
                intrinsicHeight = drawable2.getIntrinsicHeight();
            } else {
                intrinsicHeight = 0;
            }
            outRect.set(0, 0, 0, intrinsicHeight);
        }
    }
}
