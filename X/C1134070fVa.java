package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.view.gift.NewGiftPendant;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fVa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134070fVa extends AbstractC1134050fVY implements InterfaceC1131660fRh {
    public final String c;
    public TextView d;
    public DuxTextSwitcher e;
    public View f;
    public final RunnableC1134080fVb g;

    public final View LIZLLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.f == null) {
            View view = this.b;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s9__res_0x7f0a7e8d);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        return this.f;
    }

    public final DuxTextSwitcher LJJIJL() {
        DuxTextSwitcher duxTextSwitcher;
        if (this.e == null) {
            View view = this.b;
            if (view != null) {
                duxTextSwitcher = (DuxTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s9z);
            } else {
                duxTextSwitcher = null;
            }
            this.e = duxTextSwitcher;
        }
        return this.e;
    }

    public final TextView LJJJZ() {
        TextView textView;
        if (this.d == null) {
            View view = this.b;
            if (view != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2vk_res_0x7f0abb71);
            } else {
                textView = null;
            }
            this.d = textView;
        }
        return this.d;
    }

    @Override // X.InterfaceC1133400fUV
    public final void show() {
        View viewLIZLLL = LIZLLL();
        if (viewLIZLLL != null) {
            viewLIZLLL.setScaleX(1.0f);
        }
        View viewLIZLLL2 = LIZLLL();
        if (viewLIZLLL2 != null) {
            viewLIZLLL2.setScaleY(1.0f);
        }
        View viewLIZLLL3 = LIZLLL();
        if (viewLIZLLL3 != null) {
            viewLIZLLL3.setAlpha(1.0f);
        }
        UIUtils.setViewVisibility(LJJJZ(), 0);
        UIUtils.setViewVisibility(LIZLLL(), 0);
        UIUtils.setViewVisibility(this.b, 0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0fVb] */
    public C1134070fVa(NewGiftPendant pendant) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        this.c = "ShoppingTabCapsuleBlock";
        this.g = new Runnable() { // from class: X.0fVb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1134070fVa c1134070fVa = this.a;
                TextView textViewLJJJZ = c1134070fVa.LJJJZ();
                if (textViewLJJJZ != null) {
                    textViewLJJJZ.setVisibility(8);
                }
                DuxTextSwitcher duxTextSwitcherLJJIJL = c1134070fVa.LJJIJL();
                if (duxTextSwitcherLJJIJL != null) {
                    duxTextSwitcherLJJIJL.setVisibility(0);
                }
                DuxTextSwitcher duxTextSwitcherLJJIJL2 = c1134070fVa.LJJIJL();
                if (duxTextSwitcherLJJIJL2 != null) {
                    duxTextSwitcherLJJIJL2.e = 0;
                    duxTextSwitcherLJJIJL2.f = 0;
                    duxTextSwitcherLJJIJL2.LIZIZ();
                }
            }
        };
    }

    @Override // X.InterfaceC1131660fRh
    public final void LLLLIILL(final Function0 function0, boolean z) {
        ALog.i(this.c, "hideWithAnimation");
        if (z && this.b != null) {
            LJJLIIJ(new AnimatorListenerAdapter() { // from class: X.0fVZ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.hide();
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }
            }, false);
            return;
        }
        hide();
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LJJLIIJ(final Animator.AnimatorListener animatorListener, boolean z) {
        if (this.b != null && LIZLLL() != null) {
            View viewLIZLLL = LIZLLL();
            if (viewLIZLLL != null) {
                AnimatorSet animatorSet = new AnimatorSet();
                if (z) {
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(viewLIZLLL, PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.05f), PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.05f));
                    objectAnimatorOfPropertyValuesHolder.setDuration(150L);
                    viewLIZLLL.setPivotX(UnitUtils.dp2px(25.0d));
                    viewLIZLLL.setPivotY(0.0f);
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(viewLIZLLL, PropertyValuesHolder.ofFloat("scaleX", 1.05f, 1.0f), PropertyValuesHolder.ofFloat("scaleX", 1.05f, 1.0f));
                    objectAnimatorOfPropertyValuesHolder2.setDuration(100L);
                    viewLIZLLL.setPivotX(UnitUtils.dp2px(25.0d));
                    viewLIZLLL.setPivotY(0.0f);
                    animatorSet.setInterpolator(new C1138570fcq(0.33f, 0.0f, 0.67f, 1.0f));
                    animatorSet.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
                } else {
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(viewLIZLLL, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.0f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.0f));
                    objectAnimatorOfPropertyValuesHolder3.setDuration(200L);
                    viewLIZLLL.setPivotX(UnitUtils.dp2px(25.0d));
                    viewLIZLLL.setPivotY(0.0f);
                    objectAnimatorOfPropertyValuesHolder3.setInterpolator(new C1138570fcq(0.62f, 0.0f, 0.67f, 0.0f));
                    animatorSet.play(objectAnimatorOfPropertyValuesHolder3);
                }
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03rk
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationCancel(animation);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationEnd(animation);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationRepeat(animation);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Animator.AnimatorListener animatorListener2 = animatorListener;
                        if (animatorListener2 != null) {
                            animatorListener2.onAnimationStart(animation);
                        }
                    }
                });
                animatorSet.start();
                return;
            }
            return;
        }
        ALog.e(this.c, "playAnimation, contentView=null");
        animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
    }
}
