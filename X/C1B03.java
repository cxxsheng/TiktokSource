package X;

import android.animation.Animator;
import android.animation.LayoutTransition;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.miniluna.vip.view.Popup;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS621S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.1B03, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1B03<T extends Popup> {
    public final C21712719rW LIZ = new C21712719rW("ShowLatestPopupManager");
    public T LIZIZ;
    public C1B0B LIZJ;
    public final TransmitHandler LIZLLL;

    public C1B03() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ShowLatestPopupManager_<init>_mHandler");
        this.LIZLLL = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.1B0B, java.lang.Runnable] */
    public final void LJ(final T t2) {
        if (t2.LIZ() != -1) {
            if (t2.LIZ() > 0) {
                ?? r3 = new Runnable(this) { // from class: X.1B0B
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C1B03<Popup> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1B03<Popup> c1b03 = this.a;
                        Popup popup = t2;
                        C1B01 c1b01 = C1B01.LIZIZ;
                        c1b03.LIZJ(popup, false, C1B01.LIZIZ);
                    }
                };
                this.LIZJ = r3;
                this.LIZLLL.postDelayed(r3, t2.LIZ());
                return;
            }
            EnsureManager.ensureNotReachHere("duration of Popup must be >0 or DURATION_INFINITE(-1)");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(final T popup) {
        final ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(popup, "popup");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.LIZLLL.post(new Runnable() { // from class: X.1Azw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF(popup);
                }
            });
            return;
        }
        C21712719rW c21712719rW = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show  ");
        sb.append(popup);
        c21712719rW.d(StringBuilderCache.release(sb), null);
        C1B04 c1b04 = C1B04.LIZ;
        final ALambdaS621S0200000_46 aLambdaS621S0200000_46 = new ALambdaS621S0200000_46((C1B03) this, (C1B03<Popup>) popup, (Popup) 3);
        final C1B0D popup2 = (C1B0D) popup;
        Intrinsics.checkNotNullParameter(popup2, "popup");
        EnsureManager.ensureNotNull(popup2.LJII);
        if (!popup2.LJIIIIZZ) {
            popup2.LJI().setPadding(popup2.LJI().getPaddingLeft(), popup2.LJI().getPaddingTop(), popup2.LJI().getPaddingRight(), popup2.LJI().getPaddingBottom() + popup2.LJFF());
        }
        C21712719rW c21712719rW2 = C1B04.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("realShow ");
        sb2.append(popup2);
        c21712719rW2.d(StringBuilderCache.release(sb2), null);
        ViewGroup viewGroup = popup2.LJII;
        if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(popup2.LJII(), popup2.LIZLLL());
            layoutParams2.gravity = popup2.LIZJ();
            C1B04.LIZIZ(popup2, layoutParams2);
            layoutParams = layoutParams2;
        } else if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(popup2.LJII(), popup2.LIZLLL());
            if ((popup2.LIZJ() & 48) == 48) {
                layoutParams3.addRule(10);
            } else if ((popup2.LIZJ() & 80) == 80) {
                layoutParams3.addRule(12);
            } else {
                layoutParams3.addRule(15);
            }
            if ((popup2.LIZJ() & 8388611) == 8388611) {
                layoutParams3.addRule(9);
            } else if ((popup2.LIZJ() & 8388613) == 8388613) {
                layoutParams3.addRule(11);
            } else {
                layoutParams3.addRule(14);
            }
            C1B04.LIZIZ(popup2, layoutParams3);
            layoutParams = layoutParams3;
        } else if (viewGroup instanceof ConstraintLayout) {
            ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(popup2.LJII(), popup2.LIZLLL());
            if ((popup2.LIZJ() & 48) == 48) {
                layoutParams4.topToTop = 0;
            } else if ((popup2.LIZJ() & 80) == 80) {
                layoutParams4.bottomToBottom = 0;
            } else {
                layoutParams4.topToTop = 0;
                layoutParams4.bottomToBottom = 0;
            }
            if ((popup2.LIZJ() & 8388611) == 8388611) {
                layoutParams4.leftToLeft = 0;
            } else if ((popup2.LIZJ() & 8388613) == 8388613) {
                layoutParams4.rightToRight = 0;
            } else {
                layoutParams4.leftToLeft = 0;
                layoutParams4.rightToRight = 0;
            }
            C1B04.LIZIZ(popup2, layoutParams4);
            layoutParams = layoutParams4;
        } else {
            EnsureManager.ensureNotReachHere("The parentViewGroup of popup must be one of FrameLayout/RelativeLayout/ConstraintLayout");
            aLambdaS621S0200000_46.invoke(popup2, C19910712oY.LJFF);
            return;
        }
        View viewLJI = popup2.LJI();
        ViewGroup viewGroup2 = popup2.LJII;
        ViewParent parent = viewLJI.getParent();
        if (viewGroup2 == null) {
            aLambdaS621S0200000_46.invoke(popup2, C19910712oY.LJI);
            return;
        }
        if (parent == null) {
            viewGroup2.addView(viewLJI, layoutParams);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("addPopupToViewGroup  ");
            sb3.append(viewLJI);
            sb3.append(" is added To ");
            sb3.append(c1b04);
            c21712719rW2.d(StringBuilderCache.release(sb3), null);
            aLambdaS621S0200000_46.invoke(popup2, C19910712oY.LIZJ);
            return;
        }
        if (parent == viewGroup2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("addPopupToViewGroup  ");
            sb4.append(viewLJI);
            sb4.append(" has been added To ");
            sb4.append(c1b04);
            sb4.append(" already");
            c21712719rW2.d(StringBuilderCache.release(sb4), null);
            aLambdaS621S0200000_46.invoke(popup2, C19910712oY.LIZLLL);
            return;
        }
        if (!(parent instanceof ViewGroup)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("addPopupToViewGroup  ");
            sb5.append(viewLJI);
            sb5.append(" has a parent, but its parent is not a ViewGroup");
            c21712719rW2.d(StringBuilderCache.release(sb5), null);
            aLambdaS621S0200000_46.invoke(popup2, C19910712oY.LJII);
            return;
        }
        ViewGroup viewGroup3 = (ViewGroup) parent;
        if (viewGroup3.getLayoutTransition() != null) {
            final View viewLJI2 = popup2.LJI();
            LayoutTransition layoutTransition = viewGroup3.getLayoutTransition();
            if (layoutTransition == null) {
                return;
            }
            layoutTransition.addTransitionListener(new LayoutTransition.TransitionListener() { // from class: X.1B07
                @Override // android.animation.LayoutTransition.TransitionListener
                public final void startTransition(LayoutTransition layoutTransition2, ViewGroup viewGroup4, View view, int i) {
                }

                @Override // android.animation.LayoutTransition.TransitionListener
                public final void endTransition(LayoutTransition layoutTransition2, ViewGroup viewGroup4, View view, int i) throws JSONException {
                    if (viewLJI2 == view) {
                        if (layoutTransition2 != null) {
                            layoutTransition2.removeTransitionListener(this);
                        }
                        C1B04.LIZ.LIZ(popup2, layoutParams, aLambdaS621S0200000_46);
                    }
                }
            });
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, viewLJI2);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.vip.v.vie7", "remvfvgrwtra6andatne", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                C21712719rW c21712719rW3 = C1B04.LIZIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("addPopupToViewGroup  ");
                sb6.append(viewLJI2);
                sb6.append(" has a parent, but its parent is not a ViewGroup");
                c21712719rW3.LIZIZ(StringBuilderCache.release(sb6), null, null);
                aLambdaS621S0200000_46.invoke(popup2, new C19910712oY("view_in_another_viewgroup", false, e));
                return;
            }
        }
        View viewLJI3 = popup2.LJI();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, viewLJI3);
            c1b04.LIZ(popup2, layoutParams, aLambdaS621S0200000_46);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min4.vip.v.vie7", "remvfvgrandatne", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2);
            C21712719rW c21712719rW4 = C1B04.LIZIZ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("addPopupToViewGroup  ");
            sb7.append(viewLJI3);
            sb7.append(" has a parent, but its parent is not a ViewGroup");
            c21712719rW4.LIZIZ(StringBuilderCache.release(sb7), null, null);
            aLambdaS621S0200000_46.invoke(popup2, new C19910712oY("view_in_another_viewgroup", false, e2));
        }
    }

    public static void LIZIZ(Popup popup, C1B01 c1b01) throws JSONException {
        C1B04 c1b04 = C1B04.LIZ;
        C1B0D popup2 = (C1B0D) popup;
        Intrinsics.checkNotNullParameter(popup2, "popup");
        C21712719rW c21712719rW = C1B04.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realDismiss ");
        sb.append(popup2);
        c21712719rW.d(StringBuilderCache.release(sb), null);
        try {
            ViewGroup viewGroup = popup2.LJII;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, popup2.LJI());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.vip.v.vie7", "rea1dis", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            C21712719rW c21712719rW2 = C1B04.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("realDismiss ");
            sb2.append(popup2);
            sb2.append(" failed");
            c21712719rW2.d(StringBuilderCache.release(sb2), null);
        }
        popup.LJI.LIZ(popup, c1b01);
    }

    public final void LIZ(final T popup, final C1B01 dismissReason) throws JSONException {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.LIZLLL.post(new Runnable() { // from class: X.1AuH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.LIZ(popup, dismissReason);
                }
            });
            return;
        }
        if (this.LIZIZ == popup) {
            C21712719rW c21712719rW = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dismiss  ");
            sb.append(dismissReason);
            sb.append(' ');
            sb.append(popup);
            c21712719rW.d(StringBuilderCache.release(sb), null);
            if (!Intrinsics.areEqual(dismissReason, C1B01.LIZIZ) && !Intrinsics.areEqual(dismissReason, C1B01.LIZLLL)) {
                if (!Intrinsics.areEqual(dismissReason, C1B01.LIZJ) && !Intrinsics.areEqual(dismissReason, C1B01.LJII)) {
                    LIZJ(popup, true, dismissReason);
                    return;
                } else {
                    LIZLLL(popup, dismissReason);
                    return;
                }
            }
            LIZJ(popup, false, dismissReason);
        }
    }

    public final void LIZLLL(T t2, C1B01 c1b01) {
        Animator animator;
        C21712719rW c21712719rW = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerRemovePopupWithoutAnim reason:");
        sb.append(c1b01);
        sb.append(' ');
        sb.append(t2);
        C1B0B c1b0b = null;
        c21712719rW.d(StringBuilderCache.release(sb), null);
        if (this.LIZIZ == t2) {
            C1B0B c1b0b2 = this.LIZJ;
            this.LIZIZ = null;
            this.LIZJ = null;
            c1b0b = c1b0b2;
        }
        if (!Intrinsics.areEqual(c1b01, C1B01.LJI) && (animator = (Animator) t2.LIZJ.getValue()) != null && animator.isRunning()) {
            animator.cancel();
        }
        if (c1b0b != null) {
            QmiHandler.removeCallbacks2(this.LIZLLL, c1b0b);
        }
        t2.LJI.LJI(t2, c1b01);
        t2.LJI.LJFF(t2, c1b01);
        LIZIZ(t2, c1b01);
    }

    public final void LIZJ(final T t2, boolean z, final C1B01 c1b01) {
        Animator animatorLIZIZ;
        Animator animator;
        C21712719rW c21712719rW = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("innerRemovePopup  useHide: ");
        sb.append(z);
        sb.append(" reason:");
        sb.append(c1b01);
        sb.append(' ');
        sb.append(t2);
        C1B0B c1b0b = null;
        c21712719rW.d(StringBuilderCache.release(sb), null);
        if (this.LIZIZ == t2) {
            C1B0B c1b0b2 = this.LIZJ;
            this.LIZIZ = null;
            this.LIZJ = null;
            c1b0b = c1b0b2;
        }
        if (!Intrinsics.areEqual(c1b01, C1B01.LJI) && (animator = (Animator) t2.LIZJ.getValue()) != null && animator.isRunning()) {
            animator.cancel();
        }
        if (c1b0b != null) {
            QmiHandler.removeCallbacks2(this.LIZLLL, c1b0b);
        }
        Animator animatorLJ = t2.LJ();
        if (animatorLJ != null && animatorLJ.isRunning()) {
            return;
        }
        Animator animatorLIZIZ2 = t2.LIZIZ();
        if (animatorLIZIZ2 != null && animatorLIZIZ2.isRunning()) {
            return;
        }
        if (z) {
            animatorLIZIZ = t2.LJ();
        } else {
            animatorLIZIZ = t2.LIZIZ();
        }
        if (animatorLIZIZ == null) {
            t2.LJI.LJI(t2, c1b01);
            t2.LJI.LJFF(t2, c1b01);
            LIZIZ(t2, c1b01);
        } else {
            TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ, new Animator.AnimatorListener() { // from class: X.1B0C
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                    Popup popup = t2;
                    popup.LJI.LJI(popup, c1b01);
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorLIZIZ, new Animator.AnimatorListener() { // from class: X.1B08
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) throws JSONException {
                    Intrinsics.checkNotNullParameter(animator2, "animator");
                    Popup popup = t2;
                    popup.LJI.LJFF(popup, c1b01);
                    C1B03 c1b03 = this;
                    Popup popup2 = t2;
                    C1B01 c1b012 = c1b01;
                    c1b03.getClass();
                    C1B03.LIZIZ(popup2, c1b012);
                }
            });
            animatorLIZIZ.start();
        }
    }
}
