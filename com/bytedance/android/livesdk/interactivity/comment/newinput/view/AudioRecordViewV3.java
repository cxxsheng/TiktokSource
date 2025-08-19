package com.bytedance.android.livesdk.interactivity.comment.newinput.view;

import X.C0XNL;
import X.InterfaceC1584320rDn;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AudioRecordViewV3 extends FrameLayout {
    public InterfaceC1584320rDn a;
    public final ConstraintLayout b;
    public final AudioWaveViewV3 c;
    public final ConstraintLayout d;
    public final ConstraintLayout e;
    public final LottieAnimationView f;
    public int g;
    public boolean h;

    public final InterfaceC1584320rDn getFinishListener() {
        return this.a;
    }

    public final void LIZIZ() {
        this.g = 0;
        this.c.LIZ();
        this.f.pauseAnimation();
    }

    public final void setFinishListener(InterfaceC1584320rDn interfaceC1584320rDn) {
        this.a = interfaceC1584320rDn;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.new18.v.AudioRecordViewV3", "com_bytedance_android_livesdk_interactivity_comment_newinput_view_AudioRecordViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(150L);
        objectAnimatorOfFloat.start();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(150L);
        objectAnimatorOfFloat2.setStartDelay(100L);
        objectAnimatorOfFloat2.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecordViewV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4220, this);
        setBackgroundResource(R.drawable.__res_0x7f085fe4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a9__res_0x7f0a0c47);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.a_a_res_0x7f0a0c49);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (AudioWaveViewV3) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a73);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a7__res_0x7f0a0bf6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a8a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = lottieAnimationView;
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0rDk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                InterfaceC1584320rDn finishListener = this.a.getFinishListener();
                if (finishListener != null) {
                    finishListener.LIZ();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r5, boolean r6) {
        /*
            r4 = this;
            int r3 = r4.g
            if (r5 != r3) goto L5
            return
        L5:
            r2 = 3
            r1 = 1
            if (r5 == r1) goto L56
            r0 = 2
            if (r5 == r0) goto L28
            if (r5 != r2) goto L66
            if (r3 != r1) goto L1c
            if (r6 == 0) goto L1b
            androidx.constraintlayout.widget.ConstraintLayout r1 = r4.d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r4.b
            LIZ(r1, r0)
        L19:
            r4.g = r5
        L1b:
            return
        L1c:
            if (r3 != r0) goto L66
            if (r6 == 0) goto L1b
            androidx.constraintlayout.widget.ConstraintLayout r1 = r4.d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r4.e
            LIZ(r1, r0)
            goto L19
        L28:
            if (r3 != r1) goto L3f
            boolean r0 = r4.h
            if (r0 != 0) goto L35
            r4.h = r1
            com.airbnb.lottie.LottieAnimationView r0 = r4.f
            r0.playAnimation()
        L35:
            if (r6 == 0) goto L1b
            androidx.constraintlayout.widget.ConstraintLayout r1 = r4.e
            androidx.constraintlayout.widget.ConstraintLayout r0 = r4.b
            LIZ(r1, r0)
            goto L19
        L3f:
            if (r3 != r2) goto L66
            boolean r0 = r4.h
            if (r0 != 0) goto L4c
            r4.h = r1
            com.airbnb.lottie.LottieAnimationView r0 = r4.f
            r0.playAnimation()
        L4c:
            if (r6 == 0) goto L1b
            androidx.constraintlayout.widget.ConstraintLayout r1 = r4.e
            androidx.constraintlayout.widget.ConstraintLayout r0 = r4.d
            LIZ(r1, r0)
            goto L19
        L56:
            boolean r0 = r4.h
            if (r0 != 0) goto L66
            if (r3 != r2) goto L66
            if (r6 == 0) goto L1b
            androidx.constraintlayout.widget.ConstraintLayout r1 = r4.b
            androidx.constraintlayout.widget.ConstraintLayout r0 = r4.d
            LIZ(r1, r0)
            goto L19
        L66:
            if (r6 == 0) goto L1b
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.view.AudioRecordViewV3.LIZJ(int, boolean):void");
    }
}
