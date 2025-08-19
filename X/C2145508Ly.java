package X;

import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2145508Ly extends View {
    public final float a;
    public final Path b;
    public final int c;
    public final int d;
    public final Lazy e;
    public float f;
    public float g;
    public Animator h;

    public Animator getAnimator() {
        return this.h;
    }

    public float getCurrentAlpha() {
        return this.g;
    }

    public float getTranslationDistance() {
        return this.f;
    }

    private final Paint getArrowPaint() {
        return (Paint) this.e.getValue();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getAnimator().cancel();
    }

    public void setTranslationDistance(float f) {
        this.f = f;
    }

    public void setAnimator(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "<set-?>");
        this.h = animator;
    }

    public void setCurrentAlpha(float f) {
        this.g = f;
        setAlpha(getCurrentAlpha() + 1.0f);
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Paint arrowPaint = getArrowPaint();
        arrowPaint.setColor(this.c);
        canvas.drawPath(this.b, arrowPaint);
        canvas.save();
        canvas.translate(0.0f, this.a);
        arrowPaint.setColor(this.d);
        canvas.drawPath(this.b, arrowPaint);
        canvas.restore();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.sli9.SplashSlideArrowView", "com_ss_android_ad_splash_slide_SplashSlideArrowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2145508Ly(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context, null, 0);
        this.a = C0X7D.LIZIZ(9.0f, this);
        Path path = new Path();
        path.moveTo(C0X7D.LIZIZ(8.0f, this), C0X7D.LIZIZ(0.0f, this));
        path.lineTo(C0X7D.LIZIZ(16.0f, this), C0X7D.LIZIZ(4.0f, this));
        path.lineTo(C0X7D.LIZIZ(16.0f, this), C0X7D.LIZIZ(9.0f, this));
        path.lineTo(C0X7D.LIZIZ(8.0f, this), C0X7D.LIZIZ(4.0f, this));
        path.lineTo(C0X7D.LIZIZ(0.0f, this), C0X7D.LIZIZ(9.0f, this));
        path.lineTo(C0X7D.LIZIZ(0.0f, this), C0X7D.LIZIZ(4.0f, this));
        this.b = path;
        this.c = -855638017;
        this.d = -1711276033;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 115));
        this.f = C0X7D.LIZIZ(10.0f, this);
        this.g = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -getTranslationDistance(), 0.0f);
        valueAnimatorOfFloat.setDuration(800L);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 49));
        this.h = valueAnimatorOfFloat;
    }
}
