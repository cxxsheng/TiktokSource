package com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast;

import X.AbstractC1128204Mr;
import X.AnonymousClass0701;
import X.C06RT;
import X.C078W;
import X.C1673506aA;
import X.C1704406f9;
import X.C1704806fD;
import X.C1888507Lc;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC1732506jg;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS65S0200000_3;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livehostapi.business.IMiddlewareHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ReplayCastScreenToolbarBehaviorForByteCast implements C078W {
    public final DataCenter a;
    public final boolean b;
    public final boolean c;
    public final CompositeDisposable d = new CompositeDisposable();
    public InterfaceC1732506jg e;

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
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ReplayCastScreenToolbarBehaviorForByteCast.class.getName());
            LIZJ(this, view);
        }
    }

    public final void LIZ(boolean z) {
        if (z) {
            C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
            ToolbarButton toolbarButton = ToolbarButton.VS_CAST_SCREEN;
            c06rtLIZLLL.LIZ(toolbarButton.extended());
            C1673506aA.LJFF().LIZ(toolbarButton.extended());
            return;
        }
        C06RT c06rtLIZLLL2 = C1673506aA.LIZLLL();
        ToolbarButton toolbarButton2 = ToolbarButton.VS_CAST_SCREEN;
        c06rtLIZLLL2.LJ(toolbarButton2.extended());
        C1673506aA.LJFF().LJ(toolbarButton2.extended());
    }

    public final void LIZIZ(View view) {
        Lazy lazy = ReplayByteCastHelper.LIZ;
        if (ReplayByteCastHelper.LIZ(this.a)) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(0.6f);
        }
        LIZ(!C1704806fD.LIZ(this.a));
        if (this.b) {
            if (!ReplayByteCastHelper.LIZLLL(this.a)) {
                LIZ(false);
            }
        } else {
            if (ReplayByteCastHelper.LJI(this.a)) {
                return;
            }
            LIZ(false);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.d.clear();
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1732506jg value;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        IMiddlewareHostLiveByteCast iMiddlewareHostLiveByteCastLIZJ = ReplayByteCastManager.LIZJ();
        if (iMiddlewareHostLiveByteCastLIZJ != null && iMiddlewareHostLiveByteCastLIZJ.castEnabled()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
            if (!this.c) {
                if (this.b) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f086cae);
                    }
                } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0870e4);
                }
            }
            ReplayDataContext.Q.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) != null) {
                value = interfaceC1702406epEl1.getValue();
            } else {
                value = null;
            }
            this.e = value;
            Lazy lazy = ReplayByteCastEventHelper.LIZ;
            DataCenter dataCenter2 = this.a;
            JSONObject jSONObject = new JSONObject();
            ReplayByteCastEventHelper.LIZ(dataCenter2, jSONObject);
            ILiveCastSourceUIManager iLiveCastSourceUIManager = (ILiveCastSourceUIManager) ReplayByteCastEventHelper.LIZ.getValue();
            if (iLiveCastSourceUIManager != null) {
                iLiveCastSourceUIManager.sendCastSDKLog("castsdk_mobile_screen_cast_show", jSONObject);
            }
            LIZIZ(view);
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(dataCenter);
            if (interfaceC1162204ZtCastScreenMode != null && (observableOnValueChanged = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, view, 40), MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.d);
            }
            NextLiveData<Boolean> nextLiveDataLJII = AnonymousClass0701.LIZIZ().LJII(dataCenter);
            if (nextLiveDataLJII != null) {
                nextLiveDataLJII.observe(dataCenter.lifecycleOwner, new AObjectS65S0200000_3(view, this, 2));
                return;
            }
            return;
        }
        LIZ(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenToolbarBehaviorForByteCast r8, android.view.View r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenToolbarBehaviorForByteCast.LIZJ(com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenToolbarBehaviorForByteCast, android.view.View):void");
    }

    public ReplayCastScreenToolbarBehaviorForByteCast(DataCenter dataCenter, boolean z, boolean z2) {
        this.a = dataCenter;
        this.b = z;
        this.c = z2;
    }
}
