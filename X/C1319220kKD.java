package X;

import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0kKD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319220kKD {
    public final View LIZ;
    public final View LIZIZ;
    public final RadiusLayout LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final View LJI;
    public final View LJII;
    public Animator LJIIIIZZ;
    public Animator LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;

    public final void LIZ(long j) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(j);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 29));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new C1319190kKA() { // from class: X.0kKH
            public DelegateAnimatorListener _d_p;

            @Override // X.C1319190kKA, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewExtensionsKt.LJIIIIZZ(this.a.LJFF);
                ViewExtensionsKt.LJIIIIZZ(this.a.LIZIZ);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS212S0100000_28(this, 28));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new C1319190kKA() { // from class: X.0kKI
            public DelegateAnimatorListener _d_p;

            @Override // X.C1319190kKA, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewExtensionsKt.LJIIIIZZ(this.a.LJI);
            }
        });
        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.playSequentially(LIZIZ(true), animatorSet2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new C1319190kKA() { // from class: X.0kKG
            public DelegateAnimatorListener _d_p;

            @Override // X.C1319190kKA, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL.setClickable(true);
                this.a.LJIIJ = false;
            }

            @Override // X.C1319190kKA, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZLLL.setClickable(false);
                ViewExtensionsKt.makeGone(this.a.LJII);
            }
        });
        animatorSet.start();
        this.LJIIIIZZ = animatorSet;
    }

    public final Animator LIZIZ(boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        if (z) {
            valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        } else {
            valueAnimatorOfFloat = ObjectAnimator.ofFloat(1.0f, 0.0f);
        }
        valueAnimatorOfFloat.setDuration(1000L);
        int i = this.LJIILLIIL;
        int i2 = this.LJIIZILJ;
        final int width = this.LJIIJJI;
        if (width == -1) {
            width = this.LIZ.getWidth();
        }
        final int height = this.LJIIL;
        if (height == -1) {
            height = this.LIZ.getHeight();
        }
        final int i3 = i - width;
        final int i4 = i2 - height;
        final int i5 = this.LJIILL;
        final float fApplyDimension = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0kKE
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                int i6;
                int i7;
                int i8;
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                C1319220kKD c1319220kKD = this.a;
                int i9 = width;
                int i10 = height;
                int i11 = i3;
                int i12 = i4;
                int i13 = i5;
                float f = fApplyDimension;
                UIUtils.updateLayout(c1319220kKD.LIZJ, (int) (i9 + (i11 * fFloatValue)), (int) (i10 + (i12 * fFloatValue)));
                c1319220kKD.LIZJ.setTranslationY(i13 * fFloatValue);
                c1319220kKD.LIZJ.setRadius(f * fFloatValue);
                int i14 = c1319220kKD.LJIIL;
                if (i14 != -1 && (i6 = c1319220kKD.LJIIJJI) != -1 && (i7 = c1319220kKD.LJIILJJIL) != -1 && (i8 = c1319220kKD.LJIILIIL) != -1) {
                    int i15 = (int) (i6 + (i8 * fFloatValue));
                    int i16 = (int) (i14 + (i7 * fFloatValue));
                    UIUtils.updateLayout(c1319220kKD.LIZLLL, i15, i16);
                    UIUtils.updateLayout(c1319220kKD.LJ, i15, i16);
                }
            }
        });
        return valueAnimatorOfFloat;
    }

    public C1319220kKD(View root, View videoWindowBg, RadiusLayout videoFrame, View videoContainer, CoverImageView videoCover, ConstraintLayout windowHolderFrame, ConstraintLayout operateFrame, DuxImageView exitFsBtn) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(videoWindowBg, "videoWindowBg");
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        Intrinsics.checkNotNullParameter(videoCover, "videoCover");
        Intrinsics.checkNotNullParameter(windowHolderFrame, "windowHolderFrame");
        Intrinsics.checkNotNullParameter(operateFrame, "operateFrame");
        Intrinsics.checkNotNullParameter(exitFsBtn, "exitFsBtn");
        this.LIZ = root;
        this.LIZIZ = videoWindowBg;
        this.LIZJ = videoFrame;
        this.LIZLLL = videoContainer;
        this.LJ = videoCover;
        this.LJFF = windowHolderFrame;
        this.LJI = operateFrame;
        this.LJII = exitFsBtn;
        this.LJIIJ = true;
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LJIILIIL = -1;
        this.LJIILJJIL = -1;
        this.LJIILL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 55, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIILLIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 315, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIIZILJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, LivePhotoEditExperiments.DEFAULT, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
