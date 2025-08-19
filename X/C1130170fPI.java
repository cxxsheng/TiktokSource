package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fPI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1130170fPI implements InterfaceC1130540fPt {
    public final FloatViewLayout LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1130540fPt
    public final void LIZIZ() {
        C2143808Lh c2143808Lh;
        if (!(!this.LIZIZ)) {
            return;
        }
        Object tag = this.LIZ.getTag(R.id._3qo_res_0x7f0ac0fe);
        if ((tag instanceof C2143808Lh) && (c2143808Lh = (C2143808Lh) tag) != null) {
            if (this.LIZJ) {
                this.LIZJ = false;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c2143808Lh, "translationY", C303490BoG.LIZ(r3) - UIUtils.dip2Px(c2143808Lh.getContext(), 132.0f), C303490BoG.LIZ(c2143808Lh.getContext()));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                objectAnimatorOfFloat.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c2143808Lh, "translationX", 0.0f, -UIUtils.dip2Px(c2143808Lh.getContext(), 132.0f));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                objectAnimatorOfFloat2.setDuration(200L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                animatorSet.start();
                c2143808Lh.c = animatorSet;
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ, iArr);
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (c2143808Lh.d && C1128230fMA.LIZ(iArr[0], iArr[1] + this.LIZ.getHeight(), applicationContext)) {
                CampaignLogger.INSTANCE.i("FloatViewLayout", "onRecycle");
                InterfaceC1102104Cq listener = this.LIZ.getListener();
                if (listener != null) {
                    listener.LJIILLIIL(this.LIZ);
                    return;
                }
                return;
            }
            this.LIZLLL = false;
        }
    }

    @Override // X.InterfaceC1130540fPt
    public final void LIZ() {
        final C2143808Lh c2143808Lh;
        int iLIZIZ;
        if (!(!this.LIZIZ)) {
            return;
        }
        Object tag = this.LIZ.getTag(R.id._3qo_res_0x7f0ac0fe);
        if ((tag instanceof C2143808Lh) && (c2143808Lh = (C2143808Lh) tag) != null) {
            if (!this.LIZJ) {
                c2143808Lh.d = false;
                c2143808Lh.LIZ(R.id.b1).setScaleX(1.0f);
                c2143808Lh.LIZ(R.id.b1).setScaleY(1.0f);
                AnimatorSet animatorSet = c2143808Lh.c;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c2143808Lh, "translationY", C303490BoG.LIZ(c2143808Lh.getContext()), C303490BoG.LIZ(r11) - UIUtils.dip2Px(c2143808Lh.getContext(), 132.0f));
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                objectAnimatorOfFloat.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c2143808Lh, "translationX", -UIUtils.dip2Px(c2143808Lh.getContext(), 132.0f), 0.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                objectAnimatorOfFloat.setDuration(200L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.08Li
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c2143808Lh.d = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c2143808Lh.d = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c2143808Lh.LIZ(R.id.dx8).setVisibility(0);
                    }
                });
                animatorSet2.start();
                c2143808Lh.c = animatorSet2;
                this.LIZJ = true;
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ, iArr);
            if (this.LIZLLL != C1128230fMA.LIZ(iArr[0], iArr[1] + this.LIZ.getHeight(), AppContextManager.INSTANCE.getApplicationContext())) {
                boolean z = true ^ this.LIZLLL;
                this.LIZLLL = z;
                ImageView imageView = (ImageView) c2143808Lh.LIZ(R.id.mrg);
                if (imageView != null) {
                    imageView.setSelected(z);
                }
                TextView textView = (TextView) c2143808Lh.LIZ(R.id._1x6_res_0x7f0ab58d);
                if (textView != null) {
                    if (z) {
                        iLIZIZ = C817760Vvn.LIZIZ(R.color.__res_0x7f0606fb);
                    } else {
                        iLIZIZ = C817760Vvn.LIZIZ(R.color.white);
                    }
                    textView.setTextColor(iLIZIZ);
                }
                if (z) {
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c2143808Lh.LIZ(R.id.b1), "scaleY", 1.0f, 1.2f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
                    objectAnimatorOfFloat3.setDuration(200L);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(c2143808Lh.LIZ(R.id.b1), "scaleX", 1.0f, 1.2f);
                    Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
                    objectAnimatorOfFloat3.setDuration(200L);
                    animatorSet3.play(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
                    animatorSet3.start();
                    return;
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(c2143808Lh.LIZ(R.id.b1), "scaleY", 1.2f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat5, "ofFloat(...)");
                objectAnimatorOfFloat5.setDuration(200L);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(c2143808Lh.LIZ(R.id.b1), "scaleX", 1.2f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat6, "ofFloat(...)");
                objectAnimatorOfFloat5.setDuration(200L);
                animatorSet4.play(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
                animatorSet4.start();
                return;
            }
            return;
        }
        final FloatViewLayout floatViewLayout = this.LIZ;
        this.LIZIZ = true;
        final C2143808Lh c2143808Lh2 = new C2143808Lh(AppContextManager.INSTANCE.getApplicationContext());
        c2143808Lh2.b = new InterfaceC2144008Lj() { // from class: X.0fPJ
            @Override // X.InterfaceC2144008Lj
            public final void LIZ(View floatView) {
                Intrinsics.checkNotNullParameter(floatView, "floatView");
                this.LIZ.LIZIZ = false;
            }

            @Override // X.InterfaceC2144008Lj
            public final void LIZIZ(View floatView) {
                Intrinsics.checkNotNullParameter(floatView, "floatView");
                this.LIZ.LIZIZ = false;
                floatViewLayout.setTag(R.id._3qo_res_0x7f0ac0fe, floatView);
            }
        };
        TimonTransmit.android_view_View_post(c2143808Lh2, new Runnable() { // from class: X.0fM9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2143808Lh c2143808Lh3 = c2143808Lh2;
                c2143808Lh3.setX(-UIUtils.dip2Px(c2143808Lh3.getContext(), 132.0f));
                c2143808Lh2.setY(C303490BoG.LIZ(r1.getContext()));
            }
        });
        ViewParent parent = floatViewLayout.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        viewGroup.addView(c2143808Lh2, viewGroup.indexOfChild(floatViewLayout));
    }

    public C1130170fPI(FloatViewLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }
}
