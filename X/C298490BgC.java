package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.album.widget.SmartVideoBtn;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0BgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C298490BgC {
    public static boolean LIZ;
    public static ViewPropertyAnimator LIZIZ;

    public static void LIZIZ(final View view, final boolean z) {
        TimeInterpolator c1774020w9l;
        float f;
        Intrinsics.checkNotNullParameter(view, "view");
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.04XA
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    return;
                }
                view.setVisibility(4);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    return;
                }
                view.setVisibility(0);
            }
        };
        ViewPropertyAnimator duration = view.animate().setDuration(200L);
        if (z) {
            c1774020w9l = new C1774010w9k();
        } else {
            c1774020w9l = new C1774020w9l();
        }
        ViewPropertyAnimator interpolator = duration.setInterpolator(c1774020w9l);
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        interpolator.alpha(f).setListener(animatorListenerAdapter).start();
    }

    public static void LIZJ(final View smartVideoBtn, final boolean z, boolean z2) {
        int i;
        Intrinsics.checkNotNullParameter(smartVideoBtn, "smartVideoBtn");
        if (!z2) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            smartVideoBtn.setVisibility(i);
            return;
        }
        TimonTransmit.android_view_View_post(smartVideoBtn, new Runnable() { // from class: X.0BgA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TimeInterpolator c1774020w9l;
                float width;
                final boolean z3 = z;
                final View view = smartVideoBtn;
                AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0BgB
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        SmartVideoBtn smartVideoBtn2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (z3) {
                            View view2 = view;
                            if ((view2 instanceof SmartVideoBtn) && (smartVideoBtn2 = (SmartVideoBtn) view2) != null) {
                                smartVideoBtn2.LJ();
                                return;
                            }
                            return;
                        }
                        view.setVisibility(4);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!z3) {
                            return;
                        }
                        view.setVisibility(0);
                        view.setTranslationX(r3.getWidth() + UIUtils.dip2Px(view.getContext(), 14.0f));
                        view.setAlpha(0.0f);
                    }
                };
                ViewPropertyAnimator duration = smartVideoBtn.animate().setDuration(100L);
                if (z) {
                    c1774020w9l = new C1774010w9k();
                } else {
                    c1774020w9l = new C1774020w9l();
                }
                ViewPropertyAnimator listener = duration.setInterpolator(c1774020w9l).setListener(animatorListenerAdapter);
                float f = 0.0f;
                if (z) {
                    width = 0.0f;
                } else {
                    width = smartVideoBtn.getWidth();
                }
                ViewPropertyAnimator viewPropertyAnimatorTranslationX = listener.translationX(width);
                if (z) {
                    f = 1.0f;
                }
                viewPropertyAnimatorTranslationX.alpha(f).start();
            }
        });
    }

    public static void LIZ(final View view, final boolean z, final Function0 onViewShow, final Function0 onViewGone, final float f) {
        float f2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onViewShow, "onViewShow");
        Intrinsics.checkNotNullParameter(onViewGone, "onViewGone");
        Object obj = null;
        if (z) {
            if (view.getVisibility() == 0 && view.getHeight() != 0) {
                Object tag = view.getTag();
                if (!(tag instanceof Boolean)) {
                    tag = null;
                }
                if (!Intrinsics.areEqual(tag, Boolean.TRUE)) {
                    return;
                }
            }
        } else if (view.getVisibility() == 8) {
            Object tag2 = view.getTag();
            if (tag2 instanceof Boolean) {
                obj = tag2;
            }
            if (!Intrinsics.areEqual(obj, Boolean.TRUE)) {
                return;
            }
        }
        float f3 = 0.0f;
        if (z) {
            f2 = 0.0f;
            f3 = 1.0f;
        } else {
            f2 = 1.0f;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f3).setDuration(100L);
        duration.setInterpolator(new AccelerateDecelerateInterpolator());
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.03aO
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    return;
                }
                onViewGone.invoke();
                view.setVisibility(8);
                view.setTag(Boolean.FALSE);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z) {
                    return;
                }
                onViewShow.invoke();
                view.setVisibility(0);
            }
        });
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.03aN
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                layoutParams.height = (int) (((Float) animatedValue).floatValue() * f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                if (view.getVisibility() != 0) {
                    onViewShow.invoke();
                    view.setVisibility(0);
                }
                if (!z) {
                    Object tag3 = view.getTag();
                    if (!(tag3 instanceof Boolean)) {
                        tag3 = null;
                    }
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(tag3, bool)) {
                        view.setTag(bool);
                    }
                }
            }
        });
        duration.start();
    }
}
