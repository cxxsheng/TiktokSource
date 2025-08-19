package com.bytedance.android.live.liveinteract.view;

import X.AnonymousClass0868;
import X.C0Q7B;
import X.C309360Bxj;
import X.C667850Q1k;
import X.RunnableC309630ByA;
import X.RunnableC666710Pyk;
import X.RunnableC666740Pyn;
import X.RunnableC666750Pyo;
import android.animation.ObjectAnimator;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.view.PositionNameCountDownController;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PositionNameCountDownController {
    public final PositionNameTv LIZ;
    public final PaidLinkCountDownView LIZIZ;
    public final SeatPosTagLabelTextView LIZJ;
    public final Context LIZLLL;
    public final TransmitHandler LJ;
    public boolean LJFF;
    public ILinkPlayerInfoBridge LJI;
    public final AnonymousClass0868 LJII;
    public final RunnableC666750Pyo LJIIIIZZ;
    public final RunnableC666710Pyk LJIIIZ;
    public final RunnableC666740Pyn LJIIJ;

    public final int LIZIZ() {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.LJI;
        long j = 0;
        if (iLinkPlayerInfoBridge != null) {
            long expectLeaveTime = iLinkPlayerInfoBridge.getExpectLeaveTime() - (C667850Q1k.LIZ() / 1000);
            if (expectLeaveTime > 0) {
                j = expectLeaveTime;
            }
        }
        return (int) j;
    }

    public final boolean LIZJ() {
        IMicPosTagInfo micPosTagInfo;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = this.LJI;
        if (iLinkPlayerInfoBridge != null && (micPosTagInfo = iLinkPlayerInfoBridge.getMicPosTagInfo()) != null && micPosTagInfo.getTagType() > 0 && this.LIZJ != null) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        boolean zBooleanValue;
        C0Q7B themeManager;
        if (this.LIZLLL instanceof AppCompatActivity) {
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (themeManager = iInteractService.getThemeManager(zBooleanValue)) != null) {
                Context context = this.LIZLLL;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                themeManager.LJIILIIL(2, (ComponentActivity) context, this.LJII);
            }
        }
        this.LJFF = false;
    }

    public final void LIZLLL() {
        if (this.LIZJ != null) {
            this.LJFF = true;
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.LIZIZ, "translationY", r2.getMeasuredHeight(), 0.0f).setDuration(300L);
            AnimatorUtilsKt.doOnEnd(duration, new ALambdaS899S0100000_15(this, 292));
            Intrinsics.checkNotNullExpressionValue(duration, "doOnEnd(...)");
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.LIZJ, "translationY", 0.0f, 0.0f - r10.getMeasuredHeight()).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
            AnimatorUtilsKt.doOnStart(duration2, new ALambdaS488S0200000_15(this, duration, 45));
            AnimatorUtilsKt.doOnEnd(duration2, new ALambdaS899S0100000_15(this, 291));
            duration2.start();
        }
    }

    public final void LJ() {
        this.LJFF = true;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.LIZIZ, "translationY", r2.getMeasuredHeight(), 0.0f).setDuration(300L);
        AnimatorUtilsKt.doOnEnd(duration, new ALambdaS899S0100000_15(this, 294));
        Intrinsics.checkNotNullExpressionValue(duration, "doOnEnd(...)");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.LIZ, "translationY", 0.0f, 0.0f - r4.getMeasuredHeight()).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        AnimatorUtilsKt.doOnStart(duration2, new ALambdaS488S0200000_15(this, duration, 46));
        AnimatorUtilsKt.doOnEnd(duration2, new ALambdaS899S0100000_15(this, 293));
        duration2.start();
    }

    public final void LJI() {
        if (!this.LJFF) {
            if (LIZJ()) {
                SeatPosTagLabelTextView seatPosTagLabelTextView = this.LIZJ;
                if (seatPosTagLabelTextView != null && seatPosTagLabelTextView.getVisibility() == 0) {
                    LIZLLL();
                } else {
                    this.LIZIZ.setVisibility(0);
                    PaidLinkCountDownView paidLinkCountDownView = this.LIZIZ;
                    paidLinkCountDownView.c = LIZIZ();
                    RunnableC309630ByA.a.LIZ(paidLinkCountDownView);
                }
            } else if (this.LIZ.getVisibility() == 0) {
                LJ();
            } else {
                this.LIZIZ.setVisibility(0);
                PaidLinkCountDownView paidLinkCountDownView2 = this.LIZIZ;
                paidLinkCountDownView2.c = LIZIZ();
                RunnableC309630ByA.a.LIZ(paidLinkCountDownView2);
            }
        }
        QmiHandler.removeCallbacks2(this.LJ, this.LJIIIIZZ);
        QmiHandler.removeCallbacks2(this.LJ, this.LJIIIZ);
        QmiHandler.removeCallbacks2(this.LJ, this.LJIIJ);
        long jLIZIZ = LIZIZ();
        if (jLIZIZ >= 360) {
            this.LJ.postDelayed(this.LJIIIZ, 5000L);
            this.LJ.postDelayed(this.LJIIIIZZ, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        } else {
            if (jLIZIZ <= 60) {
                return;
            }
            long j = jLIZIZ - 60;
            this.LJ.postDelayed(this.LJIIIIZZ, 1000 * j);
            if (j <= 5) {
                return;
            }
            this.LJ.postDelayed(this.LJIIIZ, 5000L);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Pyo] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Pyk] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Pyn] */
    public PositionNameCountDownController(PositionNameTv positionNameTv, PaidLinkCountDownView paidLinkCountDownView, SeatPosTagLabelTextView seatPosTagLabelTextView, Context context) {
        Intrinsics.checkNotNullParameter(positionNameTv, "positionNameTv");
        Intrinsics.checkNotNullParameter(paidLinkCountDownView, "paidLinkCountDownView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = positionNameTv;
        this.LIZIZ = paidLinkCountDownView;
        this.LIZJ = seatPosTagLabelTextView;
        this.LIZLLL = context;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PositionNameCountDownController_<init>_timeControlHandler");
        this.LJ = transmitHandler;
        this.LJII = AnonymousClass0868.a;
        this.LJIIIIZZ = new Runnable() { // from class: X.0Pyo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
            }
        };
        this.LJIIIZ = new Runnable() { // from class: X.0Pyk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZJ()) {
                    PositionNameCountDownController positionNameCountDownController = this.a;
                    SeatPosTagLabelTextView seatPosTagLabelTextView2 = positionNameCountDownController.LIZJ;
                    if (seatPosTagLabelTextView2 != null) {
                        positionNameCountDownController.LJFF = false;
                        ObjectAnimator duration = ObjectAnimator.ofFloat(seatPosTagLabelTextView2, "translationY", seatPosTagLabelTextView2.getMeasuredHeight(), 0.0f).setDuration(300L);
                        AnimatorUtilsKt.doOnStart(duration, new ALambdaS899S0100000_15(positionNameCountDownController, 288));
                        Intrinsics.checkNotNullExpressionValue(duration, "doOnStart(...)");
                        ObjectAnimator duration2 = ObjectAnimator.ofFloat(positionNameCountDownController.LIZIZ, "translationY", 0.0f, 0.0f - r6.getMeasuredHeight()).setDuration(300L);
                        AnimatorUtilsKt.doOnEnd(duration2, new ALambdaS899S0100000_15(positionNameCountDownController, 287));
                        Intrinsics.checkNotNullExpressionValue(duration2, "doOnEnd(...)");
                        ObjectAnimator objectAnimator = duration2;
                        AnimatorUtilsKt.doOnStart(objectAnimator, new ALambdaS488S0200000_15(positionNameCountDownController, duration, 43));
                        objectAnimator.start();
                        return;
                    }
                    return;
                }
                PositionNameCountDownController positionNameCountDownController2 = this.a;
                positionNameCountDownController2.LJFF = false;
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(positionNameCountDownController2.LIZ, "translationY", r5.getMeasuredHeight(), 0.0f).setDuration(300L);
                AnimatorUtilsKt.doOnStart(duration3, new ALambdaS899S0100000_15(positionNameCountDownController2, 290));
                Intrinsics.checkNotNullExpressionValue(duration3, "doOnStart(...)");
                ObjectAnimator duration4 = ObjectAnimator.ofFloat(positionNameCountDownController2.LIZIZ, "translationY", 0.0f, 0.0f - r4.getMeasuredHeight()).setDuration(300L);
                AnimatorUtilsKt.doOnEnd(duration4, new ALambdaS899S0100000_15(positionNameCountDownController2, 289));
                Intrinsics.checkNotNullExpressionValue(duration4, "doOnEnd(...)");
                ObjectAnimator objectAnimator2 = duration4;
                AnimatorUtilsKt.doOnStart(objectAnimator2, new ALambdaS488S0200000_15(positionNameCountDownController2, duration3, 44));
                objectAnimator2.start();
            }
        };
        this.LJIIJ = new Runnable() { // from class: X.0Pyn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZJ()) {
                    this.a.LIZLLL();
                } else {
                    this.a.LJ();
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r22, boolean r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.view.PositionNameCountDownController.LIZ(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge, boolean, int, int):void");
    }
}
