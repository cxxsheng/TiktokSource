package com.bytedance.android.live.broadcast.liveexternalcast.ui;

import X.AbstractC1419370mvk;
import X.C0PLG;
import X.C0PLK;
import X.C0PLN;
import X.C0PLR;
import X.C1627510sLS;
import X.C183P;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C647510PLe;
import X.InterfaceC312150C5i;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveExternalCameraPreviewWidget extends AbsPreviewWidget {
    public LiveExternalByteSinkManager q;
    public final String p = "LiveExternalCameraPreviewWidget";
    public C647510PLe r = new AbstractC1419370mvk() { // from class: X.0PLe
        @Override // X.AbstractC1419370mvk
        public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            return MapsKt__MapsKt.mapOf(TuplesKt.to("live.operateExternalCameraApp", new BaseStatefulMethod.Provider() { // from class: X.0PLc
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PLP();
                }
            }), TuplesKt.to("live.getExternalCameraInfo", new BaseStatefulMethod.Provider() { // from class: X.0PLg
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1448160ngB();
                }
            }));
        }
    };

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        ALogger.i(this.p, "onDestroy");
        LiveExternalByteSinkManager liveExternalByteSinkManager = this.q;
        if (liveExternalByteSinkManager != null) {
            liveExternalByteSinkManager.onDestroy();
        }
        this.q = null;
        this.r = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        ALogger.i(this.p, "onPause");
        LiveExternalByteSinkManager liveExternalByteSinkManager = this.q;
        if (liveExternalByteSinkManager != null) {
            liveExternalByteSinkManager.onPause();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        ALogger.i(this.p, "onCreate");
        int i = LiveExternalByteSinkManager.LJIILL;
        if (C0PLN.LIZIZ()) {
            Lazy lazy = NewStartLiveFragmentConfig.LIZ;
            LiveExternalByteSinkManager liveExternalByteSinkManagerLIZJ = null;
            if (NewStartLiveFragmentConfig.LIZ(null)) {
                liveExternalByteSinkManagerLIZJ = C0PLN.LIZJ("take_page");
                liveExternalByteSinkManagerLIZJ.LIZIZ = new C0PLG() { // from class: X.0PD2
                    @Override // X.C0PLG
                    public final DataCenter getDataCenter() {
                        return this.LIZ.getDataCenter();
                    }

                    @Override // X.C0PLG
                    public final Context getSceneContext() {
                        return this.LIZ.context;
                    }

                    @Override // X.C0PLG
                    public final InterfaceC639450Ovs LJIIIZ() {
                        InterfaceC639450Ovs liveStream = null;
                        try {
                            InterfaceC639050OvE interfaceC639050OvELIZIZ = BroadcastLiveStreamPool.LIZIZ();
                            if (interfaceC639050OvELIZIZ == null) {
                                return null;
                            }
                            liveStream = interfaceC639050OvELIZIZ.getLiveStream();
                            return liveStream;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.liveexternalcast.ui.LiveExternalCameraPreviewWidget$initLiveExternalSinkManager$1", "liveStream", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            Result.m1869exceptionOrNullimpl(objCreateFailure);
                            return liveStream;
                        }
                    }
                };
            }
            this.q = liveExternalByteSinkManagerLIZJ;
        }
        LiveExternalByteSinkManager liveExternalByteSinkManager = this.q;
        if (liveExternalByteSinkManager != null) {
            liveExternalByteSinkManager.onCreate();
        }
        C647510PLe c647510PLe = this.r;
        if (c647510PLe != null) {
            Disposable disposableSubscribe = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerExternalMethodFactory(c647510PLe).subscribe();
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        StartLiveViewModel startLiveViewModel;
        PreviewSourceParam value;
        InterfaceC312150C5i interfaceC312150C5i;
        C0PLR c0plrLJJJLIIL;
        String str;
        String str2;
        super.onResume();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(StartLiveViewModel.class);
        String str3 = null;
        if ((c1627510sLSLJFF instanceof StartLiveViewModel) && (startLiveViewModel = (StartLiveViewModel) c1627510sLSLJFF) != null && (value = startLiveViewModel.Vl1().getValue()) != null) {
            String str4 = this.p;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("connectStatus:");
            sb.append(value.getConnectStatus());
            sb.append("cameraModel:");
            sb.append(value.getCameraModel());
            ALogger.i(str4, StringBuilderCache.release(sb));
            C0PLK c0plk = (C0PLK) ServiceManager.getService(C0PLK.class);
            if (c0plk != null) {
                String str5 = null;
                c0plk.LLJ(C0PLR.LIZ(c0plk.LJJJLIIL(), null, null, 0, value.getCameraName(), value.getCameraModel(), null, value.getConnectStatus(), 335));
                Integer connectStatus = value.getConnectStatus();
                if (connectStatus != null && connectStatus.intValue() == 0 && (interfaceC312150C5i = (InterfaceC312150C5i) ServiceManager.getService(InterfaceC312150C5i.class)) != null && !interfaceC312150C5i.isConnected()) {
                    value.setConnectStatus(null);
                    C0PLK c0plk2 = (C0PLK) ServiceManager.getService(C0PLK.class);
                    if (c0plk2 != null) {
                        Context context = this.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        c0plk2.M0(context, AFLambdaS312S0000000_15.get$arr$(14), new ALambdaS846S0100000_15(this, 22));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("connect status ");
                    sb2.append(value.getConnectStatus());
                    String strRelease = StringBuilderCache.release(sb2);
                    C0PLK c0plk3 = (C0PLK) ServiceManager.getService(C0PLK.class);
                    if (c0plk3 != null) {
                        c0plrLJJJLIIL = c0plk3.LJJJLIIL();
                    } else {
                        c0plrLJJJLIIL = null;
                    }
                    Integer first = LivePluginProperties.LIVE_BROADCAST_PREVIEW_LANDSCAPE_RATIO.LIZ().getFirst();
                    if (first != null && first.intValue() == 0) {
                        str = "vertical";
                    } else {
                        str = "horizontal";
                    }
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    Pair[] pairArr = new Pair[6];
                    if (c0plrLJJJLIIL != null) {
                        str5 = c0plrLJJJLIIL.LJI;
                    }
                    pairArr[0] = TuplesKt.to("device_name", str5);
                    AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
                    if (c0plrLJJJLIIL == null || (str2 = c0plrLJJJLIIL.LIZIZ) == null) {
                        str2 = "";
                    }
                    anchorVideoResolutionManager.getClass();
                    pairArr[1] = TuplesKt.to("clarity", AnchorVideoResolutionManager.LJIILIIL(str2));
                    pairArr[2] = TuplesKt.to("result", String.valueOf(0));
                    pairArr[3] = TuplesKt.to("shooting_mode", str);
                    pairArr[4] = TuplesKt.to("reson", strRelease);
                    if (c0plrLJJJLIIL != null) {
                        str3 = c0plrLJJJLIIL.LJ;
                    }
                    pairArr[5] = TuplesKt.to("device_model", str3);
                    iLiveLoggerLIZLLL.sendLog("livesdk_camera_live_take_connect_result", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, Room.class);
                }
            }
            String str6 = this.p;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onResume connectStatus:");
            sb3.append(value.getConnectStatus());
            ALogger.i(str6, StringBuilderCache.release(sb3));
        }
        LiveExternalByteSinkManager liveExternalByteSinkManager = this.q;
        if (liveExternalByteSinkManager != null) {
            liveExternalByteSinkManager.onResume();
        }
    }
}
