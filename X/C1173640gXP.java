package X;

import android.animation.Animator;
import com.ss.android.ugc.aweme.search.voice.view.QueueLottieView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173640gXP implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ QueueLottieView a;

    public C1173640gXP(QueueLottieView queueLottieView) {
        this.a = queueLottieView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Iterator<Animator.AnimatorListener> it = this.a.getAnimatorListeners().iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(animation);
        }
        String currentAsset = this.a.getCurrentAsset();
        if (currentAsset != null) {
            Iterator<InterfaceC1173660gXR> it2 = this.a.getAssetListeners().iterator();
            while (it2.hasNext()) {
                it2.next().LIZJ(currentAsset);
            }
        }
        this.a.setCurrentAssetHasFinish(true);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.a.setCurrentAssetHasFinish(true);
        Iterator<Animator.AnimatorListener> it = this.a.getAnimatorListeners().iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(animation);
        }
        String currentAsset = this.a.getCurrentAsset();
        if (currentAsset != null) {
            Iterator<InterfaceC1173660gXR> it2 = this.a.getAssetListeners().iterator();
            while (it2.hasNext()) {
                it2.next().LIZLLL(currentAsset);
            }
        }
        if (!this.a.getAssetQueue().isEmpty()) {
            Pair<String, Integer> pairPop = this.a.getAssetQueue().pop();
            this.a.LIZJ(pairPop.getSecond().intValue(), pairPop.getFirst());
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Iterator<Animator.AnimatorListener> it = this.a.getAnimatorListeners().iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(animation);
        }
        String currentAsset = this.a.getCurrentAsset();
        if (currentAsset != null) {
            Iterator<InterfaceC1173660gXR> it2 = this.a.getAssetListeners().iterator();
            while (it2.hasNext()) {
                it2.next().LIZIZ(currentAsset);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(final Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Iterator<Animator.AnimatorListener> it = this.a.getAnimatorListeners().iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(animation);
        }
        String currentAsset = this.a.getCurrentAsset();
        if (currentAsset != null) {
            Iterator<InterfaceC1173660gXR> it2 = this.a.getAssetListeners().iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(currentAsset);
            }
        }
        if (this.a.getRepeatCount() == -1 && !this.a.getAssetQueue().isEmpty()) {
            animation.cancel();
            TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0gXQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onAnimationEnd(animation);
                }
            });
        }
    }
}
