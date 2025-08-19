package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.gestureguide.GestureType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03jD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C965203jD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final ViewGroup viewGroup, GestureType gestureType, String str) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0fc8, viewGroup, false);
        viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hsm);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hsn);
                if (textView != null) {
                    textView.setText(str);
                }
                if (duxGuestureGuideLottieAnimationView != null) {
                    duxGuestureGuideLottieAnimationView.LIZJ(gestureType, DuxGuestureGuideLottieAnimationView.FromMode.Code);
                    duxGuestureGuideLottieAnimationView.playAnimation();
                    duxGuestureGuideLottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03iy
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ViewGroup viewGroup2 = viewGroup;
                            View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.hsm);
                            if (lottieAnimationView != null) {
                                lottieAnimationView.cancelAnimation();
                            }
                            view.setVisibility(8);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                        }
                    });
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnTouchListener() { // from class: X.03jC
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            ViewGroup viewGroup2 = viewGroup;
                            View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.hsm);
                            if (lottieAnimationView != null) {
                                lottieAnimationView.cancelAnimation();
                            }
                            view2.setVisibility(8);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view2);
                            return false;
                        }
                    });
                }
            }
        }
    }
}
