package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.LinearLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.livesdk.chatroom.tetris.portrait.ClearScreenWaterTetris;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0620, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0620 extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ LottieAnimationView b;
    public final /* synthetic */ ClearScreenWaterTetris c;
    public final /* synthetic */ LottieAnimationView d;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (this.a) {
            this.b.removeAllAnimatorListeners();
            LinearLayout linearLayout = this.c.B;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            this.c.getClass();
            LiveVrContext.z.getClass();
            C06VI c06viLIZ = C1560805x5.LIZ();
            if (c06viLIZ != null) {
                c06viLIZ.Z50();
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView != null) {
            lottieAnimationView.setImageAssetsFolder("swipe_upDown/images");
            lottieAnimationView.setAnimation("swipe_upDown/swipeUpDown.json");
        }
        ClearScreenWaterTetris clearScreenWaterTetris = this.c;
        LottieAnimationView lottieAnimationView2 = this.d;
        clearScreenWaterTetris.getClass();
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.removeAllAnimatorListeners();
            lottieAnimationView2.addAnimatorListener(new AnonymousClass0620(true, lottieAnimationView2, clearScreenWaterTetris, lottieAnimationView2));
        }
        this.b.playAnimation();
    }

    public AnonymousClass0620(boolean z, LottieAnimationView lottieAnimationView, ClearScreenWaterTetris clearScreenWaterTetris, LottieAnimationView lottieAnimationView2) {
        this.a = z;
        this.b = lottieAnimationView;
        this.c = clearScreenWaterTetris;
        this.d = lottieAnimationView2;
    }
}
