package X;

import android.animation.Animator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549180LYz extends AbstractC19823812aX<View> {
    public static final Keva b = Keva.getRepo("head_pose_guide_repo");

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) throws Throwable {
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewGroup viewGroup;
        LottieAnimationView lottieAnimationView;
        Window window;
        Intrinsics.checkNotNullParameter(context, "context");
        Keva keva = b;
        keva.storeInt("vr_double_click_guide_show_times", keva.getInt("vr_double_click_guide_show_times", 0) + 1);
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (fragmentActivityLIZJ != null && (window = fragmentActivityLIZJ.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context.LIZ);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        } else {
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d09f0, viewGroup, true);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id._42k_res_0x7f0ac927)) != null && (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._42j_res_0x7f0ac926)) != null) {
            lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0LdA
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    ViewGroup viewGroup2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    ViewGroup viewGroup2;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                    super.onAnimationEnd(animation, z);
                }
            });
            lottieAnimationView.playAnimation();
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
