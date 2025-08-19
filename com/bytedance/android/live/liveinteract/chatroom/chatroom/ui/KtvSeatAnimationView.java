package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import X.C0XNL;
import Y.AUListenerS200S0100000_15;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvSeatAnimationView extends View {
    public final float a;
    public final float b;
    public float c;
    public float d;
    public final Paint e;
    public SweepGradient f;
    public final int[] g;
    public final RectF h;
    public final long i;
    public ValueAnimator j;
    public ValueAnimator k;
    public ValueAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f5840m;
    public final Matrix n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvSeatAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            LIZ();
        }
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.k;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator3 = this.l;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.j;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        ValueAnimator valueAnimator5 = this.k;
        if (valueAnimator5 != null) {
            valueAnimator5.cancel();
        }
        ValueAnimator valueAnimator6 = this.l;
        if (valueAnimator6 != null) {
            valueAnimator6.cancel();
        }
        AnimatorSet animatorSet = this.f5840m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.j = null;
        this.k = null;
        this.l = null;
        this.f5840m = null;
    }

    public final void LIZ() {
        LIZIZ();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.a, this.b);
        ValueAnimator valueAnimator = null;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(this.i);
            valueAnimatorOfFloat.setRepeatMode(2);
            valueAnimatorOfFloat.setRepeatCount(-1);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS200S0100000_15(this, 3));
        } else {
            valueAnimatorOfFloat = null;
        }
        this.j = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 360.0f);
        if (valueAnimatorOfFloat2 != null) {
            valueAnimatorOfFloat2.setDuration(this.i);
            valueAnimatorOfFloat2.setRepeatMode(1);
            valueAnimatorOfFloat2.setRepeatCount(-1);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS200S0100000_15(this, 4));
        } else {
            valueAnimatorOfFloat2 = null;
        }
        this.k = valueAnimatorOfFloat2;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (valueAnimatorOfFloat3 != null) {
            valueAnimatorOfFloat3.setDuration(this.i);
            valueAnimatorOfFloat3.setRepeatMode(2);
            valueAnimatorOfFloat3.setRepeatCount(-1);
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS200S0100000_15(this, 5));
            valueAnimator = valueAnimatorOfFloat3;
        }
        this.l = valueAnimator;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(this.j, this.k, this.l);
        animatorSet.setDuration(this.i);
        this.f5840m = animatorSet;
        animatorSet.start();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZ();
        } else {
            LIZIZ();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.e.setStrokeWidth(this.c);
        this.n.setRotate(this.d, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        SweepGradient sweepGradient = this.f;
        if (sweepGradient != null) {
            sweepGradient.setLocalMatrix(this.n);
        }
        canvas.drawRect(this.h, this.e);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.ui.KtvSeatAnimationView", "com_bytedance_android_live_liveinteract_chatroom_chatroom_ui_KtvSeatAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f == null) {
            SweepGradient sweepGradient = new SweepGradient(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, this.g, (float[]) null);
            this.f = sweepGradient;
            this.e.setShader(sweepGradient);
        }
        RectF rectF = this.h;
        rectF.right = 0.0f;
        rectF.left = getMeasuredWidth();
        RectF rectF2 = this.h;
        rectF2.top = 0.0f;
        rectF2.bottom = getMeasuredHeight();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KtvSeatAnimationView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(1);
        this.a = fLJIIIZ;
        this.b = UtilityKotlinExtentionsKt.LJIIIZ(3);
        this.c = fLJIIIZ;
        Paint paint = new Paint();
        this.e = paint;
        this.g = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#63E5FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A2BDFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF72C8"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A2BDFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#63E5FF")};
        this.h = new RectF();
        this.i = 1000L;
        this.n = new Matrix();
        paint.setStyle(Paint.Style.STROKE);
    }
}
