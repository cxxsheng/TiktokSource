package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2254708li extends DividerItemDecoration {
    public final int a;
    public Drawable b;
    public final Rect c;
    public int d;
    public int e;
    public int f;
    public int g;

    @Override // androidx.recyclerview.widget.DividerItemDecoration
    public final void setDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.b = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2254708li(Context context) {
        super(context, 1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
        this.c = new Rect();
    }

    public final void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        int intrinsicWidth;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int i = paddingTop + this.e;
        int i2 = height - this.g;
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i3);
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null) {
                layoutManager.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.c);
            }
            int iRoundToInt = this.c.right + MathKt__MathJVMKt.roundToInt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationX());
            Drawable drawable = this.b;
            if (drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            } else {
                intrinsicWidth = 0;
            }
            int i4 = iRoundToInt - intrinsicWidth;
            Drawable drawable2 = this.b;
            if (drawable2 != null) {
                drawable2.setBounds(i4, i, iRoundToInt, i2);
            }
            Drawable drawable3 = this.b;
            if (drawable3 != null) {
                drawable3.draw(canvas);
            }
        }
        canvas.restore();
    }

    public final void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        int intrinsicHeight;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        int i = paddingLeft + this.d;
        int i2 = width - this.f;
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i3);
            recyclerView.getDecoratedBoundsWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, this.c);
            int iRoundToInt = this.c.bottom + MathKt__MathJVMKt.roundToInt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationY());
            Drawable drawable = this.b;
            if (drawable != null) {
                intrinsicHeight = drawable.getIntrinsicHeight();
            } else {
                intrinsicHeight = 0;
            }
            int i4 = iRoundToInt - intrinsicHeight;
            Drawable drawable2 = this.b;
            if (drawable2 != null) {
                drawable2.setBounds(i, i4, i2, iRoundToInt);
            }
            Drawable drawable3 = this.b;
            if (drawable3 != null) {
                drawable3.draw(canvas);
            }
        }
        canvas.restore();
    }

    @Override // androidx.recyclerview.widget.DividerItemDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.getLayoutManager() != null && this.b != null) {
            if (this.a == 1) {
                drawVertical(c, parent);
            } else {
                drawHorizontal(c, parent);
            }
        }
    }
}
