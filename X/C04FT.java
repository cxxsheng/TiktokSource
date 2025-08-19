package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.productlist.widget.ProductItemView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04FT, reason: invalid class name */
/* loaded from: classes12.dex */
public class C04FT extends RoundedFrameLayout {
    public static final C1886380z4z f = new C1886380z4z("ec_detail", "goods_detail_product_list");
    public boolean a;
    public final Paint b;
    public final Paint c;
    public final RectF d;
    public final ECDraweeView e;

    public final boolean getEnableBorder() {
        return this.a;
    }

    public final void setEnableBorder(boolean z) {
        this.a = z;
        invalidate();
    }

    public final void setHighlight(boolean z) {
        float f2;
        if (z) {
            f2 = 1.0f;
        } else {
            f2 = 0.7f;
        }
        setAlpha(f2);
        invalidate();
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.productlist.w.BaseItemView", "com_bytedance_android_shopping_anchorv4_productlist_widget_BaseItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        this.d.set(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight());
        canvas.drawRect(this.d, this.c);
        if (this.a) {
            this.d.set(0.0f, 0.0f, getWidth(), getHeight());
            canvas.drawRoundRect(this.d, getBorderRadius(), getBorderRadius(), this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04FT(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(-50350);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(DimensUtilKt.getDpFloat(2));
        this.b = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(134217728);
        paint2.setStyle(Paint.Style.FILL);
        this.c = paint2;
        this.d = new RectF();
        setRadius(C357840Dtj.LIZ(8));
        setBackgroundColor(-1);
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        GenericDraweeHierarchy hierarchy = eCDraweeView.getHierarchy();
        if (hierarchy != null) {
            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
        }
        this.e = eCDraweeView;
        int i = ProductItemView.h;
        int i2 = ProductItemView.h;
        addView(eCDraweeView, i2, i2);
    }
}
