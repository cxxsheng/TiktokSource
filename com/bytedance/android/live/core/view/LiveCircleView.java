package com.bytedance.android.live.core.view;

import X.C0XNL;
import android.content.Context;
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
import defpackage.v2;

/* loaded from: classes12.dex */
public class LiveCircleView extends View {
    public Paint a;
    public float b;
    public int c;
    public int d;
    public float e;
    public float f;
    public int g;
    public Paint h;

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
        this.f = this.e + (this.g * f);
        this.h.setStrokeWidth(this.b * (1.0f - f));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.v.LiveCircleView", "com_bytedance_android_live_core_view_LiveCircleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c = getMeasuredWidth() / 2;
        this.d = getMeasuredHeight() / 2;
        float measuredHeight = (getMeasuredHeight() / 2) - getPaddingBottom();
        this.e = measuredHeight;
        this.f = measuredHeight;
        this.g = getPaddingBottom();
    }

    public LiveCircleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = (int) UIUtils.dip2Px(context, 1.0f);
        this.a = new Paint();
        this.a.setShader(new LinearGradient(0.0f, 0.0f, 100.0f, 100.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"), Shader.TileMode.MIRROR));
        this.a.setAntiAlias(true);
        this.a.setDither(true);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(UIUtils.dip2Px(context, 1.0f));
        this.h = new Paint(this.a);
    }
}
