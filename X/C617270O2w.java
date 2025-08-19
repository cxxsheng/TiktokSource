package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.window.base.common.bubble.ECWindowBubbleStrategy;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0O2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617270O2w extends PopupWindow {
    public final View LIZ;
    public final View LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final List<ECWindowBubbleStrategy> LJFF;
    public final InterfaceC615970Nz6 LJI;
    public final Rect LJII;
    public ECWindowBubbleStrategy LJIIIIZZ;
    public AnimatorSet LJIIIZ;
    public boolean LJIIJ;
    public final RunnableC617260O2v LJIIJJI;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(this);
        }
        super.dismiss();
        if (!this.LJIIJ) {
            LIZIZ(false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIIJJI);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0112 A[PHI: r0
      0x0112: PHI (r0v20 int) = (r0v44 int), (r0v47 int), (r0v49 int), (r0v51 int) binds: [B:23:0x0097, B:52:0x012a, B:50:0x0124, B:44:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C617270O2w.LIZJ():void");
    }

    public final void LIZIZ(final boolean z) {
        final View contentView = getContentView();
        if (!z) {
            this.LJIIJ = true;
        }
        this.LJIIIZ = new AnimatorSet();
        TimonTransmit.android_view_View_post(contentView, new Runnable() { // from class: X.0NzE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float f;
                long j;
                if (this.LJIIIZ == null) {
                    return;
                }
                View view = contentView;
                float[] fArr = new float[2];
                boolean z2 = z;
                float f2 = 0.0f;
                if (z2) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                fArr[0] = f;
                if (z2) {
                    f2 = 1.0f;
                }
                fArr[1] = f2;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
                boolean z3 = z;
                C617270O2w c617270O2w = this;
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                if (z3) {
                    j = c617270O2w.LIZLLL;
                } else {
                    j = c617270O2w.LJ;
                }
                objectAnimatorOfFloat.setDuration(j);
                contentView.setVisibility(0);
                AnimatorSet animatorSet = this.LJIIIZ;
                if (animatorSet != null) {
                    animatorSet.play(objectAnimatorOfFloat);
                }
                AnimatorSet animatorSet2 = this.LJIIIZ;
                if (animatorSet2 != null) {
                    final boolean z4 = z;
                    final View view2 = contentView;
                    final C617270O2w c617270O2w2 = this;
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0Nz7
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            if (z4) {
                                InterfaceC615970Nz6 interfaceC615970Nz6 = c617270O2w2.LJI;
                                if (interfaceC615970Nz6 != null) {
                                    interfaceC615970Nz6.onShow();
                                }
                                view2.setVisibility(0);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            if (!z4) {
                                view2.setVisibility(8);
                                InterfaceC615970Nz6 interfaceC615970Nz6 = c617270O2w2.LJI;
                                if (interfaceC615970Nz6 != null) {
                                    interfaceC615970Nz6.onDismiss();
                                }
                                C617270O2w c617270O2w3 = c617270O2w2;
                                AnimatorSet animatorSet3 = c617270O2w3.LJIIIZ;
                                if (animatorSet3 != null) {
                                    animatorSet3.removeAllListeners();
                                }
                                AnimatorSet animatorSet4 = c617270O2w3.LJIIIZ;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                c617270O2w3.LJIIIZ = null;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c617270O2w3);
                            }
                        }
                    });
                }
                AnimatorSet animatorSet3 = this.LJIIIZ;
                if (animatorSet3 != null) {
                    animatorSet3.start();
                }
            }
        });
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view, i, i2);
        } else {
            ModalEventMonitor.record(2, C617270O2w.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZIZ(this, view);
            }
            LIZ(this, view, i, i2);
        }
        LIZIZ(true);
        TimonTransmit.android_view_View_postDelayed(getContentView(), this.LJIIJJI, this.LIZJ);
        this.LJIIJ = false;
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAsDropDown(view, i, i2);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0O2v] */
    public C617270O2w(View anchorView, String popupText, C471050ISm c471050ISm, List list, InterfaceC615970Nz6 interfaceC615970Nz6, int i) {
        long j;
        long j2;
        C471050ISm bubbleTextConfig = c471050ISm;
        List strategies = list;
        InterfaceC615970Nz6 interfaceC615970Nz62 = interfaceC615970Nz6;
        bubbleTextConfig = (i & 4) != 0 ? new C471050ISm(0) : bubbleTextConfig;
        if ((i & 8) != 0) {
            j = PageSessionHandleDelay.DEFAULT;
        } else {
            j = 0;
        }
        if ((i & 16) != 0) {
            j2 = 300;
        } else {
            j2 = 0;
        }
        long j3 = (i & 32) != 0 ? 300L : 0L;
        strategies = (i & 64) != 0 ? C615990Nz8.LIZ : strategies;
        interfaceC615970Nz62 = (i & 128) != 0 ? null : interfaceC615970Nz62;
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(popupText, "popupText");
        Intrinsics.checkNotNullParameter(bubbleTextConfig, "bubbleTextConfig");
        Intrinsics.checkNotNullParameter(strategies, "strategies");
        TextView textView = new TextView(anchorView.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setText(popupText);
        textView.setTextSize(bubbleTextConfig.LIZ);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        textView.setTextColor((int) bubbleTextConfig.LIZIZ);
        this.LIZ = anchorView;
        this.LIZIZ = textView;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = j3;
        this.LJFF = strategies;
        this.LJI = interfaceC615970Nz62;
        this.LJII = null;
        this.LJIIIIZZ = (ECWindowBubbleStrategy) CollectionsKt___CollectionsKt.getOrNull(strategies, 0);
        this.LJIIJJI = new Runnable() { // from class: X.0O2v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C617270O2w c617270O2w = this.a;
                if (c617270O2w.LIZJ > 0) {
                    c617270O2w.LIZIZ(false);
                }
            }
        };
        setWidth(-2);
        setHeight(-2);
        setOutsideTouchable(true);
        setTouchable(true);
    }
}
