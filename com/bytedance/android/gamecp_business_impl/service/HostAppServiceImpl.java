package com.bytedance.android.gamecp_business_impl.service;

import X.C0VMG;
import X.C20049013Px;
import X.C909570ZfU;
import X.InterfaceC1418820mur;
import X.InterfaceC1422990n1a;
import X.InterfaceC2252571CzM;
import X.InterfaceC2252591CzO;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.android.gamecp.host_api.callback.TTCJPayResult;
import com.bytedance.android.gamecp.host_api.model.PushInfo;
import com.bytedance.android.gamecp.host_api.service.IHostAppService;
import com.bytedance.android.gamecp.host_api.service.depend.IPluginInstallCallback;
import com.bytedance.android.gamecp_business_impl.service.model.GameCpInnerPushInfo;
import com.bytedance.android.gamecp_business_impl.service.ui.GameCpInnerPushView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HostAppServiceImpl implements IHostAppService, IInnerPushHandler {
    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public void checkUploadPlugin(Context context, boolean z, IPluginInstallCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public Activity[] getActivityStack() {
        return ActivityStack.getActivityStack();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public String getAppLogCurrentSessionId() {
        return AppLog.getCurrentSessionId();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public Activity getCurrentActivity() {
        return AppMonitor.INSTANCE.getCurrentActivity();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public Activity getMainActivity() {
        return ActivityStack.getMainActivity();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public Activity getPreviousActivity() {
        return ActivityStack.getPreviousActivity();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public Activity getResumedActivity() {
        return ActivityStack.getResumedActivity();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public Activity getTopActivity() {
        return ActivityStack.getTopActivity();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public Activity getValidTopActivity() {
        return ActivityStack.getValidTopActivity();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public boolean isAppBackground() {
        return AppMonitor.INSTANCE.isAppBackground();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public boolean isPreinstall() {
        return AppContextManager.INSTANCE.isPreinstall();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public float getFontScale() {
        return LargeFontModeService.LIZ().getCurrentFontScale();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public String getSessionId() {
        return LiveHostOuterService.LJ().getSessionId();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public float getDeviceScore() {
        return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).benchmarkService().getByteBenchDeviceScore();
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public Map<String, String> getNQEParams() {
        HashMap map = new HashMap();
        try {
            C909570ZfU packetLossRateMetrics = TTNetInit.getPacketLossRateMetrics(1);
            Intrinsics.checkNotNullExpressionValue(packetLossRateMetrics, "getPacketLossRateMetrics(...)");
            map.put("quic_send_loss_rate", String.valueOf(packetLossRateMetrics.LIZ));
            map.put("quic_receive_loss_rate", String.valueOf(packetLossRateMetrics.LIZIZ));
            map.put("net_effective_connection_type", String.valueOf(TTNetInit.getEffectiveConnectionType()));
            map.put("video_download_speed", String.valueOf(C20049013Px.LIZLLL()));
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.hos20", "gnqep", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return map;
        }
    }

    public Disposable registerAppBackgroundListener(Consumer<Boolean> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        return AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(consumer);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public void startFileCacheClean(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FileCacheManagerServiceImpl.LJIIJ().LJII(activity);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public void showLocalInnerPush(PushInfo pushInfo) {
        Intrinsics.checkNotNullParameter(pushInfo, "pushInfo");
        GameCpInnerPushInfo gameCpInnerPushInfo = new GameCpInnerPushInfo(pushInfo.LIZ, pushInfo.LIZIZ, pushInfo.LIZJ, pushInfo.LIZLLL, pushInfo.LJ, pushInfo.LJFF);
        InnerPushConfig innerPushConfig = new InnerPushConfig(gameCpInnerPushInfo, new GameCpInnerPushView(this, new ALambdaS313S0300000_39(gameCpInnerPushInfo, this, pushInfo, 23)), "gamecp", InnerPushPriority.Priority50, 5000, true, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359));
        innerPushConfig.setForceUseDialogWindow(true);
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).showLocalInnerPush(innerPushConfig, this);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public void registerLiveLifeCycleListener(InterfaceC2252571CzM interfaceC2252571CzM) {
        if (interfaceC2252571CzM == null) {
            return;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        interfaceC2252571CzM.LJ(appMonitor.isAppBackground(), true);
        appMonitor.getActivityCreatedOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(interfaceC2252571CzM, 8), 87));
        appMonitor.getActivityStartedOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(interfaceC2252571CzM, 9), 87));
        appMonitor.getActivityResumedOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(interfaceC2252571CzM, 10), 87));
        appMonitor.getActivityPausedOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(interfaceC2252571CzM, 11), 87));
        appMonitor.getActivityStoppedOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(interfaceC2252571CzM, 12), 87));
        appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(interfaceC2252571CzM, 13), 87));
        appMonitor.getActivitySaveInstanceOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(interfaceC2252571CzM, 14), 87));
        appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS932S0100000_48(interfaceC2252571CzM, 15), 87));
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public void centerToast(Context context, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof ICustomToast) {
            DmtToast.makeNeutralToast(currentActivity, str).show();
        } else {
            DmtToast.makeNeutralToast(context, str).show();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public void getFont(Context context, String fontName, final Function1<? super Typeface, Unit> callback) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (context == null) {
            return;
        }
        DuxFontHelper.INSTANCE.getFont(context, fontName, new DuxFontHelper.Callback() { // from class: X.0QNQ
            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onFailed(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onSuccess(Typeface result) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.invoke(result);
            }
        }, "dux_typeface", 6000L);
    }

    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public void makeShowCustomToast(Context context, String str, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str != null && str.length() != 0) {
            try {
                final IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, str, null, null, i, false, null, false, 204, null);
                if (i != 0 && i != 1) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "HostAppServiceImpl_makeShowCustomToast");
                    transmitHandler.postDelayed(new Runnable() { // from class: X.1Br7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IDuxToastOperation iDuxToastOperation = iDuxToastOperationMakeShowSystemToast$default;
                            if (iDuxToastOperation != null) {
                                iDuxToastOperation.dismiss();
                            }
                        }
                    }, i);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.hos20", "makscustoa", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public void startBindMobileFullFragment(Activity activity, String str, String str2, InterfaceC2252591CzO interfaceC2252591CzO) {
        ((C0VMG) AccountProxyService.bindService()).LIZIZ(activity, str2, null, new IAccountService.OnLoginAndLogoutResult() { // from class: X.1CzN
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
            public final void onResult(int i, int i2, Object obj) {
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0n1Z] */
    @Override // com.bytedance.android.gamecp.host_api.service.IHostAppService
    public void cjPay(Context context, String aid, String did, Map<String, String> map, String str, Map<String, String> map2, Map<String, String> map3, final InterfaceC1422990n1a interfaceC1422990n1a) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(did, "did");
        LiveOuterService.LLLLLLIL().LJJIJIIJIL(context, aid, did, map, str, map2, map3, new InterfaceC1418820mur() { // from class: X.0n1Z
            @Override // X.InterfaceC1418820mur
            public final void LIZ(C1418830mus c1418830mus) {
                TTCJPayResult tTCJPayResult = new TTCJPayResult();
                tTCJPayResult.setCallBackInfo(c1418830mus.LIZ);
                tTCJPayResult.setCode(c1418830mus.LIZIZ);
                InterfaceC1422990n1a interfaceC1422990n1a2 = interfaceC1422990n1a;
                if (interfaceC1422990n1a2 != null) {
                    interfaceC1422990n1a2.LIZ(tTCJPayResult);
                }
            }

            @Override // X.InterfaceC1418820mur
            public void onEvent(String action, Map<String, String> paramMap) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(paramMap, "paramMap");
                InterfaceC1422990n1a interfaceC1422990n1a2 = interfaceC1422990n1a;
                if (interfaceC1422990n1a2 != null) {
                    interfaceC1422990n1a2.onEvent(action, paramMap);
                }
            }
        });
    }
}
