package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view.combo;

import X.C0XNL;
import X.C1621630sBy;
import Y.AConsumerS102S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class ComboIconAnimationView extends FrameLayout {
    public static final float h = C1621630sBy.LIZJ(25.0f);
    public static final float i = C1621630sBy.LIZJ(15.0f);
    public static final float j = C1621630sBy.LIZJ(70.0f);
    public static final float k = C1621630sBy.LIZJ(35.0f);
    public long a;
    public Disposable b;
    public Disposable c;
    public Bitmap d;
    public final long e;
    public final long f;
    public final Random g;

    public final long getGiftId() {
        return this.a;
    }

    public final void setGiftId(long j2) {
        this.a = j2;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.v.com123.ComboIconAnimationView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_view_combo_ComboIconAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(int i2) {
        if (i2 != 0) {
            if (i2 == 66) {
                Disposable disposable = this.b;
                if (disposable != null) {
                    disposable.dispose();
                }
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                this.b = ObservableCompat.LIZ(0L, 2000L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 397), 174), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(131), 174), new Action() { // from class: X.0QIC
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                });
                return;
            }
            return;
        }
        Disposable disposable2 = this.b;
        if (disposable2 == null) {
            return;
        }
        disposable2.dispose();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComboIconAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 600L;
        this.f = 400L;
        this.g = new Random();
    }

    public static View LIZ(ComboIconAnimationView comboIconAnimationView, Bitmap bitmap) {
        comboIconAnimationView.getClass();
        ImageView imageView = new ImageView(comboIconAnimationView.getContext());
        imageView.setImageBitmap(bitmap);
        int i2 = (int) h;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        return imageView;
    }

    public final void LIZLLL(int i2, Bitmap bitmap) {
        int i3 = i2 % 2;
        if (i3 != 0) {
            if (i3 == 1) {
                View viewLIZ = LIZ(this, bitmap);
                addView(viewLIZ);
                float f = j;
                float f2 = -f;
                Float fValueOf = Float.valueOf(f2);
                float f3 = k;
                LIZIZ(viewLIZ, TuplesKt.to(fValueOf, Float.valueOf(f3)), 0L);
                View viewLIZ2 = LIZ(this, bitmap);
                addView(viewLIZ2);
                LIZIZ(viewLIZ2, TuplesKt.to(Float.valueOf(f), Float.valueOf(f3)), 0L);
                View viewLIZ3 = LIZ(this, bitmap);
                addView(viewLIZ3);
                LIZIZ(viewLIZ3, TuplesKt.to(Float.valueOf(i), Float.valueOf(f2)), 300L);
                return;
            }
            return;
        }
        View viewLIZ4 = LIZ(this, bitmap);
        addView(viewLIZ4);
        float f4 = j;
        float f5 = -f4;
        Float fValueOf2 = Float.valueOf(f5);
        float f6 = -k;
        LIZIZ(viewLIZ4, TuplesKt.to(fValueOf2, Float.valueOf(f6)), 0L);
        View viewLIZ5 = LIZ(this, bitmap);
        addView(viewLIZ5);
        LIZIZ(viewLIZ5, TuplesKt.to(Float.valueOf(f4), Float.valueOf(f6)), 0L);
        View viewLIZ6 = LIZ(this, bitmap);
        addView(viewLIZ6);
        LIZIZ(viewLIZ6, TuplesKt.to(Float.valueOf(-i), Float.valueOf(f5)), 300L);
    }

    public final void LIZIZ(final View view, Pair<Float, Float> pair, long j2) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationX", pair.getFirst().floatValue()).setDuration(this.e);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationY", pair.getSecond().floatValue()).setDuration(this.e);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(this.e - this.f);
        duration3.setStartDelay(this.f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(j2);
        animatorSet.playTogether(duration, duration2, duration3);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0QIA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, view);
            }
        });
        animatorSet.start();
    }
}
