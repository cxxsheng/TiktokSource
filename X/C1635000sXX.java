package X;

import Y.AUListenerS215S0200000_14;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.TrayWaveControllerView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0sXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635000sXX {
    public static final int LJIIIIZZ = C1621630sBy.LIZJ(65.0f);
    public static final int LJIIIZ = C1621630sBy.LIZJ(168.0f);
    public static final int LJIIJ = C1621630sBy.LIZJ(53.0f);
    public static final int LJIIJJI = C1621630sBy.LIZJ(138.0f);
    public final HSImageView LIZ;
    public final ViewGroup LIZIZ;
    public final TrayWaveControllerView LIZJ;
    public final InterfaceC1635130sXk LIZLLL;
    public final boolean LJ;
    public final NormalGiftMessage LJFF;
    public AnimatedDrawable2 LJI;
    public AnimatorSet LJII;

    public final void LIZIZ() {
        AnimatedDrawable2 animatedDrawable2 = this.LJI;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.LJI = null;
        TrayWaveControllerView trayWaveControllerView = this.LIZJ;
        if (trayWaveControllerView != null) {
            trayWaveControllerView.LIZ();
        }
        AnimatorSet animatorSet = this.LJII;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.LJII;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.LJII;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            this.LJII = null;
        }
    }

    public final void LIZ(final boolean z) {
        Pair pair;
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.LIZIZ, "alpha", 0.0f, 1.0f).setDuration(150L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        if (this.LJ) {
            pair = new Pair(Integer.valueOf(LJIIJ), Integer.valueOf(LJIIJJI));
        } else {
            pair = new Pair(Integer.valueOf(LJIIIIZZ), Integer.valueOf(LJIIIZ));
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.addUpdateListener(new AUListenerS215S0200000_14(this, pair, 0));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0sXZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    InterfaceC1635130sXk interfaceC1635130sXk = this.LIZLLL;
                    if (interfaceC1635130sXk != null) {
                        interfaceC1635130sXk.LIZ();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    InterfaceC1635130sXk interfaceC1635130sXk;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (!z && (interfaceC1635130sXk = this.LIZLLL) != null) {
                        interfaceC1635130sXk.LIZJ();
                    }
                }
            });
            valueAnimatorOfInt.setDuration(850L);
            valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.4f, 1.0f));
        } else {
            valueAnimatorOfInt = null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.LJII = animatorSet;
        animatorSet.playTogether(valueAnimatorOfInt, duration);
        AnimatorSet animatorSet2 = this.LJII;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public C1635000sXX(HSImageView hSImageView, ViewGroup viewGroup, TrayWaveControllerView trayWaveControllerView, InterfaceC1635130sXk interfaceC1635130sXk, boolean z, NormalGiftMessage normalGiftMessage) {
        this.LIZ = hSImageView;
        this.LIZIZ = viewGroup;
        this.LIZJ = trayWaveControllerView;
        this.LIZLLL = interfaceC1635130sXk;
        this.LJ = z;
        this.LJFF = normalGiftMessage;
    }
}
