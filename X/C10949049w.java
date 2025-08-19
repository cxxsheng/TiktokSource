package X;

import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.049w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10949049w extends TextView {
    public long a;
    public Paint b;
    public int c;
    public int d;
    public RectF e;
    public ValueAnimator f;
    public double g;

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f = null;
        }
    }

    public void setBorderColor(int i) {
        this.d = i;
        this.b.setColor(i);
    }

    public void setBorderSize(int i) {
        int iMax = Math.max(i, 0);
        this.c = iMax;
        this.b.setStrokeWidth(iMax);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.e;
        if (rectF != null) {
            canvas.drawArc(rectF, -90.0f, (float) (this.g * 360.0d), false, this.b);
        }
    }

    @Override // android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.BDASplashCountDownView", "com_ss_android_ad_splash_core_ui_BDASplashCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setDuration(long j) {
        long jMax = Math.max(0L, j);
        this.a = jMax;
        if (jMax != 0) {
            ValueAnimator duration = ValueAnimator.ofFloat(jMax, 0.0f).setDuration(this.a);
            this.f = duration;
            duration.setInterpolator(new LinearInterpolator());
            this.f.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 353));
        }
    }

    public C10949049w(Context context) {
        super(context);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#979797");
        this.a = 0L;
        this.d = -1;
        this.g = 1.0d;
        if (this.c == 0) {
            this.c = (int) ((getResources().getDisplayMetrics().density * 1.0f) + 0.5f);
        }
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(this.d);
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setStrokeWidth(this.c);
        this.b.setAntiAlias(true);
        this.b.setDither(true);
        setTextColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        gradientDrawable.setShape(1);
        setBackground(gradientDrawable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredHeight() > 0 && getMeasuredWidth() > 0) {
            float f = this.c / 2;
            this.e = new RectF(f, f, getMeasuredWidth() - (this.c / 2), getMeasuredHeight() - (this.c / 2));
        }
    }
}
