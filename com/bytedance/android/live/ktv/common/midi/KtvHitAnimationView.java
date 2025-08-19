package com.bytedance.android.live.ktv.common.midi;

import X.C0XNL;
import X.C1621630sBy;
import X.C661850Pqu;
import X.C662010PrA;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BaseInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.anim.LiveDegradeFpsAnimator;
import com.bytedance.android.live.ktv.common.midi.KtvHitAnimationView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.List;
import java.util.Random;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvHitAnimationView extends RelativeLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f5814m = 0;
    public final C662010PrA a;
    public final List<? extends Drawable> b;
    public final List<RelativeLayout.LayoutParams> c;
    public final List<? extends Interpolator> d;
    public final float e;
    public float f;
    public final Random g;
    public long h;
    public final int i;
    public final int j;
    public final int k;
    public int l;

    private final PointF getStartPoint() {
        float f = this.e;
        int i = this.i;
        return new PointF(f - i, (this.f + this.l) - i);
    }

    public final void setAnimGap(int i) {
        this.l = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mid1.KtvHitAnimationView", "com_bytedance_android_live_ktv_common_midi_KtvHitAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final PointF LIZ(PointF pointF, PointF pointF2) {
        float f = pointF.x - pointF2.x;
        int iNextInt = this.g.nextInt((int) ((pointF.y - pointF2.y) + 1));
        float f2 = pointF2.x + (f / 2);
        float f3 = this.i;
        return new PointF(f2 - f3, (pointF2.y + iNextInt) - f3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvHitAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = C1621630sBy.LIZJ(56.0f);
        this.g = new Random();
        this.h = 2000L;
        this.a = new C662010PrA();
        this.b = CollectionsKt__CollectionsKt.listOf((Object[]) new Drawable[]{C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de7), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de9), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086de8), C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ddf)});
        this.c = CollectionsKt__CollectionsKt.listOf((Object[]) new RelativeLayout.LayoutParams[]{new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(12.0f)), new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(6.0f), C1621630sBy.LIZJ(6.0f)), new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(6.0f), C1621630sBy.LIZJ(6.0f)), new RelativeLayout.LayoutParams(C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(3.0f))});
        this.d = CollectionsKt__CollectionsKt.listOf((Object[]) new BaseInterpolator[]{new LinearInterpolator(), new AccelerateInterpolator(), new DecelerateInterpolator(), new AccelerateDecelerateInterpolator()});
        this.i = C1621630sBy.LIZJ(2.0f);
        this.j = C1621630sBy.LIZJ(40.0f);
        this.k = C1621630sBy.LIZJ(30.0f);
        this.l = C1621630sBy.LIZJ(50.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(float f, boolean z) {
        float f2;
        ValueAnimator valueAnimatorOfObject;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfFloat5;
        ObjectAnimator objectAnimatorOfFloat6;
        Interpolator interpolator;
        this.f = f;
        int iNextInt = this.g.nextInt(4);
        float x = getX();
        Drawable drawable = this.b.get(iNextInt);
        RelativeLayout.LayoutParams layoutParams = this.c.get(iNextInt);
        C662010PrA c662010PrA = this.a;
        Context context = getContext();
        final ImageView imageViewAcquire = c662010PrA.LIZ.acquire();
        if (imageViewAcquire == null) {
            imageViewAcquire = new ImageView(context);
        }
        imageViewAcquire.setImageDrawable(drawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewAcquire, layoutParams);
        imageViewAcquire.setX(x);
        imageViewAcquire.setY(f);
        addView(imageViewAcquire);
        int iNextInt2 = this.g.nextInt((this.j * 2) / 3);
        int iNextInt3 = this.g.nextInt(this.k);
        if (z) {
            f2 = (((this.f + this.l) - this.k) + iNextInt3) - this.i;
        } else {
            f2 = (((this.f + this.l) + this.k) - iNextInt3) + this.i;
        }
        PointF pointF = new PointF(((this.e - this.j) + iNextInt2) - this.i, f2);
        PointF startPoint = getStartPoint();
        this.h = (long) (((((startPoint.y - pointF.y) + startPoint.x) - pointF.x) / (this.j + this.k)) * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        if (KtvSettingHelper.LJIIJJI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfObject = LiveDegradeFpsAnimator.ofObject((TypeEvaluator) new C661850Pqu(LIZ(startPoint, pointF)), startPoint, pointF);
            liveDegradeFpsAnimatorOfObject.setFpsConfig(2);
            valueAnimatorOfObject = liveDegradeFpsAnimatorOfObject;
        } else {
            valueAnimatorOfObject = ValueAnimator.ofObject(new C661850Pqu(LIZ(startPoint, pointF)), startPoint, pointF);
        }
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(imageViewAcquire) { // from class: X.0Pr9
            public final View a;

            {
                Intrinsics.checkNotNullParameter(imageViewAcquire, "target");
                this.a = imageViewAcquire;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type android.graphics.PointF");
                PointF pointF2 = (PointF) animatedValue;
                this.a.setX(pointF2.x);
                this.a.setY(pointF2.y);
            }
        });
        valueAnimatorOfObject.setTarget(imageViewAcquire);
        valueAnimatorOfObject.setDuration(this.h);
        Intrinsics.checkNotNull(valueAnimatorOfObject);
        if (KtvSettingHelper.LJIIJJI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat = LiveDegradeFpsAnimator.ofFloat(imageViewAcquire, "alpha", 0.0f, 1.0f);
            liveDegradeFpsAnimatorOfFloat.setFpsConfig(2);
            objectAnimatorOfFloat = liveDegradeFpsAnimatorOfFloat;
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageViewAcquire, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f);
        }
        if (KtvSettingHelper.LJIIJJI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat2 = LiveDegradeFpsAnimator.ofFloat(imageViewAcquire, "scaleX", 0.0f, 1.0f);
            liveDegradeFpsAnimatorOfFloat2.setFpsConfig(2);
            objectAnimatorOfFloat2 = liveDegradeFpsAnimatorOfFloat2;
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageViewAcquire, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 1.0f);
        }
        if (KtvSettingHelper.LJIIJJI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat3 = LiveDegradeFpsAnimator.ofFloat(imageViewAcquire, "scaleY", 0.0f, 1.0f);
            liveDegradeFpsAnimatorOfFloat3.setFpsConfig(2);
            objectAnimatorOfFloat3 = liveDegradeFpsAnimatorOfFloat3;
        } else {
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageViewAcquire, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 1.0f);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(this.h / 3);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setTarget(imageViewAcquire);
        if (KtvSettingHelper.LJIIJJI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat4 = LiveDegradeFpsAnimator.ofFloat(imageViewAcquire, "alpha", 1.0f, 0.0f);
            liveDegradeFpsAnimatorOfFloat4.setFpsConfig(2);
            objectAnimatorOfFloat4 = liveDegradeFpsAnimatorOfFloat4;
        } else {
            objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageViewAcquire, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f);
        }
        if (KtvSettingHelper.LJIIJJI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat5 = LiveDegradeFpsAnimator.ofFloat(imageViewAcquire, "scaleX", 1.0f, 0.0f);
            liveDegradeFpsAnimatorOfFloat5.setFpsConfig(2);
            objectAnimatorOfFloat5 = liveDegradeFpsAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageViewAcquire, (Property<ImageView, Float>) View.SCALE_X, 1.0f, 0.0f);
        }
        if (KtvSettingHelper.LJIIJJI()) {
            LiveDegradeFpsAnimator liveDegradeFpsAnimatorOfFloat6 = LiveDegradeFpsAnimator.ofFloat(imageViewAcquire, "scaleY", 1.0f, 0.0f);
            liveDegradeFpsAnimatorOfFloat6.setFpsConfig(2);
            objectAnimatorOfFloat6 = liveDegradeFpsAnimatorOfFloat6;
        } else {
            objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageViewAcquire, (Property<ImageView, Float>) View.SCALE_Y, 1.0f, 0.0f);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(this.h / 5);
        animatorSet2.setInterpolator(new LinearInterpolator());
        animatorSet2.setStartDelay(this.h - animatorSet2.getDuration());
        animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        animatorSet2.setTarget(imageViewAcquire);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(animatorSet, valueAnimatorOfObject, animatorSet2);
        if (this.d != null && (!r0.isEmpty())) {
            List<? extends Interpolator> list = this.d;
            if (list != null) {
                interpolator = (Interpolator) CollectionsKt___CollectionsKt.first((List) list);
            } else {
                interpolator = null;
            }
            animatorSet3.setInterpolator(interpolator);
        }
        animatorSet3.setTarget(imageViewAcquire);
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter(this, imageViewAcquire) { // from class: X.0Pr8
            public DelegateAnimatorListener _d_p;
            public final ImageView a;
            public final /* synthetic */ KtvHitAnimationView b;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.b, this.a);
                C662010PrA c662010PrA2 = this.b.a;
                ImageView imageView = this.a;
                c662010PrA2.getClass();
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                c662010PrA2.LIZ.release(imageView);
            }

            {
                Intrinsics.checkNotNullParameter(imageViewAcquire, "target");
                this.b = this;
                this.a = imageViewAcquire;
            }
        });
        animatorSet3.start();
    }
}
