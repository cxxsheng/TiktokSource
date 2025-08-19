package X;

import Y.ATListenerS630S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.lottie.LottieComposition;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dje, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1065910dje extends AbstractViewOnAttachStateChangeListenerC1064560dhT implements InterfaceC856300Xbl {
    public ConstraintLayout d;
    public TextView e;
    public LottieAnimationView f;

    @Override // X.InterfaceC856300Xbl
    public final void dismissPopView() {
    }

    @Override // X.InterfaceC856300Xbl
    public final View getRootView() {
        return this.d;
    }

    public C1065910dje(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // X.AbstractViewOnAttachStateChangeListenerC1064560dhT
    public final void LIZJ(View parentView) {
        String strLJJJJZ;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.d = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.zl9);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.zl__res_0x7f0aa704);
        this.e = textView;
        if (textView != null) {
            if (AnonymousClass0186.LIZ > 0) {
                strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f110970);
            } else {
                strLJJJJZ = C1044620dBJ.LJJJJZ(R.string.__res_0x7f11096f);
            }
            textView.setText(strLJJJJZ);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            C1038490d1Q.LIZ(textView2, 20.0f, 1.0f);
        }
        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.zl8);
        if (lottieAnimationView != null) {
            lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0djj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ConstraintLayout constraintLayout = this.a.d;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ConstraintLayout constraintLayout = this.a.d;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(8);
                    }
                }
            });
        } else {
            lottieAnimationView = null;
        }
        this.f = lottieAnimationView;
        C1FRZ c1frz = C1FRZ.LIZ;
        InterfaceC2311041FRj interfaceC2311041FRj = new InterfaceC2311041FRj() { // from class: X.0djh
            @Override // X.InterfaceC2311041FRj
            public final void onFailure(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // X.InterfaceC2311041FRj
            public final void LIZIZ(LottieComposition lottieComposition) {
                Intrinsics.checkNotNullParameter(lottieComposition, "lottieComposition");
                LottieAnimationView lottieAnimationView2 = this.LIZ.f;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setImageAssetDelegate(null);
                    lottieAnimationView2.setComposition(lottieComposition);
                    lottieAnimationView2.setRepeatCount(3);
                }
                C1065910dje c1065910dje = this.LIZ;
                LottieAnimationView lottieAnimationView3 = c1065910dje.f;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.cancelAnimation();
                    ConstraintLayout constraintLayout = c1065910dje.d;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    lottieAnimationView3.playAnimation();
                    C1053000dOp.LJI("CommentFeed: swipeUp guide anim");
                }
            }
        };
        c1frz.getClass();
        C1FRZ.LJI("commentFingerSwipeUp", interfaceC2311041FRj, null, false);
        ConstraintLayout constraintLayout = this.d;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(constraintLayout, new ATListenerS630S0100000_24(this, 2));
        }
    }
}
