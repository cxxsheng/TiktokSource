package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.HorizontalDividerItemDecoration$needDrawDivider$1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05RU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05RU extends RecyclerView.ItemDecoration {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e = 0.0f;
    public Function2<? super View, ? super Integer, Boolean> f = (HorizontalDividerItemDecoration$needDrawDivider$1) new Function2<View, Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.rv.HorizontalDividerItemDecoration$needDrawDivider$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(View view, Integer num) {
            num.intValue();
            Intrinsics.checkNotNullParameter(view, "<unused var>");
            return Boolean.FALSE;
        }
    };
    public final Paint g;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
            int childAdapterPosition = parent.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            Function2<? super View, ? super Integer, Boolean> function2 = this.f;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            if (function2.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(childAdapterPosition)).booleanValue()) {
                float right = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() + this.d;
                c.drawRect(right, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + this.b, right + this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() - this.c, this.g);
            }
        }
    }

    public C05RU(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        Paint paint = new Paint(1);
        paint.setColor(872415231);
        paint.setStyle(Paint.Style.FILL);
        this.g = paint;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.f.invoke(view, Integer.valueOf(parent.getChildAdapterPosition(view))).booleanValue()) {
            outRect.set(0, 0, (int) (this.a + this.d + this.e), 0);
        }
    }
}
