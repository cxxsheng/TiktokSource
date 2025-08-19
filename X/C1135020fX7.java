package X;

import Y.AUListenerS210S0100000_25;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.ss.android.ugc.aweme.ug_common.lottie.RemoteLottieView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.normalize.block.NormalizedLottieGuideBlock;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fX7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135020fX7 extends AbsBlockComponent<NormalizedLottieGuideBlock> implements InterfaceC1133300fUL {
    public float c;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "normalized_lottie_guide";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1135020fX7(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c = 1.0f;
    }

    @Override // X.InterfaceC1133300fUL
    public final void LJIIJJI(float f) {
        this.c = f;
        List<NormalizedLottieGuideBlock> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            for (NormalizedLottieGuideBlock normalizedLottieGuideBlock : listLLLLLIL) {
                if (f != normalizedLottieGuideBlock.i) {
                    normalizedLottieGuideBlock.i = f;
                    normalizedLottieGuideBlock.LJJJZ();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        NormalizedLottieGuideBlock normalizedLottieGuideBlock = new NormalizedLottieGuideBlock(pendant, bContext);
        float f = this.c;
        if (f != normalizedLottieGuideBlock.i) {
            normalizedLottieGuideBlock.i = f;
            normalizedLottieGuideBlock.LJJJZ();
        }
        return normalizedLottieGuideBlock;
    }

    @Override // X.InterfaceC1133300fUL
    public final void LJIJ(boolean z, boolean z2) {
        boolean z3;
        NormalizedLottieGuideBlock normalizedLottieGuideBlockLLLLL = LLLLL(false);
        List<NormalizedLottieGuideBlock> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            for (final NormalizedLottieGuideBlock normalizedLottieGuideBlock : listLLLLLIL) {
                if (Intrinsics.areEqual(normalizedLottieGuideBlock, normalizedLottieGuideBlockLLLLL) && z) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                normalizedLottieGuideBlock.f = null;
                View view = normalizedLottieGuideBlock.c;
                if (view != null && view.getVisibility() == 0) {
                    if (z3 && z2) {
                        Animator animator = normalizedLottieGuideBlock.g;
                        if (animator != null) {
                            animator.cancel();
                        }
                        Animator animator2 = normalizedLottieGuideBlock.h;
                        if (animator2 != null) {
                            animator2.cancel();
                        }
                        normalizedLottieGuideBlock.g = null;
                        normalizedLottieGuideBlock.h = null;
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS210S0100000_25(normalizedLottieGuideBlock, 30));
                        valueAnimatorOfFloat.setDuration(133L);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.5f);
                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS210S0100000_25(normalizedLottieGuideBlock, 31));
                        valueAnimatorOfFloat2.setDuration(167L);
                        valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(1.0f, 0.0f, 0.83f, 0.83f));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0fXR
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view2 = normalizedLottieGuideBlock.c;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                RemoteLottieView remoteLottieView = normalizedLottieGuideBlock.d;
                                if (remoteLottieView != null) {
                                    remoteLottieView.clearAnimation();
                                }
                            }
                        });
                        animatorSet.start();
                        normalizedLottieGuideBlock.h = animatorSet;
                    } else {
                        View view2 = normalizedLottieGuideBlock.c;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        RemoteLottieView remoteLottieView = normalizedLottieGuideBlock.d;
                        if (remoteLottieView != null) {
                            remoteLottieView.clearAnimation();
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1133300fUL
    public final void LLLLLLLZIL(C1133220fUD c1133220fUD, boolean z, boolean z2) {
        boolean z3;
        if (c1133220fUD != null) {
            NormalizedLottieGuideBlock normalizedLottieGuideBlockLLLLL = LLLLL(true);
            List<NormalizedLottieGuideBlock> listLLLLLIL = LLLLLIL();
            if (listLLLLLIL != null) {
                for (NormalizedLottieGuideBlock normalizedLottieGuideBlock : listLLLLLIL) {
                    if (Intrinsics.areEqual(normalizedLottieGuideBlock, normalizedLottieGuideBlockLLLLL) && z) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    normalizedLottieGuideBlock.LLLLLLLZIL(c1133220fUD, z3, z2);
                }
            }
        }
    }
}
