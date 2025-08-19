package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.album.widget.CustomDividerItemDecoration$ignoreDraw$1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05W9, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05W9 extends RecyclerView.ItemDecoration {
    public final boolean a = true;
    public final Paint b;
    public final int c;
    public final int d;
    public final int e;
    public Function2<? super View, ? super Integer, Boolean> f;
    public final float g;
    public final float h;

    public C05W9(float f, int i) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = i;
        this.d = 1;
        this.e = -1;
        this.f = (CustomDividerItemDecoration$ignoreDraw$1) new Function2<View, Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.album.widget.CustomDividerItemDecoration$ignoreDraw$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(View view, Integer num) {
                num.intValue();
                Intrinsics.checkNotNullParameter(view, "<unused var>");
                return Boolean.FALSE;
            }
        };
        this.g = f;
        this.h = 0.0f;
        paint.setColor(487987235);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.d == 1) {
            int measuredWidth = parent.getMeasuredWidth();
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                Function2<? super View, ? super Integer, Boolean> function2 = this.f;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (!function2.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt))).booleanValue()) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                    int top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                    int i2 = top - this.c;
                    if (this.a) {
                        c.drawRect(0 + this.g, i2, measuredWidth - this.h, top, this.b);
                    } else {
                        float f = i2;
                        float f2 = top;
                        c.drawRect(0.0f, f, this.g, f2, this.b);
                        float f3 = measuredWidth;
                        c.drawRect(f3 - this.h, f, f3, f2, this.b);
                    }
                }
            }
            return;
        }
        int measuredHeight = parent.getMeasuredHeight();
        int childCount2 = parent.getChildCount();
        for (int i3 = 0; i3 < childCount2; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i3);
            Function2<? super View, ? super Integer, Boolean> function22 = this.f;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
            if (!function22.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, Integer.valueOf(parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2))).booleanValue()) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                int left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                int i4 = left - this.c;
                if (this.a) {
                    c.drawRect(i4, 0 + this.g, left, measuredHeight - this.h, this.b);
                } else {
                    float f4 = i4;
                    float f5 = this.g;
                    float f6 = left;
                    c.drawRect(f4, 0 + f5, f6, f5, this.b);
                    float f7 = measuredHeight;
                    c.drawRect(f4, f7 - this.h, f6, f7, this.b);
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
        if (this.f.invoke(view, Integer.valueOf(childAdapterPosition)).booleanValue()) {
            outRect.setEmpty();
            return;
        }
        boolean z = true;
        if (this.d == 1) {
            if (childAdapterPosition != this.e) {
                z = false;
            }
            Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), 0);
            Integer numValueOf = Integer.valueOf(this.c);
            if (objLIZ == null) {
                objLIZ = numValueOf;
            }
            outRect.set(0, 0, 0, ((Number) objLIZ).intValue());
            return;
        }
        if (childAdapterPosition != this.e) {
            z = false;
        }
        Object objLIZ2 = C23659098s.LIZ(Boolean.valueOf(z), 0);
        Integer numValueOf2 = Integer.valueOf(this.c);
        if (objLIZ2 == null) {
            objLIZ2 = numValueOf2;
        }
        outRect.set(0, 0, ((Number) objLIZ2).intValue(), 0);
    }
}
