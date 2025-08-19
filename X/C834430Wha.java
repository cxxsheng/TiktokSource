package X;

import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0Wha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834430Wha extends TextView {
    public ValueAnimator a;
    public boolean b;
    public float c;
    public float d;
    public final Lazy e;
    public final C834460Whd f;

    public final float getCurProgress() {
        return this.d;
    }

    private final Paint getProgressPaint() {
        return (Paint) this.e.getValue();
    }

    public final void LIZ() {
        if (this.b) {
            return;
        }
        this.b = true;
        ViewPropertyAnimator duration = animate().alpha(0.0f).setDuration(300L);
        duration.setListener(new AnimatorListenerAdapter() { // from class: X.0Whc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.b = false;
            }
        });
        duration.start();
    }

    public final void setRadius(float f) {
        this.c = f;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Whb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C834430Wha c834430Wha = this.a;
                c834430Wha.setOutlineProvider(c834430Wha.f);
            }
        });
    }

    public final void setProgress(float f) {
        this.d = f;
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        if (getAlpha() != 1.0f) {
            setAlpha(1.0f);
        }
        invalidate();
    }

    public final void LIZIZ(long j) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.a;
        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = this.a) != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(this, 58));
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.start();
        this.a = valueAnimatorOfFloat;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, this.d * getWidth(), getHeight(), getProgressPaint());
        canvas.restore();
        super.onDraw(canvas);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.LPPProgressCapsuleView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_LPPProgressCapsuleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0Whd] */
    public C834430Wha(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 100;
        this.c = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        setClipToOutline(true);
        setRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF393B44"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 39, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams.gravity = 49;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setGravity(17);
        setPadding(iRoundToInt, 0, iRoundToInt, 0);
        setText("继续长按进入 2倍速播放");
        setTextColor(-1);
        setTextSize(1, 14.0f);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(379));
        this.f = new ViewOutlineProvider() { // from class: X.0Whd
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (outline != null) {
                    outline.setRoundRect(0, 0, this.LIZ.getWidth(), this.LIZ.getHeight(), this.LIZ.c);
                }
            }
        };
    }
}
