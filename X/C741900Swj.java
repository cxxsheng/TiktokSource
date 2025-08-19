package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0Swj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741900Swj {
    public final ViewGroup LIZ;
    public final ViewGroup LIZIZ;
    public final View LIZJ;
    public View LIZLLL;
    public final int LJ;
    public final int LJFF;
    public int LJI;
    public float LJII;
    public int LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public int LJIIL;

    public static float LIZ(float f) {
        if (f >= 0.0f) {
            return ((f + 180.0f) % 360.0f) - 180.0f;
        }
        return LIZ(360.0f - ((-f) % 360.0f));
    }

    public final void LIZIZ(Animator.AnimatorListener animatorListener) {
        ViewGroup viewGroup;
        ViewParent parent = this.LIZLLL.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            viewGroup.indexOfChild(this.LIZLLL);
        }
        this.LJI = (int) this.LIZLLL.getX();
        View view = this.LIZLLL;
        this.LJII = view.getX() + (((1 - view.getScaleX()) * view.getWidth()) / 2);
        this.LJIIIIZZ = (int) this.LIZLLL.getY();
        this.LJIIJ = this.LIZLLL.getScaleX();
        this.LJIIJJI = this.LIZLLL.getScaleY();
        this.LJIIIZ = this.LIZLLL.getRotation();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZJ, "scaleX", this.LJIIJ, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZJ, "scaleY", this.LJIIJJI, 1.0f);
        Pair pair = new Pair(Integer.valueOf(this.LJI + this.LJ), Integer.valueOf(this.LJIIIIZZ + this.LJFF));
        Pair pair2 = new Pair(Integer.valueOf((this.LIZ.getMeasuredWidth() - this.LIZJ.getMeasuredWidth()) / 2), Integer.valueOf(this.LJIIL));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZJ, "translationX", ((Number) pair.getFirst()).intValue() - ((Number) pair2.getFirst()).intValue(), 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LIZJ, "translationY", ((Number) pair.getSecond()).intValue() - ((Number) pair2.getSecond()).intValue(), 0.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LIZJ, "rotation", LIZ(this.LJIIIZ), 0.0f);
        this.LIZJ.setX(((Number) pair.getFirst()).intValue() - ((Number) pair2.getFirst()).intValue());
        this.LIZJ.setY(((Number) pair.getSecond()).intValue() - ((Number) pair2.getSecond()).intValue());
        this.LIZJ.setVisibility(0);
        this.LIZLLL.setVisibility(4);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat5);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
        animatorSet.start();
    }

    public final void LIZJ(Animator.AnimatorListener animatorListener) {
        this.LIZLLL.setVisibility(4);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZJ, "scaleX", 1.0f, this.LJIIJ);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZJ, "scaleY", 1.0f, this.LJIIJJI);
        Pair pair = new Pair(Integer.valueOf((this.LIZ.getMeasuredWidth() - this.LIZJ.getMeasuredWidth()) / 2), Integer.valueOf(this.LJIIL));
        if (this.LJI - this.LJ < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            if (this.LJII == 0.0f) {
                this.LJI = ((int) (((int) r1) - (((1 - this.LJIIJ) / 2) * this.LIZLLL.getWidth()))) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                this.LJI = (int) (((int) r1) - (((1 - this.LJIIJ) / 2) * this.LIZLLL.getWidth()));
            }
        }
        if (this.LJI + (this.LIZJ.getWidth() * this.LJIIJ) > this.LIZIZ.getWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            this.LJI = (int) (((this.LIZIZ.getWidth() - (this.LIZJ.getWidth() * this.LJIIJ)) - ((this.LIZJ.getWidth() * (1 - this.LJIIJ)) * 0.5d)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Pair pair2 = new Pair(Integer.valueOf(this.LJI + this.LJ), Integer.valueOf(this.LJIIIIZZ + this.LJFF));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZJ, "translationX", 0.0f, ((Number) pair2.getFirst()).intValue() - ((Number) pair.getFirst()).intValue());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LIZJ, "translationY", 0.0f, ((Number) pair2.getSecond()).intValue() - ((Number) pair.getSecond()).intValue());
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.LIZJ, "rotation", 0.0f, LIZ(this.LJIIIZ));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat5);
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        if (animatorListener != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListener);
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0Swk
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LIZLLL.setX(r0.LJI);
                this.a.LIZLLL.setY(r0.LJIIIIZZ);
                this.a.LIZLLL.setVisibility(0);
                final C741900Swj c741900Swj = this.a;
                TimonTransmit.android_view_View_postDelayed(c741900Swj.LIZJ, new Runnable() { // from class: X.0Swn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c741900Swj.LIZJ.setVisibility(4);
                    }
                }, 10L);
            }
        });
        animatorSet.start();
    }

    public C741900Swj(MeasureFrameLayout editContainer, ViewGroup stickerContainer, ConstraintLayout editStickerView, View stickerView) {
        Intrinsics.checkNotNullParameter(editContainer, "editContainer");
        Intrinsics.checkNotNullParameter(stickerContainer, "stickerContainer");
        Intrinsics.checkNotNullParameter(editStickerView, "editStickerView");
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        this.LIZ = editContainer;
        this.LIZIZ = stickerContainer;
        this.LIZJ = editStickerView;
        this.LIZLLL = stickerView;
        this.LJIIJ = 0.8f;
        this.LJIIJJI = 0.8f;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(editContainer, iArr);
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(stickerContainer, iArr2);
        this.LJ = iArr2[0] - iArr[0];
        this.LJFF = iArr2[1] - iArr[1];
    }
}
