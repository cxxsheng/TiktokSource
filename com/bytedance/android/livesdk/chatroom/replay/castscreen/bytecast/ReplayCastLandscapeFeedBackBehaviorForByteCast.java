package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast;

import X.AbstractC1128204Mr;
import X.AnonymousClass0701;
import X.C078V;
import X.C078W;
import X.C0XNL;
import X.C1704806fD;
import X.C1739306km;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1667106Xy;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayCastLandscapeFeedBackBehaviorForByteCast implements C078W {
    public CompositeDisposable a = new CompositeDisposable();

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ReplayCastLandscapeFeedBackBehaviorForByteCast.class.getName());
            LIZIZ(this, view);
        }
    }

    public static void LIZ(boolean z) {
        C078V c078vLJII;
        InterfaceC1667106Xy interfaceC1667106XyLJI = C1739306km.LJI();
        if (interfaceC1667106XyLJI != null) {
            c078vLJII = interfaceC1667106XyLJI.LJII();
        } else {
            c078vLJII = null;
        }
        if (z) {
            if (c078vLJII != null) {
                c078vLJII.LIZ(ToolbarButton.CAST_FEED_BACK.extended());
            }
        } else {
            if (c078vLJII == null) {
                return;
            }
            c078vLJII.LJ(ToolbarButton.CAST_FEED_BACK.extended());
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.a.clear();
    }

    public static void LIZIZ(ReplayCastLandscapeFeedBackBehaviorForByteCast replayCastLandscapeFeedBackBehaviorForByteCast, View v) {
        replayCastLandscapeFeedBackBehaviorForByteCast.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = ReplayByteCastManager.LIZJ();
        if (iMiddlewareHostLiveByteCastLIZJ != null) {
            iMiddlewareHostLiveByteCastLIZJ.performOpenFeedBack();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + replayCastLandscapeFeedBackBehaviorForByteCast.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.cas1.byt1.ReplayCastLandscapeFeedBackBehaviorForByteCast", "com_bytedance_android_livesdk_chatroom_replay_castscreen_bytecast_ReplayCastLandscapeFeedBackBehaviorForByteCast_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean z;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = new CompositeDisposable();
        if (C1704806fD.LIZ(dataCenter) && ReplayByteCastHelper.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        LIZ(z);
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(dataCenter);
        if (interfaceC1162204ZtCastScreenMode != null && (observableOnValueChanged = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 259), 145))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }
}
