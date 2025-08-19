package X;

import android.animation.Animator;
import android.content.Context;
import android.os.Message;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736730vBc implements WeakHandler.IHandler {
    public final int a;
    public ViewGroup b;
    public final LottieAnimationView c;

    public C1736730vBc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 100;
        QmiHandler.setName2(new WeakHandler(C558860LpB.LIZ(), this), "DEmojiLottieController_<init>_mHandler");
        this.c = new LottieAnimationView(context);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == this.a && (message.obj instanceof C1736740vBd)) {
            LottieAnimationView lottieAnimationView = this.c;
            if (lottieAnimationView != null) {
                lottieAnimationView.removeAllAnimatorListeners();
            }
            LottieAnimationView lottieAnimationView2 = this.c;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0vBb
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
                        this.a.getClass();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1736730vBc c1736730vBc = this.a;
                        ViewGroup viewGroup = c1736730vBc.b;
                        if (viewGroup != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1736730vBc.c);
                        }
                        this.a.getClass();
                        this.a.getClass();
                    }
                });
            }
        }
    }
}
