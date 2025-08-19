package X;

import Y.AUListenerS204S0100000_19;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.ui.button.BackButton;
import com.ss.android.ugc.aweme.account.ui.button.CloseButton;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0VLE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VLE {
    public static final /* synthetic */ int LJIJI = 0;
    public final BaseAccountFlowFragment LIZ;
    public final SmartImageView LIZIZ;
    public final View LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final CloseButton LJFF;
    public final BackButton LJI;
    public final DuxTextView LJII;
    public AnimatorSet LJIIIIZZ;
    public AnimatorSet LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public final ConstraintLayout.LayoutParams LJIIZILJ;
    public final boolean LJIJ;

    public final void LJI() {
        FragmentActivity activity;
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        if (baseAccountFlowFragment != null && (activity = baseAccountFlowFragment.getActivity()) != null && !activity.isFinishing()) {
            if (this.LIZ.TV()) {
                this.LJIIJJI = false;
                this.LJIIL = true;
                ((ViewGroup.MarginLayoutParams) this.LJIIZILJ).topMargin = this.LJIILL;
            } else {
                this.LJIIJJI = true;
                this.LJIIL = false;
                ((ViewGroup.MarginLayoutParams) this.LJIIZILJ).topMargin = this.LJIILLIIL;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, this.LJIIZILJ);
        }
    }

    public final void LIZ() {
        this.LJIIIZ = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(100L);
        valueAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0VLG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LJFF();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                BaseAccountFlowFragment baseAccountFlowFragment = this.a.LIZ;
                if ((baseAccountFlowFragment instanceof BaseAccountLoginFragment) && ((BaseAccountLoginFragment) baseAccountFlowFragment).eW()) {
                    this.a.LJFF();
                    return;
                }
                SmartImageView smartImageView = this.a.LIZIZ;
                if (smartImageView == null) {
                    return;
                }
                smartImageView.setVisibility(0);
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS204S0100000_19(this, 2));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.LJIILLIIL, this.LJIILL);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS204S0100000_19(this, 1));
        AnimatorSet animatorSet = this.LJIIIZ;
        AnimatorSet animatorSet2 = null;
        if (animatorSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restoreAnimatorSet");
            animatorSet = null;
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0VLF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0VLE c0vle = this.a;
                c0vle.LJIIL = true;
                c0vle.LJIIJJI = false;
                if (c0vle.LJIIJ) {
                    c0vle.LJIIJ = false;
                    c0vle.LJ();
                } else {
                    c0vle.LJI();
                }
            }
        });
        AnimatorSet animatorSet3 = this.LJIIIZ;
        if (animatorSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("restoreAnimatorSet");
        } else {
            animatorSet2 = animatorSet3;
        }
        animatorSet2.play(valueAnimatorOfFloat).with(valueAnimatorOfInt);
    }

    public final void LIZIZ() {
        this.LJIIIIZZ = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0VLI
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                this.a.LJFF();
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS204S0100000_19(this, 4));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.LJIILL, this.LJIILLIIL);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS204S0100000_19(this, 3));
        AnimatorSet animatorSet = this.LJIIIIZZ;
        AnimatorSet animatorSet2 = null;
        if (animatorSet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shrinkAnimatorSet");
            animatorSet = null;
        }
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0VLH
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C0VLE c0vle = this.a;
                c0vle.LJIIJJI = true;
                c0vle.LJIIL = false;
                if (c0vle.LJIIJ) {
                    c0vle.LJIIJ = false;
                    c0vle.LIZLLL();
                } else {
                    c0vle.LJI();
                }
            }
        });
        AnimatorSet animatorSet3 = this.LJIIIIZZ;
        if (animatorSet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shrinkAnimatorSet");
        } else {
            animatorSet2 = animatorSet3;
        }
        animatorSet2.play(valueAnimatorOfFloat).with(valueAnimatorOfInt);
    }

    public final void LIZLLL() {
        if (!this.LJIIL && this.LJIIJJI && !this.LIZ.isDetached()) {
            AnimatorSet animatorSet = this.LJIIIZ;
            AnimatorSet animatorSet2 = null;
            if (animatorSet == null) {
                Intrinsics.throwUninitializedPropertyAccessException("restoreAnimatorSet");
                animatorSet = null;
            }
            if (!animatorSet.isRunning()) {
                AnimatorSet animatorSet3 = this.LJIIIZ;
                if (animatorSet3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("restoreAnimatorSet");
                    animatorSet3 = null;
                }
                if (!animatorSet3.isStarted()) {
                    AnimatorSet animatorSet4 = this.LJIIIIZZ;
                    if (animatorSet4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shrinkAnimatorSet");
                        animatorSet4 = null;
                    }
                    if (!animatorSet4.isRunning()) {
                        AnimatorSet animatorSet5 = this.LJIIIIZZ;
                        if (animatorSet5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("shrinkAnimatorSet");
                            animatorSet5 = null;
                        }
                        if (!animatorSet5.isStarted()) {
                            AnimatorSet animatorSet6 = this.LJIIIZ;
                            if (animatorSet6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("restoreAnimatorSet");
                            } else {
                                animatorSet2 = animatorSet6;
                            }
                            animatorSet2.start();
                            return;
                        }
                    }
                    this.LJIIJ = true;
                }
            }
        }
    }

    public final void LJ() {
        if (!this.LJIIJJI && this.LJIIL && !this.LIZ.isDetached()) {
            AnimatorSet animatorSet = this.LJIIIIZZ;
            AnimatorSet animatorSet2 = null;
            if (animatorSet == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shrinkAnimatorSet");
                animatorSet = null;
            }
            if (!animatorSet.isRunning()) {
                AnimatorSet animatorSet3 = this.LJIIIIZZ;
                if (animatorSet3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shrinkAnimatorSet");
                    animatorSet3 = null;
                }
                if (!animatorSet3.isStarted()) {
                    AnimatorSet animatorSet4 = this.LJIIIZ;
                    if (animatorSet4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("restoreAnimatorSet");
                        animatorSet4 = null;
                    }
                    if (!animatorSet4.isRunning()) {
                        AnimatorSet animatorSet5 = this.LJIIIZ;
                        if (animatorSet5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("restoreAnimatorSet");
                            animatorSet5 = null;
                        }
                        if (!animatorSet5.isStarted()) {
                            AnimatorSet animatorSet6 = this.LJIIIIZZ;
                            if (animatorSet6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("shrinkAnimatorSet");
                            } else {
                                animatorSet2 = animatorSet6;
                            }
                            animatorSet2.start();
                            return;
                        }
                    }
                    this.LJIIJ = true;
                }
            }
        }
    }

    public final void LJFF() {
        FragmentActivity activity;
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        if (baseAccountFlowFragment != null && (activity = baseAccountFlowFragment.getActivity()) != null && !activity.isFinishing()) {
            if (this.LIZ.TV()) {
                SmartImageView smartImageView = this.LIZIZ;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                    smartImageView.setAlpha(1.0f);
                }
                try {
                    BackButton backButton = this.LJI;
                    if (backButton != null) {
                        backButton.setLineColor(this.LIZLLL);
                        backButton.invalidate();
                    }
                    CloseButton closeButton = this.LJFF;
                    if (closeButton != null) {
                        closeButton.setButtonColor(this.LIZLLL);
                    }
                    DuxTextView duxTextView = this.LJII;
                    if (duxTextView != null) {
                        duxTextView.setTextColor(this.LJ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.ui.the3", "uheaimgandcol", "java/lang/Throwable", ProfileManager.VERSION);
                    th.getMessage();
                }
                if (!this.LJIJ) {
                    ImmersionBar immersionBarWith = ImmersionBar.with(this.LIZ);
                    immersionBarWith.statusBarDarkFont(this.LJIJ);
                    immersionBarWith.init();
                    return;
                }
                return;
            }
            SmartImageView smartImageView2 = this.LIZIZ;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(8);
                smartImageView2.setAlpha(0.0f);
            }
            try {
                BackButton backButton2 = this.LJI;
                if (backButton2 != null) {
                    backButton2.setLineColor(this.LJIILIIL);
                    backButton2.invalidate();
                }
                CloseButton closeButton2 = this.LJFF;
                if (closeButton2 != null) {
                    closeButton2.setButtonColor(this.LJIILIIL);
                }
                DuxTextView duxTextView2 = this.LJII;
                if (duxTextView2 != null) {
                    duxTextView2.setTextColor(this.LJIILJJIL);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.ui.the3", "uheaimgandcol", "java/lang/Throwable", ProfileManager.VERSION);
                th2.getMessage();
            }
            if (!this.LJIJ) {
                ImmersionBar immersionBarWith2 = ImmersionBar.with(this.LIZ);
                immersionBarWith2.statusBarDarkFont(true);
                immersionBarWith2.init();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.Integer r4, java.lang.Integer r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L72
            int r0 = r4.intValue()
        L6:
            r3.LJIILL = r0
            if (r5 == 0) goto L6f
            int r0 = r5.intValue()
        Le:
            r3.LJIILLIIL = r0
            if (r4 != 0) goto L14
            if (r5 == 0) goto L6c
        L14:
            android.animation.AnimatorSet r0 = r3.LJIIIIZZ
            java.lang.String r1 = "shrinkAnimatorSet"
            r2 = 0
            if (r0 != 0) goto L1f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L1f:
            boolean r0 = r0.isRunning()
            if (r0 != 0) goto L33
            android.animation.AnimatorSet r0 = r3.LJIIIIZZ
            if (r0 != 0) goto L2d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L2d:
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto L3e
        L33:
            android.animation.AnimatorSet r0 = r3.LJIIIIZZ
            if (r0 != 0) goto L3b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L3b:
            r0.end()
        L3e:
            android.animation.AnimatorSet r0 = r3.LJIIIZ
            java.lang.String r1 = "restoreAnimatorSet"
            if (r0 != 0) goto L48
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L48:
            boolean r0 = r0.isRunning()
            if (r0 != 0) goto L5c
            android.animation.AnimatorSet r0 = r3.LJIIIZ
            if (r0 != 0) goto L56
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L56:
            boolean r0 = r0.isStarted()
            if (r0 == 0) goto L66
        L5c:
            android.animation.AnimatorSet r0 = r3.LJIIIZ
            if (r0 != 0) goto L6d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L63:
            r2.end()
        L66:
            r3.LIZIZ()
            r3.LIZ()
        L6c:
            return
        L6d:
            r2 = r0
            goto L63
        L6f:
            int r0 = r3.LJIILLIIL
            goto Le
        L72:
            int r0 = r3.LJIILL
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VLE.LIZJ(java.lang.Integer, java.lang.Integer):void");
    }

    public C0VLE(BaseAccountFlowFragment fragment, SmartImageView smartImageView, View contentAnchor, AccountHeaderView accountHeaderView, int i, int i2) {
        CloseButton closeView;
        BackButton backView;
        C0VJ3 c0vj3LIZJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(contentAnchor, "contentAnchor");
        this.LIZ = fragment;
        this.LIZIZ = smartImageView;
        this.LIZJ = contentAnchor;
        this.LIZLLL = i;
        this.LJ = i2;
        if (accountHeaderView != null) {
            closeView = accountHeaderView.getCloseView();
        } else {
            closeView = null;
        }
        this.LJFF = closeView;
        if (accountHeaderView != null) {
            backView = accountHeaderView.getBackView();
        } else {
            backView = null;
        }
        this.LJI = backView;
        this.LJII = accountHeaderView != null ? accountHeaderView.getHelpButton() : null;
        this.LJIIL = true;
        Context context = fragment.getContext();
        Intrinsics.checkNotNull(context);
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
        Context context2 = fragment.getContext();
        Intrinsics.checkNotNull(context2);
        this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextReverse);
        ViewGroup.LayoutParams layoutParams = contentAnchor.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        this.LJIIZILJ = layoutParams2;
        String themeId = fragment.FV();
        Intrinsics.checkNotNullParameter(themeId, "themeId");
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        this.LJIJ = (c0vj5 == null || (c0vj3LIZJ = c0vj5.LIZJ()) == null || c0vj3LIZJ.LJII() != 0) ? false : true;
        this.LJIILL = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        this.LJIILLIIL = UnitUtils.dp2px(104.0d);
        LIZIZ();
        LIZ();
    }
}
