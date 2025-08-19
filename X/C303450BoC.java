package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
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
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303450BoC extends FrameLayout implements InterfaceC1136210fZ2 {
    public final ImageView a;
    public final TextView b;
    public final ImageView c;
    public AnimatorSet d;
    public boolean e;

    public View getView() {
        return this;
    }

    @Override // X.InterfaceC1136210fZ2
    public final void LIZIZ() {
        int i;
        if (this.e) {
            return;
        }
        this.e = true;
        ImageView imageView = this.a;
        if (imageView != null) {
            imageView.setScaleX(1.0f);
            imageView.setScaleY(1.0f);
        }
        ImageView imageView2 = this.a;
        if (imageView2 != null) {
            if (ABManager.getInstance().getBooleanValue(true, "pendant_new_style", 31744, false)) {
                i = R.drawable.__res_0x7f084b78;
            } else {
                i = R.drawable.__res_0x7f080aad;
            }
            imageView2.setImageResource(i);
        }
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", UIUtils.getScreenHeight(getContext()), LIZLLL(getContext()));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        setVisibility(0);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationX", -UIUtils.dip2Px(getContext(), 132.0f), 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(200L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AbstractC303550BoM() { // from class: X.0BoD
            public DelegateAnimatorListener _d_p;

            @Override // X.AbstractC303550BoM
            public final void LIZ() {
            }

            {
                super(null);
            }

            @Override // X.AbstractC303550BoM, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.dx8);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
            }
        });
        animatorSet2.start();
        this.d = animatorSet2;
    }

    public final float LIZLLL(Context context) {
        int iLIZ;
        View view;
        Object parent = getParent();
        if ((parent instanceof View) && (view = (View) parent) != null) {
            iLIZ = view.getHeight();
        } else {
            iLIZ = C303490BoG.LIZ(context);
        }
        return iLIZ - UIUtils.dip2Px(context, 132.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C303450BoC(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1f14, this, true);
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b1);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mrg);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1x6_res_0x7f0ab58d);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.mat.el.CloseMaskView", "com_ss_android_ugc_luckybird_pendant_core_view_material_element_CloseMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1136210fZ2
    public final void LJJIZ(boolean z) {
        int iLIZIZ;
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        TextView textView = this.b;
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
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "scaleY", 1.0f, 1.2f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.a, "scaleX", 1.0f, 1.2f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            objectAnimatorOfFloat.setDuration(200L);
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.start();
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.a, "scaleY", 1.2f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
        objectAnimatorOfFloat3.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.a, "scaleX", 1.2f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
        objectAnimatorOfFloat3.setDuration(200L);
        animatorSet2.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
        animatorSet2.start();
    }

    @Override // X.InterfaceC1136210fZ2
    public final void LIZJ(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = false;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationY", LIZLLL(getContext()), UIUtils.getScreenHeight(getContext()));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "translationX", 0.0f, -UIUtils.dip2Px(getContext(), 132.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
        objectAnimatorOfFloat2.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1136030fYk() { // from class: X.0BoE
            public DelegateAnimatorListener _d_p;

            {
                super(null);
            }

            @Override // X.C1136030fYk
            public final void LIZ(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.b.setVisibility(8);
            }
        });
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.start();
        this.d = animatorSet;
    }

    @Override // X.InterfaceC1136210fZ2
    public final boolean LIZ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (i2 > LIZLLL(getContext()) + UIUtils.dip2Px(getContext(), 10.0f) && i <= UIUtils.dip2Px(getContext(), 132.0f - UIUtils.dip2Px(getContext(), 10.0f))) {
            return true;
        }
        return false;
    }
}
