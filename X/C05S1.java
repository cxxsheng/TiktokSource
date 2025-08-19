package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05S1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05S1 extends RecyclerView.ItemDecoration {
    public final int a = 1;
    public final int b;
    public final int c;
    public final Paint d;
    public int e;
    public int f;
    public boolean g;

    public C05S1(int i, int i2) {
        this.b = i;
        this.c = i;
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(true);
        paint.setColor(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        int childCount;
        int childCount2;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        int i = 0;
        if (this.a == 1) {
            if (this.g) {
                childCount2 = parent.getChildCount() - 1;
            } else {
                childCount2 = parent.getChildCount();
            }
            int paddingLeft = parent.getPaddingLeft() + this.e;
            int width = (parent.getWidth() - parent.getPaddingRight()) - this.f;
            while (i < childCount2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    c.drawRect(paddingLeft, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, width, this.c + r4, this.d);
                    i++;
                } else {
                    return;
                }
            }
            return;
        }
        if (this.g) {
            childCount = parent.getChildCount() - 1;
        } else {
            childCount = parent.getChildCount();
        }
        int paddingTop = parent.getPaddingTop();
        while (i < childCount) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getHeight() - parent.getPaddingBottom();
                c.drawRect(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, paddingTop, this.c + r4, height, this.d);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        int itemCount = state.getItemCount();
        int childLayoutPosition = parent.getChildLayoutPosition(view);
        if (childLayoutPosition != -1 && (layoutManager instanceof LinearLayoutManager) && !(layoutManager instanceof GridLayoutManager)) {
            if (this.a == 1) {
                if (childLayoutPosition == itemCount) {
                    outRect.set(0, 0, 0, 0);
                    return;
                } else {
                    outRect.set(0, 0, 0, this.b);
                    return;
                }
            }
            if (childLayoutPosition == itemCount) {
                outRect.set(0, 0, 0, 0);
            } else {
                outRect.set(0, 0, this.b, 0);
            }
        }
    }
}
