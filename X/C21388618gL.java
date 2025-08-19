package X;

import Y.AUListenerS227S0100000_44;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* renamed from: X.18gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21388618gL extends View {
    public final Paint a;
    public final Paint b;
    public int c;
    public ValueAnimator d;
    public final RectF e;
    public ValueAnimator f;
    public final RectF g;
    public boolean h;
    public float i;
    public float j;
    public Rect k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f4471m;
    public AnimatorSet n;
    public ValueAnimator o;
    public ValueAnimator p;
    public ValueAnimator q;
    public ValueAnimator r;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            LIZIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uik.v.cir3", "odet2fwi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZIZ() {
        this.l = true;
        this.d.cancel();
        this.d = null;
        this.q.cancel();
        this.q = null;
        this.r.cancel();
        this.r = null;
        this.n.cancel();
        this.n = null;
        this.f.cancel();
        this.f = null;
        this.o.cancel();
        this.o = null;
        this.p.cancel();
        this.p = null;
        this.f4471m.cancel();
        this.f4471m = null;
    }

    public final void LIZLLL() {
        try {
            this.a.setAlpha(0);
            this.b.setAlpha(0);
            LIZIZ();
            invalidate();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uik.v.cir3", "sto", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C21388618gL(Context context) {
        super(context);
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        this.c = 0;
        this.e = new RectF();
        this.g = new RectF();
        this.h = false;
        this.l = false;
        paint.setAlpha(0);
        paint.setColor(this.c);
        paint.setAntiAlias(true);
        paint2.setAlpha(0);
        paint2.setColor(this.c);
        paint2.setAntiAlias(true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.e;
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.e.height() / 2.0f, this.a);
        if (this.h) {
            RectF rectF2 = this.g;
            canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, this.g.height() / 2.0f, this.b);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uik.v.cir3", "com_ss_android_ugc_aweme_commercialize_uikit_view_CircleWaveView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final boolean LIZ(float f, float f2) {
        if (getVisibility() != 0) {
            return false;
        }
        Rect rect = new Rect();
        getGlobalVisibleRect(rect);
        if (!rect.contains((int) f, (int) f2)) {
            return false;
        }
        Rect rect2 = new Rect();
        float f3 = rect.left;
        float f4 = this.i;
        rect2.left = (int) (f3 + f4);
        rect2.right = (int) (rect.right - f4);
        float f5 = rect.top;
        float f6 = this.j;
        rect2.top = (int) (f5 + f6);
        rect2.bottom = (int) (rect.bottom - f6);
        return !rect2.contains(r3, r4);
    }

    public final void LIZJ(int i, final int i2, float f, float f2, Rect rect) {
        AnimatorSet animatorSet = this.f4471m;
        if (animatorSet == null || !animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.n;
            if (animatorSet2 != null && animatorSet2.isRunning()) {
                return;
            }
            this.c = i;
            Paint paint = this.a;
            if (paint != null) {
                paint.setColor(i);
            }
            Paint paint2 = this.b;
            if (paint2 != null) {
                paint2.setColor(i);
            }
            this.i = f;
            this.j = f2;
            this.k = rect;
            if (this.n == null && this.d == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.d = valueAnimator;
                valueAnimator.setFloatValues(0.0f, 1.0f);
                this.d.setDuration(2000L);
                this.d.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 1.0f, 1.0f));
                this.d.addUpdateListener(new AUListenerS227S0100000_44(this, 8));
                if (this.q == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.q = valueAnimator2;
                    valueAnimator2.setDuration(300L);
                    this.q.setIntValues(0, i2);
                    Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f);
                    this.q.setInterpolator(interpolatorCreate);
                    this.q.addUpdateListener(new AUListenerS227S0100000_44(this, 9));
                    ValueAnimator valueAnimator3 = new ValueAnimator();
                    this.r = valueAnimator3;
                    valueAnimator3.setDuration(1700L);
                    this.r.setIntValues(i2, 0);
                    this.r.setInterpolator(interpolatorCreate);
                    this.r.addUpdateListener(new AUListenerS227S0100000_44(this, 10));
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                this.n = animatorSet3;
                animatorSet3.play(this.d).with(this.q);
                this.n.play(this.q).before(this.r);
                TimonTransmit.android_animation_Animator_addListener(this.n, new Animator.AnimatorListener() { // from class: X.18gN
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        C21388618gL c21388618gL = this.a;
                        AnimatorSet animatorSet4 = c21388618gL.n;
                        if (animatorSet4 != null && !c21388618gL.l) {
                            animatorSet4.start();
                        }
                    }
                });
                setVisibility(0);
                this.n.start();
            }
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.18gM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C21388618gL c21388618gL = this.b;
                    int i3 = i2;
                    if (c21388618gL.f == null) {
                        ValueAnimator valueAnimator4 = new ValueAnimator();
                        c21388618gL.f = valueAnimator4;
                        valueAnimator4.setFloatValues(0.0f, 1.0f);
                        c21388618gL.f.setDuration(2000L);
                        c21388618gL.f.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 1.0f, 1.0f));
                        c21388618gL.f.addUpdateListener(new AUListenerS227S0100000_44(c21388618gL, 11));
                        if (c21388618gL.o == null) {
                            ValueAnimator valueAnimator5 = new ValueAnimator();
                            c21388618gL.o = valueAnimator5;
                            valueAnimator5.setDuration(300L);
                            c21388618gL.o.setIntValues(0, i3);
                            Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f);
                            c21388618gL.o.setInterpolator(interpolatorCreate2);
                            c21388618gL.o.addUpdateListener(new AUListenerS227S0100000_44(c21388618gL, 12));
                            ValueAnimator valueAnimator6 = new ValueAnimator();
                            c21388618gL.p = valueAnimator6;
                            valueAnimator6.setDuration(1700L);
                            c21388618gL.p.setIntValues(i3, 0);
                            c21388618gL.p.setInterpolator(interpolatorCreate2);
                            c21388618gL.p.addUpdateListener(new AUListenerS227S0100000_44(c21388618gL, 13));
                            AnimatorSet animatorSet4 = new AnimatorSet();
                            c21388618gL.f4471m = animatorSet4;
                            animatorSet4.play(c21388618gL.f).with(c21388618gL.o);
                            c21388618gL.f4471m.play(c21388618gL.o).before(c21388618gL.p);
                            TimonTransmit.android_animation_Animator_addListener(c21388618gL.f4471m, new Animator.AnimatorListener() { // from class: X.18gO
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    C21388618gL c21388618gL2 = c21388618gL;
                                    AnimatorSet animatorSet5 = c21388618gL2.f4471m;
                                    if (animatorSet5 != null && !c21388618gL2.l) {
                                        animatorSet5.start();
                                    }
                                }
                            });
                            c21388618gL.f4471m.start();
                        }
                        c21388618gL.h = true;
                    }
                }
            }, 1000L);
        }
    }
}
