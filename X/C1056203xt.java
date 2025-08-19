package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1056203xt extends FrameLayout {
    public Map<Integer, View> a;
    public final AnimatorSet b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.scandot.PhotoSearchScanDot", "com_ss_android_ugc_aweme_search_vision_widget_scandot_PhotoSearchScanDot_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1056203xt(Context context) {
        View viewLIZ;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d27d0, this);
        View viewLIZ2 = LIZ(R.id.wuz);
        if (viewLIZ2 != null && (viewLIZ = LIZ(R.id.wu1)) != null) {
            InterpolatorC836940Wld interpolatorC836940Wld = new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f);
            InterpolatorC836940Wld interpolatorC836940Wld2 = new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(ObjectAnimator.ofFloat(viewLIZ, "scaleX", 1.0f, 1.125f)).with(ObjectAnimator.ofFloat(viewLIZ, "scaleY", 1.0f, 1.125f)).before(ObjectAnimator.ofFloat(viewLIZ, "scaleX", 1.125f, 1.0f)).before(ObjectAnimator.ofFloat(viewLIZ, "scaleY", 1.125f, 1.0f));
            animatorSet.setDuration(1000L);
            animatorSet.setInterpolator(interpolatorC836940Wld);
            AnimatorSet animatorSet2 = new AnimatorSet();
            AnimatorSet.Builder builderPlay = animatorSet2.play(ObjectAnimator.ofFloat(viewLIZ2, "alpha", 0.65f, 0.0f));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLIZ2, "scaleX", 1.0f, 2.0f);
            objectAnimatorOfFloat.setInterpolator(interpolatorC836940Wld2);
            AnimatorSet.Builder builderWith = builderPlay.with(objectAnimatorOfFloat);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewLIZ2, "scaleY", 1.0f, 2.0f);
            objectAnimatorOfFloat2.setInterpolator(interpolatorC836940Wld2);
            builderWith.with(objectAnimatorOfFloat2);
            animatorSet2.setDuration(2000L);
            final AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.play(animatorSet).with(animatorSet2);
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03xu
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final C1056203xt c1056203xt = this.a;
                    final AnimatorSet animatorSet4 = animatorSet3;
                    TimonTransmit.android_view_View_post(c1056203xt, new Runnable() { // from class: X.03xv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1056203xt.isAttachedToWindow()) {
                                animatorSet4.start();
                            }
                        }
                    });
                }
            });
            this.b = animatorSet3;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.03xw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnimatorSet animatorSet4 = this.a.b;
                if (animatorSet4 != null) {
                    animatorSet4.start();
                }
            }
        });
    }
}
