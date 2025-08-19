package com.bytedance.android.ec.hybrid.xelement.ecomimage.ecgyroscopeimageview;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECGyroscopeImageView extends ImageView {
    public double a;
    public double b;
    public float c;
    public float d;
    public double e;
    public double f;
    public float g;
    public float h;

    public final double getAngleX() {
        return this.e;
    }

    public final double getAngleY() {
        return this.f;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void setAngleX(double d) {
        this.e = d;
    }

    public final void setAngleY(double d) {
        this.f = d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getDrawable() != null && !isInEditMode()) {
            this.g = (float) (this.c * this.a);
            this.h = (float) (this.d * this.b);
            canvas.save();
            canvas.translate(this.g, this.h);
            super.onDraw(canvas);
            canvas.restore();
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco56.ecgyroscopeimageview.ECGyroscopeImageView", "com_bytedance_android_ec_hybrid_xelement_ecomimage_ecgyroscopeimageview_ECGyroscopeImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECGyroscopeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setScaleType(ImageView.ScaleType.CENTER);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize((i - getPaddingLeft()) - getPaddingRight());
        int size2 = View.MeasureSpec.getSize((i2 - getPaddingTop()) - getPaddingBottom());
        if (getDrawable() != null) {
            int intrinsicWidth = getDrawable().getIntrinsicWidth();
            int intrinsicHeight = getDrawable().getIntrinsicHeight();
            this.c = Math.abs((intrinsicWidth - size) * 0.5f);
            this.d = Math.abs((intrinsicHeight - size2) * 0.5f);
        }
    }
}
