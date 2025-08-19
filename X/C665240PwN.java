package X;

import Y.AUListenerS200S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665240PwN {
    public final InterfaceC665050Pw4 LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final C665280PwR LJFF;
    public final C665250PwO LJI;
    public AnimatorSet LJII;
    public AnimatorSet LJIIIIZZ;
    public AnimatorSet LJIIIZ;
    public int LJIIJ;
    public QuickInteractTask LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final float LJIILJJIL;

    public final void LIZIZ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.LJIIIIZZ;
        if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = this.LJIIIIZZ) != null) {
            animatorSet.end();
        }
        this.LJIIIIZZ = null;
    }

    public final void LIZJ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = this.LJII;
        if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = this.LJII) != null) {
            animatorSet.end();
        }
        this.LJII = null;
    }

    public final boolean LJFF() {
        AnimatorSet animatorSet;
        if (this.LJIIJ == 3 || (((animatorSet = this.LJIIIZ) != null && animatorSet.isRunning()) || this.LJIIL)) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        TextView textView;
        LIZJ();
        LIZIZ();
        C665280PwR c665280PwR = this.LJFF;
        if (c665280PwR.LIZ.getCurrentView().getId() == R.id.l1s) {
            c665280PwR.LIZ.reset();
            c665280PwR.LIZ.showNext();
        }
        c665280PwR.LJ = null;
        C665250PwO c665250PwO = this.LJI;
        c665250PwO.LIZ.setCurrentText("0");
        View nextView = c665250PwO.LIZ.getNextView();
        if ((nextView instanceof TextView) && (textView = (TextView) nextView) != null) {
            textView.setText("0");
        }
        c665250PwO.LIZLLL = "0";
    }

    public final Animator LIZLLL(long j, long j2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(j);
        valueAnimatorOfFloat.setDuration(j2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS200S0100000_15(this, 7));
        return valueAnimatorOfFloat;
    }

    public final Animator LJ(long j, long j2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setStartDelay(j);
        valueAnimatorOfFloat.setDuration(j2);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS200S0100000_15(this, 8));
        return valueAnimatorOfFloat;
    }

    public C665240PwN(View parentContext, InterfaceC665050Pw4 animationCallback) {
        Intrinsics.checkNotNullParameter(parentContext, "parentContext");
        Intrinsics.checkNotNullParameter(animationCallback, "animationCallback");
        this.LIZ = animationCallback;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentContext, R.id.qd8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentContext, R.id.i_e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentContext, R.id.l3m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentContext, R.id.l08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentContext, R.id.l12), "findViewById(...)");
        this.LJFF = new C665280PwR(parentContext);
        this.LJI = new C665250PwO(parentContext);
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getAlpha();
    }

    public final void LJII(final String score, final Function1<? super String, Unit> onNormalScoreUpdated) {
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderPlay2;
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(onNormalScoreUpdated, "onNormalScoreUpdated");
        if (LJFF()) {
            LIZJ();
            return;
        }
        LIZJ();
        this.LJIIJ = 1;
        this.LJII = new AnimatorSet();
        if (this.LJIILIIL) {
            AnimatorSet animatorSetLIZ = C665250PwO.LIZ(this.LJI, score, 0L, 4);
            AnimatorSet animatorSet = this.LJII;
            if (animatorSet != null) {
                animatorSet.play(animatorSetLIZ);
            }
        } else {
            Animator animatorLIZLLL = LIZLLL(0L, 200L);
            AnimatorSet animatorSetLIZ2 = C665250PwO.LIZ(this.LJI, score, 0L, 6);
            AnimatorSet animatorSet2 = this.LJII;
            if (animatorSet2 != null && (builderPlay2 = animatorSet2.play(animatorLIZLLL)) != null) {
                builderPlay2.before(animatorSetLIZ2);
            }
            Animator animatorLJ = LJ(500L, 200L);
            AnimatorSet animatorSet3 = this.LJII;
            if (animatorSet3 != null && (builderPlay = animatorSet3.play(animatorSetLIZ2)) != null) {
                builderPlay.before(animatorLJ);
            }
        }
        AnimatorSet animatorSet4 = this.LJII;
        if (animatorSet4 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.0PwW
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C665240PwN c665240PwN = this.a;
                    c665240PwN.LJII = null;
                    AnimatorSet animatorSet5 = c665240PwN.LJIIIZ;
                    if (animatorSet5 == null || !animatorSet5.isStarted()) {
                        this.a.LJIIJ = 0;
                    }
                    onNormalScoreUpdated.invoke(score);
                }
            });
        }
        AnimatorSet animatorSet5 = this.LJII;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    public final void LIZ(final QuickInteractTask task, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04) {
        long j;
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderPlay2;
        AnimatorSet.Builder builderPlay3;
        AnimatorSet.Builder builderPlay4;
        AnimatorSet.Builder builderPlay5;
        Intrinsics.checkNotNullParameter(task, "task");
        if (LJFF()) {
            LIZIZ();
            return;
        }
        LIZIZ();
        this.LJIIJ = 2;
        this.LJIIJJI = task;
        C665250PwO c665250PwO = this.LJI;
        String str = task.LIZIZ;
        if (this.LJIILIIL) {
            j = 0;
        } else {
            j = 300;
        }
        AnimatorSet animatorSetLIZ = C665250PwO.LIZ(c665250PwO, str, j, 4);
        AnimatorSet animatorSet = new AnimatorSet();
        this.LJIIIIZZ = animatorSet;
        if (this.LJIILIIL) {
            animatorSet.play(animatorSetLIZ);
        } else {
            Animator animatorLIZLLL = LIZLLL(0L, 200L);
            AnimatorSet animatorSet2 = this.LJIIIIZZ;
            if (animatorSet2 != null && (builderPlay = animatorSet2.play(animatorLIZLLL)) != null) {
                builderPlay.before(animatorSetLIZ);
            }
        }
        if (task.LIZJ > 0) {
            final C665280PwR c665280PwR = this.LJFF;
            c665280PwR.getClass();
            ImageUtil.LJIIL(c665280PwR.LIZIZ, task.LJ);
            c665280PwR.LIZJ.setText(task.LJFF);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setStartDelay(300L);
            valueAnimatorOfFloat.setDuration(350L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS200S0100000_15(c665280PwR, 10));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0PwT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c665280PwR.LIZJ.clearAnimation();
                    c665280PwR.LIZLLL.clearAnimation();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c665280PwR.LIZIZ.setVisibility(0);
                    InterfaceC311380C2j.LJJJJJL.getClass();
                    InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
                    if (interfaceC311380C2jLIZ != null) {
                        interfaceC311380C2jLIZ.Y1(task);
                    }
                }
            });
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt.setDuration(350L);
            valueAnimatorOfInt.setStartDelay(300L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0BUE
                public DelegateAnimatorListener _d_p;

                /* JADX WARN: Code restructure failed: missing block: B:39:0x00d4, code lost:
                
                    r2 = "guest";
                 */
                /* JADX WARN: Removed duplicated region for block: B:114:0x01b2 A[EDGE_INSN: B:114:0x01b2->B:100:0x01b2 BREAK  A[LOOP:3: B:88:0x018d->B:115:?], SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:62:0x0132 A[EDGE_INSN: B:107:0x0132->B:62:0x0132 BREAK  A[LOOP:1: B:50:0x010e->B:109:?]] */
                /* JADX WARN: Removed duplicated region for block: B:64:0x013d  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x0172 A[EDGE_INSN: B:110:0x0172->B:81:0x0172 BREAK  A[LOOP:2: B:69:0x014d->B:112:?]] */
                /* JADX WARN: Removed duplicated region for block: B:83:0x017d  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x0193  */
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onAnimationStart(android.animation.Animator r8) {
                    /*
                        Method dump skipped, instructions count: 447
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BUE.onAnimationStart(android.animation.Animator):void");
                }
            });
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.play(valueAnimatorOfFloat).with(valueAnimatorOfInt);
            AnimatorSet animatorSet4 = this.LJIIIIZZ;
            if (animatorSet4 != null && (builderPlay5 = animatorSet4.play(animatorSetLIZ)) != null) {
                builderPlay5.before(animatorSet3);
            }
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.03aM
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    Function0<Unit> function05 = function03;
                    if (function05 != null) {
                        function05.invoke();
                    }
                }
            });
            long j2 = (task.LIZJ * 1000) - 350;
            final C665280PwR c665280PwR2 = this.LJFF;
            c665280PwR2.getClass();
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setStartDelay(j2);
            valueAnimatorOfFloat2.setDuration(350L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS200S0100000_15(c665280PwR2, 9));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0Pwa
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c665280PwR2.LIZIZ.setVisibility(8);
                }
            });
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 1);
            valueAnimatorOfInt2.setDuration(350L);
            valueAnimatorOfInt2.setStartDelay(j2);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new AnimatorListenerAdapter() { // from class: X.0BUF
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c665280PwR2.LJ = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (c665280PwR2.LIZ.getCurrentView().getId() == R.id.l1s) {
                        c665280PwR2.LIZ.showNext();
                    }
                }
            });
            AnimatorSet animatorSet5 = new AnimatorSet();
            animatorSet5.play(valueAnimatorOfFloat2).with(valueAnimatorOfInt2);
            AnimatorSet animatorSet6 = this.LJIIIIZZ;
            if (animatorSet6 != null && (builderPlay4 = animatorSet6.play(animatorSet3)) != null) {
                builderPlay4.before(animatorSet5);
            }
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.03aj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    Function0<Unit> function05 = function04;
                    if (function05 != null) {
                        function05.invoke();
                    }
                }
            });
            if (!this.LJIILIIL) {
                Animator animatorLJ = LJ(j2, 350L);
                AnimatorSet animatorSet7 = this.LJIIIIZZ;
                if (animatorSet7 != null && (builderPlay3 = animatorSet7.play(animatorSet5)) != null) {
                    builderPlay3.with(animatorLJ);
                }
            }
        } else if (!this.LJIILIIL) {
            Animator animatorLJ2 = LJ(500L, 200L);
            AnimatorSet animatorSet8 = this.LJIIIIZZ;
            if (animatorSet8 != null && (builderPlay2 = animatorSet8.play(animatorSetLIZ)) != null) {
                builderPlay2.before(animatorLJ2);
            }
        }
        AnimatorSet animatorSet9 = this.LJIIIIZZ;
        if (animatorSet9 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet9, new AnimatorListenerAdapter() { // from class: X.0PwS
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    Function0<Unit> function05 = function0;
                    if (function05 != null) {
                        function05.invoke();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    Function0<Unit> function05 = function02;
                    if (function05 != null) {
                        function05.invoke();
                    }
                    C665240PwN c665240PwN = this;
                    c665240PwN.LJIIJJI = null;
                    c665240PwN.LJIIIIZZ = null;
                    AnimatorSet animatorSet10 = c665240PwN.LJIIIZ;
                    if (animatorSet10 != null && animatorSet10.isStarted()) {
                        return;
                    }
                    this.LJIIJ = 0;
                    InterfaceC311380C2j.LJJJJJL.getClass();
                    InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
                    if (interfaceC311380C2jLIZ == null) {
                        return;
                    }
                    interfaceC311380C2jLIZ.w0(task);
                }
            });
        }
        AnimatorSet animatorSet10 = this.LJIIIIZZ;
        if (animatorSet10 != null) {
            animatorSet10.start();
        }
    }
}
