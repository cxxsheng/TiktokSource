package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05RP, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05RP extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final Lazy e;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        LinearLayoutManager linearLayoutManager;
        int orientation;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.onDraw(c, parent, state);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            orientation = linearLayoutManager.getOrientation();
        } else {
            orientation = 1;
        }
        if (orientation == 1) {
            int paddingLeft = parent.getPaddingLeft();
            int measuredWidth = parent.getMeasuredWidth() - parent.getPaddingRight();
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (i == childCount - 1 && !this.c) {
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                RecyclerView.LayoutManager layoutManager2 = parent.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                ((LinearLayoutManager) layoutManager2).getReverseLayout();
                int bottom = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + marginLayoutParams.bottomMargin;
                int top = this.a + bottom;
                if (this.d) {
                    top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() - marginLayoutParams.topMargin;
                    bottom = top - this.a;
                }
                c.drawRect(paddingLeft, bottom, measuredWidth, top, (Paint) this.e.getValue());
            }
            return;
        }
        int paddingTop = parent.getPaddingTop();
        int measuredHeight = parent.getMeasuredHeight() - parent.getPaddingBottom();
        int childCount2 = parent.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            if (i2 == childCount2 - 1 && !this.c) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i2);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            int right = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getRight() + marginLayoutParams2.rightMargin;
            int left = this.a + right;
            if (this.d) {
                left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft() - marginLayoutParams2.leftMargin;
                right = left - this.a;
            }
            c.drawRect(right, paddingTop, left, measuredHeight, (Paint) this.e.getValue());
        }
    }

    public C05RP(int i, int i2, boolean z, int i3) {
        i = (i3 & 1) != 0 ? 2 : i;
        i2 = (i3 & 2) != 0 ? ViewCompat.MEASURED_STATE_MASK : i2;
        z = (i3 & 8) != 0 ? false : z;
        this.a = i;
        this.b = i2;
        this.c = false;
        this.d = z;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 376));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        LinearLayoutManager linearLayoutManager;
        int orientation;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(outRect, view, parent, state);
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = -1;
        }
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            orientation = linearLayoutManager.getOrientation();
        } else {
            orientation = 1;
        }
        if (childAdapterPosition == itemCount - 1 && !this.c) {
            return;
        }
        if (orientation == 1) {
            if (this.d) {
                outRect.top += this.a;
                return;
            } else {
                outRect.bottom += this.a;
                return;
            }
        }
        if (this.d) {
            outRect.left += this.a;
        } else {
            outRect.right += this.a;
        }
    }
}
