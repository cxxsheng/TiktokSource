package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewBottomTabEntranceExp;
import com.ss.android.ugc.aweme.experiment.HpC2FeedAnimationOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.03qC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1008503qC extends C1FJ0 {
    public boolean LIZLLL;
    public final InterpolatorC300840Bjz LJ;
    public final InterpolatorC300840Bjz LJFF;
    public final ImageView LJI;
    public boolean LJII;

    @Override // X.C1FJ0
    public final void LJII() {
        this.LIZLLL = false;
    }

    @Override // X.C1FJ0
    public final boolean LJI() {
        this.LIZLLL = true;
        final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZIZ, "rotation", 0.0f, -360.0f);
        objectAnimatorOfFloat.setDuration(650L);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setRepeatCount(1000);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03qD
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationRepeat(animation);
                if (!this.a.LIZLLL) {
                    objectAnimatorOfFloat.setRepeatCount(0);
                }
            }
        });
        objectAnimatorOfFloat.start();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1008503qC(View root) {
        super(2, root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.LJ = new InterpolatorC300840Bjz(0.65f, 0.0f, 0.35f, 1.0f);
        this.LJFF = new InterpolatorC300840Bjz(0.33f, 1.0f, 0.68f, 1.0f);
        this.LJI = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.kpp);
        this.LJII = true;
    }

    @Override // X.C1FJ0
    public final void LIZIZ(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        ImageView imageView = this.LJI;
        if (imageView != null && this.LJII != z) {
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = -1;
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(imageView.getContext(), R.color.TextReverse);
            }
            this.LJII = z;
            Drawable drawable = imageView.getDrawable();
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                imageView.setImageDrawable(drawableMutate);
            }
        }
    }

    @Override // X.C1FJ0
    public final void LIZJ(C1FJ0 disappear, C1FJ0 appear, int i) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        if (((Boolean) C2PreviewBottomTabEntranceExp.LIZ.getValue()).booleanValue() && disappear.LIZ == 99) {
            final View view = appear.LIZIZ;
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
            view.setAlpha(0.0f);
            view.setVisibility(0);
            ViewPropertyAnimator listener = view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(350L).setListener(new AnimatorListenerAdapter() { // from class: X.03il
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view.setVisibility(0);
                    view.setAlpha(1.0f);
                    view.setScaleY(1.0f);
                    view.setScaleX(1.0f);
                }
            });
            listener.setInterpolator(this.LJFF);
            listener.start();
        } else {
            final View view2 = disappear.LIZIZ;
            view2.setScaleX(1.0f);
            view2.setVisibility(0);
            view2.setScaleY(1.0f);
            ViewPropertyAnimator duration = view2.animate().scaleX(0.0f).scaleY(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.03iz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view2.setVisibility(8);
                    view2.setScaleY(1.0f);
                    view2.setScaleX(1.0f);
                }
            }).setDuration(350L);
            if (HpC2FeedAnimationOpt.LIZ()) {
                duration.setInterpolator(this.LJ);
            }
            duration.start();
            final View view3 = appear.LIZIZ;
            view3.setScaleX(0.0f);
            view3.setScaleY(0.0f);
            view3.setVisibility(0);
            ViewPropertyAnimator listener2 = view3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(350L).setListener(new AnimatorListenerAdapter() { // from class: X.03j0
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view3.setVisibility(0);
                    view3.setScaleY(1.0f);
                    view3.setScaleX(1.0f);
                }
            });
            if (HpC2FeedAnimationOpt.LIZ()) {
                listener2.setInterpolator(this.LJ);
            }
            listener2.start();
        }
        super.LIZJ(disappear, appear, i);
    }

    @Override // X.C1FJ0
    public final void LJ(C1FJ0 disappear, C1FJ0 appear, int i) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        if (((Boolean) C2PreviewBottomTabEntranceExp.LIZ.getValue()).booleanValue() && appear.LIZ == 99) {
            final View view = disappear.LIZIZ;
            view.setVisibility(0);
            ViewPropertyAnimator duration = view.animate().alpha(0.0f).scaleX(0.0f).scaleY(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.03if
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    view.setVisibility(0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view.setVisibility(8);
                    view.setAlpha(1.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
            }).setDuration(350L);
            duration.setInterpolator(this.LJFF);
            duration.start();
        } else {
            final View view2 = disappear.LIZIZ;
            view2.setVisibility(0);
            ViewPropertyAnimator duration2 = view2.animate().alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.03aX
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    view2.setVisibility(0);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view2.setVisibility(8);
                    view2.setAlpha(1.0f);
                }
            }).setDuration(350L);
            if (HpC2FeedAnimationOpt.LIZ()) {
                duration2.setInterpolator(this.LJ);
            }
            duration2.start();
            View view3 = appear.LIZIZ;
            view3.setVisibility(0);
            view3.setScaleX(0.0f);
            view3.setScaleY(0.0f);
            ViewPropertyAnimator duration3 = view3.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: X.03av
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                }
            }).setDuration(350L);
            if (HpC2FeedAnimationOpt.LIZ()) {
                duration3.setInterpolator(this.LJ);
            }
            duration3.start();
        }
        super.LIZJ(disappear, appear, i);
    }
}
