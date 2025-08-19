package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303510BoI extends FrameLayout implements InterfaceC1130630fQ2 {
    public Map<Integer, View> a;
    public InterfaceC303530BoK b;
    public AnimatorSet c;
    public boolean d;
    public boolean e;

    @Override // X.InterfaceC1130630fQ2
    public final void LJJJI() {
    }

    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1130630fQ2
    public final boolean LJJJ() {
        return this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC303530BoK interfaceC303530BoK = this.b;
        if (interfaceC303530BoK != null) {
            interfaceC303530BoK.LIZIZ(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC303530BoK interfaceC303530BoK = this.b;
        if (interfaceC303530BoK != null) {
            interfaceC303530BoK.LIZ(this);
        }
    }

    @Override // X.InterfaceC1130630fQ2
    public final void LJJIL() {
        this.e = false;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", C303490BoG.LIZ(r2) - UIUtils.dip2Px(getContext(), 132.0f), C303490BoG.LIZ(getContext()));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationX", 0.0f, -UIUtils.dip2Px(getContext(), 132.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat2.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        this.c = animatorSet;
    }

    @Override // X.InterfaceC1130630fQ2
    public final void LIZIZ() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.d = false;
        LIZJ(R.id.b1).setScaleX(1.0f);
        LIZJ(R.id.b1).setScaleY(1.0f);
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", C303490BoG.LIZ(getContext()), C303490BoG.LIZ(r3) - UIUtils.dip2Px(getContext(), 132.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationX", -UIUtils.dip2Px(getContext(), 132.0f), 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(200L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AbstractC303550BoM() { // from class: X.0BoJ
            public DelegateAnimatorListener _d_p;

            @Override // X.AbstractC303550BoM
            public final void LIZ() {
                this.b.d = true;
            }

            {
                super(null);
            }

            @Override // X.AbstractC303550BoM, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.LIZJ(R.id.dx8).setVisibility(0);
            }
        });
        animatorSet2.start();
        this.c = animatorSet2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C303510BoI(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1f14, this, true);
    }

    @Override // X.InterfaceC1130630fQ2
    public final PointF LJJJIL(C1130750fQE view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new PointF(0.0f, C303490BoG.LIZ(getContext()) - UIUtils.dip2Px(getContext(), 240.0f));
    }

    public final View LIZJ(int i) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.ba.CloseMaskView", "com_ss_android_ugc_pendant_base_view_base_CloseMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1130630fQ2
    public final void LJJIZ(boolean z) {
        int iLIZIZ;
        ImageView imageView = (ImageView) LIZJ(R.id.mrg);
        if (imageView != null) {
            imageView.setSelected(z);
        }
        TextView textView = (TextView) LIZJ(R.id._1x6_res_0x7f0ab58d);
        if (textView != null) {
            if (z) {
                iLIZIZ = C817760Vvn.LIZIZ(R.color.__res_0x7f0606fb);
            } else {
                iLIZIZ = C817760Vvn.LIZIZ(R.color.white);
            }
            textView.setTextColor(iLIZIZ);
        }
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(LIZJ(R.id.b1), "scaleY", 1.0f, 1.2f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(LIZJ(R.id.b1), "scaleX", 1.0f, 1.2f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(200L);
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.start();
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(LIZJ(R.id.b1), "scaleY", 1.2f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        objectAnimatorOfFloat3.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(LIZJ(R.id.b1), "scaleX", 1.2f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
        objectAnimatorOfFloat3.setDuration(200L);
        animatorSet2.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        animatorSet2.start();
    }

    @Override // X.InterfaceC1130630fQ2
    public final void LJJJJ(C1130640fQ3 c1130640fQ3, C1130750fQE c1130750fQE) {
        if (c1130750fQE == null) {
            c1130640fQ3.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1130750fQE, "translationY", c1130750fQE.getTranslationY(), C303490BoG.LIZ(applicationContext));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c1130750fQE, "translationX", c1130750fQE.getTranslationX(), -UIUtils.dip2Px(applicationContext, C1129950fOw.LIZ() / 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat2.setDuration(200L);
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, c1130640fQ3);
        animatorSet.start();
    }

    @Override // X.InterfaceC1130630fQ2
    public final boolean LIZ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i2 > (C303490BoG.LIZ(r2) - UIUtils.dip2Px(getContext(), 132.0f)) + UIUtils.dip2Px(getContext(), 10.0f) && i <= UIUtils.dip2Px(getContext(), 132.0f - UIUtils.dip2Px(getContext(), 10.0f))) {
            return true;
        }
        return false;
    }
}
