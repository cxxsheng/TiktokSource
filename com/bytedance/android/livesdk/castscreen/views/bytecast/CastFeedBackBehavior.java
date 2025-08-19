package com.bytedance.android.livesdk.castscreen.views.bytecast;

import X.AbstractC1128204Mr;
import X.C06HH;
import X.C078W;
import X.C0XNL;
import X.C1139804Rd;
import X.C1641006Nx;
import X.C1673506aA;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CastFeedBackBehavior implements C078W {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(80));
    public CompositeDisposable b = new CompositeDisposable();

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
            OperateMonitor.onClick(view, CastFeedBackBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZ(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        ILiveCastSourceUIManager iLiveCastSourceUIManager;
        if (z && LiveByteCastUIManager.LJIILJJIL()) {
            C1641006Nx.h.getClass();
            C1641006Nx c1641006NxLIZ = C06HH.LIZ();
            if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue() && (iLiveCastSourceUIManager = (ILiveCastSourceUIManager) this.a.getValue()) != null && iLiveCastSourceUIManager.getShowControlFeedback(LiveByteCastUIManager.LIZLLL)) {
                C1673506aA.LIZLLL().LIZ(ToolbarButton.CAST_FEED_BACK.extended());
                return;
            }
        }
        C1673506aA.LIZLLL().LJ(ToolbarButton.CAST_FEED_BACK.extended());
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.b.dispose();
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk12;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = new CompositeDisposable();
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null && (interfaceC1162204ZtZk12 = c1641006NxLIZIZ.Zk1()) != null) {
            zBooleanValue = interfaceC1162204ZtZk12.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        LIZ(zBooleanValue);
        C1641006Nx c1641006NxLIZIZ2 = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ2 != null && (interfaceC1162204ZtZk1 = c1641006NxLIZIZ2.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, dataCenter, 25), 85))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
    }

    public static void LIZIZ(CastFeedBackBehavior castFeedBackBehavior, View v) {
        String feedBackSchema;
        IBaseLiveActionHandler iBaseLiveActionHandler;
        castFeedBackBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        C1139804Rd c1139804Rd = new C1139804Rd(1);
        c1139804Rd.LJ = 1;
        RxBus.LIZJ().LIZ(new C1139804Rd(1, 1));
        RxBus.LIZJ().LIZ(c1139804Rd);
        IHostLiveByteCast iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ();
        if (iHostLiveByteCastLJIIIIZZ != null && (feedBackSchema = iHostLiveByteCastLJIIIIZZ.getFeedBackSchema(LiveByteCastUIManager.LIZLLL)) != null && (iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)) != null) {
            iBaseLiveActionHandler.handle(v.getContext(), feedBackSchema);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + castFeedBackBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.cas1.vie3.byt1.CastFeedBackBehavior", "com_bytedance_android_livesdk_castscreen_views_bytecast_CastFeedBackBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
