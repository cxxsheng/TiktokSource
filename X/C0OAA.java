package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0OAA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OAA extends PopupWindow {
    public static final /* synthetic */ int LJIIJ = 0;
    public boolean LIZ;
    public AnimatorSet LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public float LJFF;
    public final long LJI;
    public Activity LJII;
    public final boolean LJIIIIZZ;
    public final C0OAC LJIIIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0OAC] */
    public C0OAA() {
        setOutsideTouchable(true);
        setWidth(-2);
        setHeight(-2);
        this.LJI = 5000L;
        this.LJIIIIZZ = true;
        this.LJIIIZ = new Runnable() { // from class: X.0OAC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0OAA c0oaa = this.a;
                if (c0oaa.LJIIIIZZ) {
                    c0oaa.LIZJ(false);
                }
            }
        };
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!this.LJIIIIZZ) {
            LIZIZ(this);
            return;
        }
        try {
            if (!this.LIZ) {
                LIZJ(false);
                TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIIIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.dyl1.rec.sti11.eff10", "dis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZIZ(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        super.dismiss();
    }

    public final void LIZJ(final boolean z) {
        if (!this.LJIIIIZZ) {
            return;
        }
        final View contentView = getContentView();
        if (!z) {
            this.LIZ = true;
        }
        this.LIZIZ = new AnimatorSet();
        if (contentView != null) {
            TimonTransmit.android_view_View_post(contentView, new Runnable() { // from class: X.0BhK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float f;
                    int y;
                    float f2;
                    float f3;
                    float f4;
                    long j;
                    AnimatorSet.Builder builderPlay;
                    AnimatorSet.Builder builderWith;
                    AnimatorSet.Builder builderWith2;
                    AnimatorSet.Builder builderPlay2;
                    AnimatorSet.Builder builderWith3;
                    AnimatorSet.Builder builderWith4;
                    contentView.setVisibility(0);
                    C0OAA c0oaa = this;
                    if (c0oaa.LIZIZ == null) {
                        return;
                    }
                    int i = c0oaa.LIZJ;
                    if (i != 48) {
                        if (i != 80) {
                            y = 0;
                            f = 0.0f;
                        } else {
                            f = c0oaa.LJFF;
                            y = (int) contentView.getY();
                        }
                    } else {
                        f = c0oaa.LJFF;
                        y = (int) (contentView.getY() + contentView.getMeasuredHeight());
                        Integer numValueOf = Integer.valueOf(y);
                        if (numValueOf.intValue() == 0) {
                            numValueOf.intValue();
                            y = 300;
                        }
                    }
                    contentView.setPivotY(y);
                    contentView.setPivotX(f);
                    View view = contentView;
                    float[] fArr = new float[2];
                    boolean z2 = z;
                    float f5 = 1.0f;
                    if (z2) {
                        f2 = 0.0f;
                    } else {
                        f2 = 1.0f;
                    }
                    fArr[0] = f2;
                    if (z2) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    fArr[1] = f3;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", fArr);
                    long j2 = 200;
                    objectAnimatorOfFloat.setDuration(200L);
                    View view2 = contentView;
                    float[] fArr2 = new float[2];
                    boolean z3 = z;
                    if (z3) {
                        f4 = 0.0f;
                    } else {
                        f4 = 1.0f;
                    }
                    fArr2[0] = f4;
                    if (!z3) {
                        f5 = 0.0f;
                    }
                    fArr2[1] = f5;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "scaleY", fArr2);
                    objectAnimatorOfFloat2.setDuration(200L);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(contentView, "translationY", 0.0f);
                    if (z) {
                        j = 500;
                    } else {
                        j = 200;
                    }
                    objectAnimatorOfFloat3.setDuration(j);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(contentView, "translationY", 0.0f, -10.0f);
                    if (!z) {
                        j2 = 150;
                    }
                    objectAnimatorOfFloat4.setDuration(j2);
                    if (z) {
                        if (this.LIZJ == 48) {
                            objectAnimatorOfFloat4.setInterpolator(new C1774020w9l());
                            objectAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
                            AnimatorSet animatorSet = this.LIZIZ;
                            if (animatorSet != null && (builderPlay2 = animatorSet.play(objectAnimatorOfFloat)) != null && (builderWith3 = builderPlay2.with(objectAnimatorOfFloat2)) != null && (builderWith4 = builderWith3.with(objectAnimatorOfFloat4)) != null) {
                                builderWith4.before(objectAnimatorOfFloat3);
                            }
                        }
                    } else if (this.LIZJ == 48) {
                        objectAnimatorOfFloat3.setInterpolator(new C1774010w9k());
                        objectAnimatorOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
                        AnimatorSet animatorSet2 = this.LIZIZ;
                        if (animatorSet2 != null && (builderPlay = animatorSet2.play(objectAnimatorOfFloat)) != null && (builderWith = builderPlay.with(objectAnimatorOfFloat2)) != null && (builderWith2 = builderWith.with(objectAnimatorOfFloat3)) != null) {
                            builderWith2.after(objectAnimatorOfFloat4);
                        }
                    }
                    AnimatorSet animatorSet3 = this.LIZIZ;
                    if (animatorSet3 != null) {
                        final boolean z4 = z;
                        final View view3 = contentView;
                        final C0OAA c0oaa2 = this;
                        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0BhL
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationStart(animation);
                                if (z4) {
                                    c0oaa2.getClass();
                                    view3.setVisibility(0);
                                }
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                if (!z4) {
                                    view3.setVisibility(8);
                                    c0oaa2.getClass();
                                    C0OAA c0oaa3 = c0oaa2;
                                    AnimatorSet animatorSet4 = c0oaa3.LIZIZ;
                                    if (animatorSet4 != null) {
                                        animatorSet4.removeAllListeners();
                                    }
                                    AnimatorSet animatorSet5 = c0oaa3.LIZIZ;
                                    if (animatorSet5 != null) {
                                        animatorSet5.cancel();
                                    }
                                    c0oaa3.LIZIZ = null;
                                    Activity activity = c0oaa3.LJII;
                                    if ((activity != null && activity.isFinishing()) || !c0oaa3.isShowing()) {
                                        return;
                                    }
                                    C0OAA.LIZIZ(c0oaa3);
                                }
                            }
                        });
                    }
                    AnimatorSet animatorSet4 = this.LIZIZ;
                    if (animatorSet4 != null) {
                        animatorSet4.start();
                    }
                }
            });
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View parent, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, parent, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, C0OAA.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, parent);
            }
            LIZ(this, parent, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        LIZJ(true);
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
