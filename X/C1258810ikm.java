package X;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Ensure;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.IOOMCallback;
import com.bytedance.crash.Npth;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.mt.precisefuse.BusinessTokenManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.launch.AppContextManagerIniter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ANRAndroid14NpthOptAB;
import com.ss.android.ugc.aweme.experiment.CrashCollectOptExperiment;
import com.ss.android.ugc.aweme.experiment.EnableSafeModeLazyExperiment;
import com.ss.android.ugc.aweme.experiment.NpthCrashAnrReportExperiment;
import com.ss.android.ugc.aweme.experiment.NpthLooperMonitorExperiment;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.legoImp.task.publishtest.PublishDrillServiceImpl;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ikm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258810ikm {
    public static final LruCache<String, String> LIZ = new LruCache<>(10);

    public static String LIZ() {
        StringBuilder sb = new StringBuilder("[\"\"");
        Map<String, String> mapSnapshot = LIZ.snapshot();
        for (String str : mapSnapshot.keySet()) {
            sb.append(String.format(",\"%s,%s\"", str, mapSnapshot.get(str)));
        }
        sb.append("]");
        return sb.toString();
    }

    public static void LIZIZ(final Context context, boolean z) {
        String str;
        C1259950imc c1259950imc = C997103oM.LIZ;
        String str2 = "CrashSdkSyncInitTask";
        if (z) {
            str = "CrashSdkSyncInitTask";
        } else {
            str = "CrashSdkSyncInitTask_ASYNC";
        }
        c1259950imc.LIZLLL(str, false);
        int i = Build.VERSION.SDK_INT;
        if (ToolUtils.getCurProcessName(context).contains("miniapp")) {
            return;
        }
        if (LocalTest.get().isFastbotRun(context)) {
            ((Application) AppContextManager.INSTANCE.getApplicationContext()).registerActivityLifecycleCallbacks(new C1258670ikY());
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if ((appContextManager.getChannel().equals("local_test") || appContextManager.getChannel().equals("integration")) && C709802j7.LIZIZ() && !C1258700ikb.LIZ) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.bytedance.scheme.router");
            if (i >= 34) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, new BroadcastReceiver() { // from class: X.0XDt
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(context2, intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public static void LIZ(Context context2, Intent intent) {
                        String scheme;
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        if (Objects.equals(intent.getAction(), "com.bytedance.scheme.router")) {
                            String stringExtra = intent.getStringExtra("router");
                            if (!TextUtils.isEmpty(stringExtra) && (scheme = Uri.parse(stringExtra).getScheme()) != null && C850980XJt.LIZIZ(scheme)) {
                                AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(context2, stringExtra, "");
                            } else if (SmartRouter.canOpen(stringExtra)) {
                                SmartRouter.buildRoute(context2, stringExtra).open();
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, "schema或url格式错误", 0));
                            }
                        }
                    }
                }, intentFilter, 4);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, new BroadcastReceiver() { // from class: X.0XDt
                    public AsyncContext _async_context;

                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context2, Intent intent) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            LIZ(context2, intent);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    public static void LIZ(Context context2, Intent intent) {
                        String scheme;
                        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                        LocationManagerLancet.dealWithLocationEnableChanged(intent);
                        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                        if (Objects.equals(intent.getAction(), "com.bytedance.scheme.router")) {
                            String stringExtra = intent.getStringExtra("router");
                            if (!TextUtils.isEmpty(stringExtra) && (scheme = Uri.parse(stringExtra).getScheme()) != null && C850980XJt.LIZIZ(scheme)) {
                                AdsUriJumperServiceImpl.LIZ().startAdsAppActivity(context2, stringExtra, "");
                            } else if (SmartRouter.canOpen(stringExtra)) {
                                SmartRouter.buildRoute(context2, stringExtra).open();
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, "schema或url格式错误", 0));
                            }
                        }
                    }
                }, intentFilter);
            }
            C1258700ikb.LIZ = true;
        }
        C1258700ikb.LIZ(context);
        if (!((Boolean) EnableSafeModeLazyExperiment.LIZ.getValue()).booleanValue()) {
            ExceptionManager exceptionManagerLIZIZ = ExceptionManager.LIZIZ(context);
            exceptionManagerLIZIZ.LIZ.LIZJ(exceptionManagerLIZIZ.LJ(ExceptionManager.LJIILL.LJII));
            exceptionManagerLIZIZ.LIZIZ.LIZJ(exceptionManagerLIZIZ.LJ(ExceptionManager.LJIILL.LJIIIIZZ));
            exceptionManagerLIZIZ.LIZJ.LIZJ(exceptionManagerLIZIZ.LJ(ExceptionManager.LJIILL.LJIIIZ));
            exceptionManagerLIZIZ.LIZLLL.LIZJ(exceptionManagerLIZIZ.LJFF(ExceptionManager.LJIILL.LJIILIIL));
        }
        String[] strArrLIZLLL = ExceptionManager.LIZIZ(context).LIZLLL();
        for (int i2 = 0; i2 < strArrLIZLLL.length; i2++) {
        }
        C2370751HkU c2370751HkULIZIZ = C2370751HkU.LIZIZ();
        if (c2370751HkULIZIZ.LIZ == null) {
            c2370751HkULIZIZ.LJ = true;
        }
        Npth.scanNativeCrash(context, new AbstractC1258650ikW() { // from class: X.0ikk
        }, strArrLIZLLL);
        Npth.registerCrashCallbackOnDrop(new AbstractC1258650ikW() { // from class: X.0ikl
        }, CrashType.ALL);
        Npth.setTerminateMonitorDelayTime(C1258860ikr.LIZ * 1000);
        if (C01G1.LIZ) {
            Npth.setOpenNewAnrMonitor(true);
            Npth.setANRCheckEnable(false);
        }
        String[] strArrLIZ = C1234640i7n.LIZ();
        if (strArrLIZ != null && strArrLIZ.length > 0) {
            for (String str3 : strArrLIZ) {
                Npth.addWhiteLogType(str3);
            }
        }
        if (C1258870iks.LIZ) {
            Npth.setFixDumpStack(true);
        }
        if (C01CI.LIZ) {
            Npth.setMaxCacheSize(C01CI.LIZIZ);
            Npth.setQueueLimitSize(C01CI.LIZJ);
        }
        if (((Boolean) CrashCollectOptExperiment.LIZ.getValue()).booleanValue()) {
            Npth.setCrashAccessibilityEnable(true);
        }
        if (((Boolean) ANRAndroid14NpthOptAB.LIZ.getValue()).booleanValue()) {
            Npth.setAnrMonitorOpt(true);
            Npth.addTag("npth_anr_monitor_opt", ProfileManager.VERSION);
        } else {
            Npth.addTag("npth_anr_monitor_opt", "0");
        }
        if (((Boolean) NpthLooperMonitorExperiment.LIZ.getValue()).booleanValue()) {
            Npth.addTag("AnrLooperMonitor", "true");
            C1264740iuL.LIZJ = true;
            if (MonitorManager.getAppMonitor() != null) {
                HandlerThreadC1252510iac.post(new Runnable() { // from class: X.0itw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1268740j0n.LIZJ.LJFF();
                    }
                });
            }
        } else {
            Npth.addTag("AnrLooperMonitor", "false");
        }
        int iIntValue = ((Number) NpthCrashAnrReportExperiment.LIZ.getValue()).intValue();
        if (iIntValue > 0) {
            Npth.setUploadDelayTime(iIntValue);
        }
        Npth.init(context, new C1268160izr(context), true, true, true);
        Npth.getConfigManager().setDefaultAnrCheckInterval(C1258850ikq.LIZ);
        C2370751HkU.LIZIZ().LJ = false;
        if (C01EC.LIZ) {
            Npth.setTagOpt(true);
        }
        C1258880ikt.LIZ(context);
        boolean zLIZIZ = C709802j7.LIZIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        if (AppContextManagerIniter.LIZ().getBoolean("crash_open_record", false) && zLIZIZ) {
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("crash_info", 0);
            Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync, "getRepoSync(...)");
            C1258830iko.LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync;
            Keva keva = null;
            if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getBoolean("crashReopen", false)) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("CrashToastThread");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "CrashReLaunchTask_registerNpthCallback_handler");
                transmitHandler.post(new Runnable() { // from class: X.07lk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DuxToast.showText(context, "因系统故障退出，已为你重启");
                    }
                });
            }
            Keva keva2 = C1258830iko.LIZ;
            if (keva2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("crashRecordRepo");
                keva2 = null;
            }
            keva2.storeBoolean("crashReopen", false);
            System.currentTimeMillis();
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("crash_info", 0);
            Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2, "getRepoSync(...)");
            C1258830iko.LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync2;
            if (Npth.isInit()) {
                Keva keva3 = C1258830iko.LIZ;
                if (keva3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("crashRecordRepo");
                } else {
                    keva = keva3;
                }
                final long j = keva.getLong("crashTime", System.currentTimeMillis());
                Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0ikn
                    @Override // com.bytedance.crash.ICrashCallback
                    public final void onCrash(CrashType type, String str4, Thread thread) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        if (!TextUtils.isEmpty(str4)) {
                            Context context2 = context;
                            long j2 = j;
                            try {
                                if (type != CrashType.OOM) {
                                    C1258830iko.LIZ(type, context2, j2);
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.cr.CrashReLaunchTask$registerNpthCallback$2", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }, CrashType.ALL);
                Npth.registerOOMCallback(new IOOMCallback() { // from class: X.0ikp
                    @Override // com.bytedance.crash.IOOMCallback
                    public final void onCrash(CrashType type, Throwable th, Thread thread, long j2) {
                        Intrinsics.checkNotNullParameter(type, "type");
                        try {
                            C1258830iko.LIZ(type, context, j);
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.cr.CrashReLaunchTask$registerNpthCallback$3", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th2));
                        }
                    }
                });
            }
        }
        C1259950imc c1259950imc2 = C997103oM.LIZ;
        if (!z) {
            str2 = "CrashSdkSyncInitTask_ASYNC";
        }
        c1259950imc2.LJI(str2, false);
        ICrashCallback iCrashCallback = new ICrashCallback() { // from class: X.02il
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType crashType, String str4, Thread thread) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("key", crashType.name());
                        jSONObject.put("stack", str4);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.cr.CrashSdkSyncInitTask$3", "ocra", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dy_slardar_crash", jSONObject, "com.ss.android.ugc.aweme.legoImp.task.crash.CrashSdkSyncInitTask", "com.ss.android.ugc.aweme.legoImp.task.crash.CrashSdkSyncInitTask$3", "onCrash", "(Lcom/bytedance/crash/CrashType;Ljava/lang/String;Ljava/lang/Thread;)V", "0");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.cr.CrashSdkSyncInitTask$3", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        };
        CrashType crashType = CrashType.ALL;
        Npth.registerCrashCallback(iCrashCallback, crashType);
        InterfaceC1259610im4 interfaceC1259610im4 = new InterfaceC1259610im4() { // from class: X.0iln
            @Override // X.InterfaceC1259610im4
            public final void LIZ() {
            }

            @Override // X.InterfaceC1259610im4
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1259610im4
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1259610im4
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC1259610im4
            public final void LJI(Throwable th) {
                th.printStackTrace(new PrintStream(new ByteArrayOutputStream()));
                HashMap map = new HashMap();
                map.put("PreciseFuse/Token", C1259590im2.LIZ().toString());
                Ensure.ensureNotReachHere("LOG_TYPE_PUBLISH_SPEC_ACT_FUSED_TEST", th, "PENDANT_TIME_SWITCH", map);
            }

            @Override // X.InterfaceC1259610im4
            public final void LJ(String str4, String str5) {
                Npth.addTag(str4, str5);
            }

            @Override // X.InterfaceC1259610im4
            public final void LJFF(Context context2, String str4) {
                PublishDrillServiceImpl.LIZJ().LIZ(context2, str4);
            }
        };
        C1259590im2.LIZIZ = context;
        C1259590im2.LIZJ = interfaceC1259610im4;
        BusinessTokenManager.LJFF.LIZLLL = new C1258630ikU();
        Npth.addAttachUserData(new AttachUserData() { // from class: X.0ika
            @Override // com.bytedance.crash.AttachUserData
            public final Map getUserData(CrashType crashType2) {
                HashMap map = new HashMap();
                map.put("PreciseFuse/Token", C1259590im2.LIZ().toString());
                map.put("Gecko/Record", C1258810ikm.LIZ());
                return map;
            }
        }, crashType);
        GeckoGlobalManager.registerGeckoUpdateListener(new GeckoUpdateListener() { // from class: X.0jj6
            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onChannelAccess(GeckoUpdateListener.GeckoParams geckoParams) {
                super.onChannelAccess(geckoParams);
                if (geckoParams != null) {
                    long j2 = geckoParams.version;
                    if (j2 != 0) {
                        String.format("%s,%s,%s,%d", geckoParams.accessKey, geckoParams.channel, Long.valueOf(j2), Long.valueOf(System.currentTimeMillis()));
                        LruCache<String, String> lruCache = C1258810ikm.LIZ;
                        synchronized (lruCache) {
                            lruCache.put(String.format("%s,%s", geckoParams.accessKey, geckoParams.channel), String.format("%s,%d", Long.valueOf(geckoParams.version), Long.valueOf(System.currentTimeMillis())));
                        }
                    }
                }
            }
        });
    }
}
