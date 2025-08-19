package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.05LI, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05LI {
    public static int LJIIJ;
    public final ViewGroup LIZ;
    public final List<View> LIZIZ;
    public final Activity LIZJ;
    public C05LK LIZLLL;
    public View LJ;
    public LinearLayout LJFF;
    public View LJI;
    public final long LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;

    static {
        int i;
        if (!C751820TUj.LIZ()) {
            i = 6;
        } else {
            i = 5;
        }
        LJIIJ = i;
    }

    public final void LIZJ() {
        final LinearLayout linearLayout;
        if (!this.LJIIIZ && (linearLayout = this.LJFF) != null) {
            View view = this.LJI;
            if (view != null) {
                view.setRotation(0.0f);
            }
            ValueAnimator valueAnimatorLIZIZ = LIZIZ(this.LJIIIIZZ, 0, linearLayout);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZIZ, new AnimatorListenerAdapter() { // from class: X.04so
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.LJIIIZ = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    linearLayout.setVisibility(8);
                    this.LJIIIZ = true;
                }
            });
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(this.LJII);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorLIZIZ, objectAnimatorOfFloat);
            animatorSet.start();
        }
    }

    public final void LIZLLL() {
        final LinearLayout linearLayout;
        C05LK c05lk = this.LIZLLL;
        if (c05lk != null) {
            c05lk.LIZ();
        }
        if (this.LJIIIZ && (linearLayout = this.LJFF) != null) {
            View view = this.LJI;
            if (view != null) {
                view.setRotation(180.0f);
            }
            linearLayout.measure(0, 0);
            int measuredHeight = linearLayout.getMeasuredHeight();
            this.LJIIIIZZ = measuredHeight;
            ValueAnimator valueAnimatorLIZIZ = LIZIZ(0, measuredHeight, linearLayout);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorLIZIZ, new AnimatorListenerAdapter() { // from class: X.04sb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.LJIIIZ = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.LJIIIZ = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
                    layoutParams.height = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                    linearLayout.setVisibility(0);
                }
            });
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(this.LJII);
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorLIZIZ, objectAnimatorOfFloat);
            animatorSet.start();
        }
    }

    public final void LIZ(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(this.LIZJ, 12.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C05LI(ViewGroup toolBarContainer, List<? extends View> editToolbarList, Activity context) {
        Intrinsics.checkNotNullParameter(toolBarContainer, "toolBarContainer");
        Intrinsics.checkNotNullParameter(editToolbarList, "editToolbarList");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = toolBarContainer;
        this.LIZIZ = editToolbarList;
        this.LIZJ = context;
        this.LJII = 250L;
        this.LJIIIZ = true;
    }

    public final ValueAnimator LIZIZ(int i, int i2, View view) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.setDuration(this.LJII);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 248));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        return valueAnimatorOfInt;
    }
}
