package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.presenter.exp.PendantLayoutClipChildrenOptExp;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0fTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132850fTc {
    public final InterfaceC1126290fJ2 LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final DuxTextView LIZLLL;

    public static void LIZ(ViewGroup viewGroup) {
        ViewParent parent;
        if (viewGroup != null) {
            viewGroup.setClipChildren(true);
            parent = viewGroup.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            ViewParent parent2 = viewGroup.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent2).setClipChildren(true);
        }
    }

    public final void LIZIZ(CharSequence charSequence, final Animator.AnimatorListener animatorListener) {
        ViewGroup viewGroup;
        if (this.LIZLLL != null) {
            View view = this.LIZIZ;
            ViewParent parent = null;
            if (view instanceof ViewGroup) {
                viewGroup = (ViewGroup) view;
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                    parent = viewGroup.getParent();
                }
            } else {
                viewGroup = null;
            }
            if (parent instanceof ViewGroup) {
                ViewParent parent2 = viewGroup.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent2).setClipChildren(false);
            }
            this.LIZLLL.setText(charSequence);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZLLL, "translationY", 0.0f, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            objectAnimatorOfFloat.setDuration(700L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LIZLLL, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(700L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LIZLLL, "alpha", 1.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LIZLLL, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfFloat, animatorSet);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0fU2
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    ViewGroup viewGroup2;
                    InterfaceC1132560fT9 interfaceC1132560fT9;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationCancel(animation);
                    }
                    View view2 = this.a.LIZIZ;
                    if (view2 instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) view2;
                    } else {
                        viewGroup2 = null;
                    }
                    C1132850fTc.LIZ(viewGroup2);
                    if (PendantLayoutClipChildrenOptExp.LIZ() && (interfaceC1132560fT9 = (InterfaceC1132560fT9) this.a.LIZ.LJJ(InterfaceC1132560fT9.class)) != null) {
                        interfaceC1132560fT9.LJJIIZ();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    ViewGroup viewGroup2;
                    InterfaceC1132560fT9 interfaceC1132560fT9;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    View view2 = this.a.LIZJ;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationEnd(animation);
                    }
                    View view3 = this.a.LIZIZ;
                    if (view3 instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) view3;
                    } else {
                        viewGroup2 = null;
                    }
                    C1132850fTc.LIZ(viewGroup2);
                    if (PendantLayoutClipChildrenOptExp.LIZ() && (interfaceC1132560fT9 = (InterfaceC1132560fT9) this.a.LIZ.LJJ(InterfaceC1132560fT9.class)) != null) {
                        interfaceC1132560fT9.LJJIIZ();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    InterfaceC1132560fT9 interfaceC1132560fT9;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (PendantLayoutClipChildrenOptExp.LIZ() && (interfaceC1132560fT9 = (InterfaceC1132560fT9) this.a.LIZ.LJJ(InterfaceC1132560fT9.class)) != null) {
                        interfaceC1132560fT9.LJJIIJ();
                    }
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationStart(animation);
                    }
                    View view2 = this.a.LIZJ;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
            });
            animatorSet2.start();
            return;
        }
        View view2 = this.LIZJ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        if (animatorListener == null) {
            return;
        }
        animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
    }

    public C1132850fTc(InterfaceC1126290fJ2 pContext, View view, View view2) {
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(pContext, "pContext");
        this.LIZ = pContext;
        this.LIZIZ = view;
        this.LIZJ = view2;
        if (view2 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.axp);
        } else {
            duxTextView = null;
        }
        this.LIZLLL = duxTextView;
    }
}
