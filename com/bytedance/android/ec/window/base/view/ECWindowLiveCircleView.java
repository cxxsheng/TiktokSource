package com.bytedance.android.ec.window.base.view;

import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class ECWindowLiveCircleView extends View {
    public Paint a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public Paint h;
    public ValueAnimator i;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.i.cancel();
        }
    }

    public final void LIZ() {
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 800);
        this.i = valueAnimatorOfInt;
        valueAnimatorOfInt.setRepeatCount(-1);
        this.i.setRepeatMode(1);
        this.i.setDuration(800L);
        this.i.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 16));
        this.i.start();
    }

    public void setStrokeWidth(int i) {
        this.b = i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.c, this.d, this.e, this.a);
        canvas.drawCircle(this.c, this.d, this.f, this.h);
    }

    public void setFraction(float f) {
        float f2 = this.e + (this.g * f);
        float f3 = this.b * (1.0f - f);
        this.f = f2;
        this.h.setStrokeWidth(f3);
        postInvalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.v.ECWindowLiveCircleView", "com_bytedance_android_ec_window_base_view_ECWindowLiveCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = getMeasuredWidth() / 2.0f;
        this.d = getMeasuredHeight() / 2.0f;
        float measuredHeight = (getMeasuredHeight() / 2.0f) - getPaddingBottom();
        this.e = measuredHeight;
        this.f = measuredHeight;
        this.g = getPaddingBottom();
    }

    public ECWindowLiveCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040885});
        this.b = (int) typedArrayObtainStyledAttributes.getDimension(0, UIUtils.dip2Px(context, 1.5f));
        typedArrayObtainStyledAttributes.recycle();
        this.a = new Paint();
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3B52"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF3B52"), Shader.TileMode.MIRROR));
        this.a.setAntiAlias(true);
        this.a.setDither(true);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(UIUtils.dip2Px(context, 1.0f));
        this.h = new Paint(this.a);
    }
}
