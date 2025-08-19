package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OEG extends RecyclerView.ItemDecoration {
    public static final float e = C0SW1.LIZ(3.0f);
    public Integer a;
    public final Paint b;
    public final RectF c;
    public final float d;

    public C0OEG() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(e);
        this.b = paint;
        this.c = new RectF();
        this.d = C0SW1.LIZ(10.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (this.a != null) {
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i);
                RecyclerView.ViewHolder childViewHolder = parent.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                Integer numValueOf = null;
                if ((childViewHolder instanceof C1EK9) && childViewHolder != null) {
                    numValueOf = Integer.valueOf(childViewHolder.getAdapterPosition());
                }
                if (Intrinsics.areEqual(numValueOf, this.a)) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    RectF rectF = this.c;
                    float left = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationX();
                    float f = e / 2;
                    rectF.set(left - f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationY() + f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationX() + f, (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTranslationY()) - f);
                    RectF rectF2 = this.c;
                    float f2 = this.d;
                    c.drawRoundRect(rectF2, f2, f2, this.b);
                }
            }
        }
    }
}
