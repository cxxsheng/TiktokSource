package X;

import O.O;
import Y.ACListenerS561S0100000_39;
import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.gamecp_business_impl.service.download.bridge.GameDownloadService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.encryptor.EncryptorUtil;
import com.bytedance.hume.readapk.HumeSDK;
import com.bytedance.hume.readapk.IApkPathFetcher;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginExperiment;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.download.api.DownloadConfigure;
import com.ss.android.download.api.DownloadReverseExperimentInterface;
import com.ss.android.download.api.config.AppStatusChangeListener;
import com.ss.android.download.api.config.DownloadBpeaCertFactory;
import com.ss.android.download.api.config.DownloadBusinessInterceptor;
import com.ss.android.download.api.config.DownloadConfigureInterceptor;
import com.ss.android.download.api.config.DownloadEventInterceptFactory;
import com.ss.android.download.api.config.DownloadEventLogger;
import com.ss.android.download.api.config.DownloadEventModelFactory;
import com.ss.android.download.api.config.DownloadLoggerListener;
import com.ss.android.download.api.config.DownloadNetworkFactory;
import com.ss.android.download.api.config.DownloadPermissionChecker;
import com.ss.android.download.api.config.DownloadProgressHandleFactory;
import com.ss.android.download.api.config.DownloadPushFactory;
import com.ss.android.download.api.config.DownloadSettings;
import com.ss.android.download.api.config.DownloadTLogger;
import com.ss.android.download.api.config.DownloadTaskQueueHandleFactory;
import com.ss.android.download.api.config.DownloadUIFactory;
import com.ss.android.download.api.config.DownloadUserEventLogger;
import com.ss.android.download.api.config.IDownloadCertManager;
import com.ss.android.download.api.config.IDownloaderMonitor;
import com.ss.android.download.api.config.IEncryptor;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.config.IPackageChannelChecker;
import com.ss.android.download.api.config.IPermissionCallback;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.model.AppLinkCallbackModel;
import com.ss.android.download.api.model.DownloadAlertDialogInfo;
import com.ss.android.download.api.model.DownloadEventModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.downloadlib.DownloadConfigureInterceptorHolder;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.downloader.InsertAppendHandler;
import com.ss.android.downloadlib.install.AppFloatingWindowInterceptor;
import com.ss.android.downloadlib.install.IBeforeInterceptCallback;
import com.ss.android.downloadlib.install.IDownloadInstallFeatureCallback;
import com.ss.android.downloadlib.scheme.SchemeListHelper;
import com.ss.android.downloadlib.utils.AntiHijackUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallStatsReporter;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAppInstallHandler;
import com.ss.android.socialbase.appdownloader.depend.IPrivacyPolicyCallback;
import com.ss.android.socialbase.appdownloader.service.AppDownloadServiceLoader;
import com.ss.android.socialbase.downloader.depend.GlobalListenerAdaptor;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorTeaListener;
import com.ss.android.socialbase.downloader.depend.IDownloadPluginDegradeListener;
import com.ss.android.socialbase.downloader.depend.IDownloadSettings;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.DownloaderBuilder;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.monitor.IDownloadMonitorListener;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.ss.android.socialbase.downloader.thread.DefaultThreadFactory;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.IGameCenterService;
import com.ss.android.ugc.aweme.IMicroAppService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.depend.DownloadConfigDepend;
import com.ss.android.ugc.aweme.ad.download.depend.GameCpDownloadEventSender;
import com.ss.android.ugc.aweme.ad.download.na.DownloadTaskCompat;
import com.ss.android.ugc.aweme.ad.download.settings.DelayInitDownloadCacheAB;
import com.ss.android.ugc.aweme.ad.download.settings.DownloadCacheInitOpt;
import com.ss.android.ugc.aweme.ad.download.settings.DownloadInternalOptAB;
import com.ss.android.ugc.aweme.ad.download.settings.DownloadLogExp;
import com.ss.android.ugc.aweme.ad.download.settings.DownloadManagementConfig;
import com.ss.android.ugc.aweme.ad.download.settings.EnableDownloadSettingsCache;
import com.ss.android.ugc.aweme.ad.download.settings.InitDownloadMonitorTeaListener;
import com.ss.android.ugc.aweme.ad.download.settings.IsUseNewDownloadRunnable;
import com.ss.android.ugc.aweme.ad.download.settings.MainThreadDBTimeout;
import com.ss.android.ugc.aweme.ad.download.settings.UseHttp1;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.service.ILocalTestService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.download.component_api.depend.IDownloadConfigDepend;
import com.ss.android.ugc.aweme.experiment.ANRDownloaderOptAB;
import com.ss.android.ugc.aweme.experiment.DownloaderConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.miniapp_business.impl.MicroAppServiceImpl;
import com.ss.android.ugc.aweme.pangolin.service.PangolinAdSdkServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11bV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19575011bV {
    public static volatile boolean LJ;
    public static volatile C19575011bV LJFF;
    public C11SO LIZ;
    public InterfaceC19575811bd LIZIZ;
    public IDownloadConfigDepend LIZJ;
    public JSONObject LIZLLL;

    public final JSONObject LIZJ() throws JSONException {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.LIZLLL != null) {
            if (((Boolean) EnableDownloadSettingsCache.LIZ.getValue()).booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                return this.LIZLLL;
            }
        }
        JSONObject settings = this.LIZJ.getSettings();
        try {
            int iIntValue = ((Number) DelayInitDownloadCacheAB.LIZ.getValue()).intValue();
            if (iIntValue > 0) {
                settings.put("delay_init_download_cache_ms", iIntValue);
                settings.put("active_load_download_cache", 1);
            }
            Lazy lazy = DownloadInternalOptAB.LIZ;
            if (((Number) lazy.getValue()).intValue() % 10 == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                settings.put("sql_download_cache_time_opt", 1);
                settings.put("fix_anr_progress_handle_msg", 1);
                settings.put("single_async_handle_operation", 1);
                settings.put("fix_anr_isolate_engine_and_cache", 1);
                settings.put("fix_anr_remove_report_idle_status", 1);
            }
            long jIntValue = ((Number) lazy.getValue()).intValue() / 10;
            if (jIntValue > 0) {
                settings.put("delay_refresh_unsuccess_task_ms", jIntValue);
            }
            C19575311bY c19575311bY = (C19575311bY) DownloadCacheInitOpt.LIZIZ.getValue();
            if (c19575311bY.LIZIZ()) {
                int iLJ = c19575311bY.LJ();
                int iLIZLLL = c19575311bY.LIZLLL();
                int iLIZJ = c19575311bY.LIZJ();
                if (iLJ > 0) {
                    settings.put("sql_download_cache_init_single_load_count_limit", iLJ);
                }
                if (iLIZLLL > 0) {
                    settings.put("sql_download_cache_init_single_load_sleep_time_ms", iLIZLLL);
                }
                if (iLIZJ > 0) {
                    settings.put("load_db_wait_time_ms", iLIZJ);
                }
                if (c19575311bY.LIZ()) {
                    settings.put("biz_close_db_batch_init", true);
                }
            }
            settings.put("enable_target_34", 1);
            int iIntValue2 = ((Number) MainThreadDBTimeout.LIZ.getValue()).intValue();
            if (iIntValue2 > 0) {
                settings.put("main_thread_db_op_max_time_ms", iIntValue2);
            }
            if (((Boolean) IsUseNewDownloadRunnable.LIZ.getValue()).booleanValue()) {
                settings.put("setting_tag", "newDownloadRunnable");
                if (((Boolean) UseHttp1.LIZ.getValue()).booleanValue()) {
                    settings.put("ttnet_proto_type", 1);
                    settings.put("setting_tag", "useHttp1");
                }
            } else {
                settings.put("setting_tag", "oldDownloadRunnable");
            }
            int i = C19576411bj.LIZ;
            if (i != 0) {
                settings.put("throttle_thread_pool_opt", 1);
            }
            if (i != 0 && i != 2) {
                settings.put("global_thread_pool_opt", 1);
            }
            if (IPluginExperiment.CC.getInstance().LIZLLL()) {
                settings.put("enable_plugin_download_opt", 1);
                settings.put("plugin_thread_pool_size", IPluginExperiment.CC.getInstance().LJ());
                settings.put("plugin_degrade_backup_timeout_s", IPluginExperiment.CC.getInstance().LJFF());
            } else {
                settings.put("enable_plugin_download_opt", 0);
            }
            DownloaderConfig downloaderConfig = (DownloaderConfig) ANRDownloaderOptAB.LIZ.getValue();
            if (downloaderConfig.getEnable()) {
                settings.put("downloading_task_anr_sleep_time_s", downloaderConfig.getDelayTimeS());
                settings.put("downloading_task_anr_sleep_prohibit_scene_list", new JSONArray(downloaderConfig.getWhiteList()));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lru_download_info_cache_enable : ");
            sb.append(settings.optInt("lru_download_info_cache_enable"));
            AdALogHelper.LIZJ("TTDownloaderFactory", StringBuilderCache.release(sb));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.ttd", "gdowset1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (((Boolean) EnableDownloadSettingsCache.LIZ.getValue()).booleanValue()) {
            z3 = true;
        }
        if (z3) {
            this.LIZLLL = settings;
        }
        if (settings == null) {
            return new JSONObject();
        }
        return settings;
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onAgreePrivacyDialog(C18QP c18qp) {
        SchemeListHelper.inst().start();
        EventBusWrapper.unregister(this);
    }

    public final void LIZIZ(final Context context) throws JSONException {
        Object objCreateFailure;
        AppInfo appInfoBuild;
        String strLIZ;
        C12JD c12jd;
        boolean z;
        String deviceId;
        AdALogHelper.LIZJ("TTDownloaderFactory", "start init");
        GlobalListenerAdaptor.setEnabled(GameDownloadService.LIZ().LJFF());
        IDownloadHttpService tTNetDownloadHttpService = null;
        if (context == null) {
            objCreateFailure = null;
        } else {
            try {
                if (GameDownloadService.LIZ().LJIIIIZZ()) {
                    if (GameDownloadService.LIZ().LJFF()) {
                        AdALogHelper.LJIIIIZZ("DownloadTaskCompat", "isAbEnable = false");
                    } else {
                        DownloadTaskCompat.LIZ(context);
                    }
                } else {
                    AdALogHelper.LJIIIIZZ("DownloadTaskCompat", "transferEnable = false");
                }
                objCreateFailure = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.na.DownloadTaskCompat", "ttDownloaderDoInit", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            AdALogHelper.LIZJ("DownloadTaskCompat", "ttDownloaderDoInit compat Throwable = " + thM1869exceptionOrNullimpl);
        }
        Downloader.loadService(new AppDownloadServiceLoader());
        DownloadComponentManager.setDownloadInterceptor(this.LIZJ.getDownloadInterceptor());
        AppDownloader.getInstance().setAppInstallHandler(new IDownloadAppInstallHandler() { // from class: X.11br
            @Override // com.ss.android.socialbase.appdownloader.depend.IDownloadAppInstallHandler
            public final void startActivity(Context context2, Intent intent) {
                String stringExtra;
                String stringExtra2;
                InterfaceC1125360fHX interfaceC1125360fHXLLZLLIL;
                IMicroAppService iMicroAppServiceLIZJ;
                this.LIZ.getClass();
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    context2 = topActivity;
                }
                if (intent != null) {
                    String stringExtra3 = "";
                    if (!intent.hasExtra("install_biz_type")) {
                        stringExtra = "";
                    } else {
                        stringExtra = intent.getStringExtra("install_biz_type");
                        intent.removeExtra("install_biz_type");
                    }
                    if (!intent.hasExtra("install_cert_id")) {
                        stringExtra2 = "";
                    } else {
                        stringExtra2 = intent.getStringExtra("install_cert_id");
                        intent.removeExtra("install_cert_id");
                    }
                    if (intent.hasExtra("install_biz_params_json")) {
                        stringExtra3 = intent.getStringExtra("install_biz_params_json");
                        intent.removeExtra("install_biz_params_json");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startInstallActivity  bizType = ");
                    sb.append(stringExtra);
                    sb.append(" certId = ");
                    sb.append(stringExtra2);
                    sb.append(" certData = ");
                    sb.append(stringExtra3);
                    AdALogHelper.LIZJ("TTDownloaderFactory", StringBuilderCache.release(sb));
                    if ("GAME".equals(stringExtra)) {
                        try {
                            IGameCPService gameCPService = GameCPManager.getGameCPService();
                            if (gameCPService != null && (interfaceC1125360fHXLLZLLIL = gameCPService.LLZLLIL()) != null) {
                                interfaceC1125360fHXLLZLLIL.LJIJ(interfaceC1125360fHXLLZLLIL.LJIJI(stringExtra3, "install_apk"), null);
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ad.do.na.ttd", "lambda$doInit$0", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    } else if (!BizLineType.AD.name().equals(stringExtra) && !BizLineType.STAR_MAP.name().equals(stringExtra)) {
                        if ("miniapp".equals(stringExtra)) {
                            try {
                                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMicroAppService.class, false);
                                if (serviceFromMap != null) {
                                    iMicroAppServiceLIZJ = (IMicroAppService) serviceFromMap;
                                } else {
                                    iMicroAppServiceLIZJ = MicroAppServiceImpl.LIZJ();
                                }
                                iMicroAppServiceLIZJ.injectRouteOutParamIntent(stringExtra2, stringExtra3, intent);
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ad.do.na.ttd", "lambda$doInit$0", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        } else if ("vega".equals(stringExtra)) {
                            try {
                                RouteOutCertDataHelper.INSTANCE.injectRouteOutCertIdToIntent(stringExtra2, intent);
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.ad.do.na.ttd", "lambda$doInit$0", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    } else {
                        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
                        routeOutCertDataHelper.injectRouteOutCertIdToIntent(stringExtra2, intent);
                        HashMap map = new HashMap();
                        if (!TextUtils.isEmpty(stringExtra3)) {
                            try {
                                JSONObject jSONObject = new JSONObject(stringExtra3);
                                Iterator<String> itKeys = jSONObject.keys();
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    map.put(next, jSONObject.get(next));
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.ttd", "crp", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                        routeOutCertDataHelper.injectBizReportParamsToIntent(intent, map);
                    }
                }
                AppJumpEntry.startActivity(context2, intent, new TokenCert("bpea-app-downloader-appjump"));
                EventBusWrapper.post(new C19577411bt());
            }
        });
        AppDownloader.getInstance().setAppInstallStatsReporter(new IAppInstallStatsReporter() { // from class: X.0zHm
            @Override // com.ss.android.socialbase.appdownloader.depend.IAppInstallStatsReporter
            public final void report(JSONObject jSONObject) {
                if (jSONObject != null) {
                    try {
                        GameCPLogger.LIZJ("AppInstallStatsReporter", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_technology_app_install_stats", jSONObject, "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory", "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory$4", "report", "(Lorg/json/JSONObject;)V", "0");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.TTDownloaderFactory$4", "r", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
        DownloadConfigureInterceptor downloadConfigureInterceptor = PangolinAdSdkServiceImpl.LIZIZ().getDownloadConfigureInterceptor();
        if (downloadConfigureInterceptor != null) {
            DownloadConfigureInterceptorHolder.getInstance().setDownloadConfigureInterceptor(downloadConfigureInterceptor);
        }
        if (LIZJ().optInt("download_install_finish_opt_rollback_switch", 0) == 1) {
            AppDownloader.setEnableAppInstallDownloadReceiver(true);
        }
        AppDownloader.getInstance().setPrivacyPolicyCallback(new IPrivacyPolicyCallback() { // from class: X.11bk
            @Override // com.ss.android.socialbase.appdownloader.depend.IPrivacyPolicyCallback
            public final boolean isUserAgreePrivacyPolicy() {
                return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            }
        });
        DownloadConfigure eventLogger = TTDownloader.inst(context).getDownloadConfigure().setDownloadPermissionChecker(new DownloadPermissionChecker() { // from class: X.11cO
            @Override // com.ss.android.download.api.config.DownloadPermissionChecker
            public final void onRequestPermissionsResult(Activity activity, int i, String[] strArr, int[] iArr) {
            }

            @Override // com.ss.android.download.api.config.DownloadPermissionChecker
            public final boolean hasPermission(Context context2, String str) {
                if (context2 == null || ContextCompat.checkSelfPermission(context2, str) != 0) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.download.api.config.DownloadPermissionChecker
            public final void requestPermission(final Activity activity, String[] strArr, final IPermissionCallback iPermissionCallback) {
                final C19575011bV c19575011bV = this.LIZ;
                c19575011bV.getClass();
                if (activity != null) {
                    boolean z2 = true;
                    int i = 0;
                    while (true) {
                        if (i < strArr.length) {
                            if (ContextCompat.checkSelfPermission(activity, strArr[0]) == 0) {
                                z2 = true;
                                i++;
                            } else {
                                z2 = false;
                                break;
                            }
                        } else {
                            i = 0;
                            break;
                        }
                    }
                    if (iPermissionCallback != null) {
                        if (z2) {
                            iPermissionCallback.onGranted();
                            return;
                        }
                        final String str = strArr[i];
                        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.with("bpea-ad_download_na_ttdownloaderfactory"));
                        ezPermissionRequestBuilderWith.permissions(str);
                        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.11cQ
                            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                            public final void onResult(boolean z3, List list, List list2) {
                                C19575011bV c19575011bV2 = c19575011bV;
                                Activity activity2 = activity;
                                String str2 = str;
                                IPermissionCallback iPermissionCallback2 = iPermissionCallback;
                                c19575011bV2.getClass();
                                if (!z3) {
                                    if (!ActivityCompat.shouldShowRequestPermissionRationale(activity2, str2)) {
                                        DmtDialog.Builder builder = new DmtDialog.Builder(activity2);
                                        builder.setMessage(R.string.__res_0x7f110662);
                                        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                                        builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS561S0100000_39(activity2, 4));
                                        builder.create().showDmtDialog();
                                    }
                                    iPermissionCallback2.onDenied(str2);
                                    return;
                                }
                                iPermissionCallback2.onGranted();
                            }
                        });
                    }
                }
            }
        }).setEventLogger(new DownloadEventLogger() { // from class: X.11aI
            @Override // com.ss.android.download.api.config.DownloadEventLogger
            public void onEvent(DownloadEventModel downloadEventModel) {
                C11SO c11so = this.LIZ.LIZ;
                if (c11so != null) {
                    c11so.LIZ(downloadEventModel);
                }
                DownloadEventLogger downloadEventLogger = PangolinAdSdkServiceImpl.LIZIZ().getDownloadEventLogger();
                if (downloadEventLogger != null) {
                    downloadEventLogger.onEvent(downloadEventModel);
                }
            }

            @Override // com.ss.android.download.api.config.DownloadEventLogger
            public void onV3Event(DownloadEventModel downloadEventModel) {
                C11SO c11so = this.LIZ.LIZ;
                if (c11so != null) {
                    c11so.LIZIZ(downloadEventModel);
                }
                DownloadEventLogger downloadEventLogger = PangolinAdSdkServiceImpl.LIZIZ().getDownloadEventLogger();
                if (downloadEventLogger != null) {
                    downloadEventLogger.onV3Event(downloadEventModel);
                }
            }
        });
        Lazy lazy = GameCpDownloadEventSender.LIZ;
        DownloadConfigure appStatusChangeListener = eventLogger.setDownloadEventInterceptFactory(new DownloadEventInterceptFactory() { // from class: X.11YB
            @Override // com.ss.android.download.api.config.DownloadEventInterceptFactory
            public final void interceptDownloadEvent(DownloadEventModel downloadEventModel, int i, JSONObject jSONObject) {
                Map<String, Object> liveSettings;
                JSONObject v3EventParams;
                String strOptString;
                C11YE c11ye;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("interceptDownloadEvent interceptCode:");
                sb.append(i);
                GameCPLogger.LIZ("GameCpDownloadEventSender", StringBuilderCache.release(sb));
                IGameCPService gameCPService = GameCPManager.getGameCPService();
                if (gameCPService != null && (liveSettings = gameCPService.getLiveSettings()) != null && Intrinsics.areEqual(liveSettings.get("live_gamecp_download_click_start_enable"), (Object) 1)) {
                    Lazy lazy2 = GameCpDownloadEventSender.LIZ;
                    Intrinsics.checkNotNull(downloadEventModel);
                    if (downloadEventModel.isAd()) {
                        v3EventParams = C11YD.LIZ(downloadEventModel);
                    } else {
                        v3EventParams = downloadEventModel.getV3EventParams();
                    }
                    if (v3EventParams != null) {
                        strOptString = v3EventParams.optString("product_type");
                    } else {
                        strOptString = null;
                    }
                    if (!Intrinsics.areEqual(strOptString, "live_union")) {
                        GameCPLogger.LIZ("GameCpDownloadEventSender", "非联运，return");
                        return;
                    }
                    if (downloadEventModel.isAd()) {
                        c11ye = new C11YE() { // from class: X.11Y9
                            public static final /* synthetic */ int LIZ = 0;

                            @Override // X.C11YE
                            public final void LIZIZ(DownloadEventModel eventModel) throws JSONException {
                                JSONObject jSONObjectPut;
                                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                                if (!Intrinsics.areEqual(eventModel.getLabel(), "click_start")) {
                                    return;
                                }
                                try {
                                    JSONObject jSONObjectLIZ = C11YD.LIZ(eventModel);
                                    if (jSONObjectLIZ != null && (jSONObjectPut = jSONObjectLIZ.put("gamecp_is_real_download", false)) != null) {
                                        eventModel.getExtJson().put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.adg", "apclste", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }

                            @Override // X.C11YE
                            public final void LIZ(DownloadEventModel eventModel) throws JSONException {
                                Integer numValueOf;
                                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                                if (!Intrinsics.areEqual(eventModel.getLabel(), "download_failed")) {
                                    return;
                                }
                                JSONObject jSONObjectLIZ = C11YD.LIZ(eventModel);
                                if (jSONObjectLIZ != null) {
                                    numValueOf = Integer.valueOf(jSONObjectLIZ.optInt("fail_status"));
                                } else {
                                    numValueOf = null;
                                }
                                GameCPLogger.LIZ("GameCpDownloadEventSender", "handleSendV3Event eventName:" + eventModel + ".v3EventName fail:" + numValueOf);
                                if (numValueOf != null && numValueOf.intValue() == 1013) {
                                    try {
                                        eventModel.getExtJson().put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ.put("gamecp_is_real_download", false)));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.adg", "apfai2ep", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    GameCPLogger.LIZ("GameCpDownloadEventSender", "download_fail 1013 新增字段:gamecp_is_real_download");
                                }
                            }

                            @Override // X.C11YE
                            public void onClickStartRealDownloadEvent(DownloadEventModel oldEventModel) throws JSONException {
                                JSONObject jSONObject2;
                                String strOptString2;
                                Intrinsics.checkNotNullParameter(oldEventModel, "oldEventModel");
                                if (oldEventModel.isAd()) {
                                    try {
                                        jSONObject2 = new JSONObject(oldEventModel.getExtJson().optString("ad_extra_data"));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.adg", "buademod", "java/lang/Exception", ProfileManager.VERSION);
                                        jSONObject2 = new JSONObject();
                                    }
                                    DownloadEventModel.Builder builder = new DownloadEventModel.Builder();
                                    builder.setAdId(oldEventModel.getAdId());
                                    builder.setIsV3(true);
                                    builder.setCategory(oldEventModel.getCategory());
                                    builder.setTag(oldEventModel.getTag());
                                    builder.setLabel(oldEventModel.getLabel());
                                    builder.setExtValue(oldEventModel.getExtValue());
                                    builder.setIsAd(false);
                                    builder.setExtJson(jSONObject2);
                                    builder.setParamsJson(oldEventModel.getParamsJson());
                                    builder.setRefer(oldEventModel.getRefer());
                                    oldEventModel = builder.build();
                                    Intrinsics.checkNotNullExpressionValue(oldEventModel, "build(...)");
                                }
                                JSONObject v3EventParams2 = oldEventModel.getV3EventParams();
                                if (v3EventParams2 != null) {
                                    strOptString2 = v3EventParams2.optString("unity_label");
                                } else {
                                    strOptString2 = null;
                                }
                                GameCPLogger.LIZ("GameCpDownloadEventSender", O.C("real start label ", strOptString2));
                                if (!Intrinsics.areEqual(strOptString2, "real_start_download_for_no_wifi")) {
                                    return;
                                }
                                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("click_start_real_download", oldEventModel.getV3EventParams(), "com.ss.android.ugc.aweme.ad.download.depend.AdGameEvent", "com.ss.android.ugc.aweme.ad.download.depend.AdGameEvent", "onClickStartRealDownloadEvent", "(Lcom/ss/android/download/api/model/DownloadEventModel;)V", "0");
                            }
                        };
                    } else {
                        c11ye = new C11YE() { // from class: X.11YA
                            @Override // X.C11YE
                            public final void LIZIZ(DownloadEventModel eventModel) throws JSONException {
                                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                                if (!Intrinsics.areEqual(eventModel.getV3EventName(), "click_start")) {
                                    return;
                                }
                                try {
                                    eventModel.getV3EventParams().put("gamecp_is_real_download", false);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.nor11", "apclste", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }

                            @Override // X.C11YE
                            public void onClickStartRealDownloadEvent(DownloadEventModel eventModel) {
                                String strOptString2;
                                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                                JSONObject v3EventParams2 = eventModel.getV3EventParams();
                                if (v3EventParams2 != null) {
                                    strOptString2 = v3EventParams2.optString("unity_label");
                                } else {
                                    strOptString2 = null;
                                }
                                GameCPLogger.LIZ("GameCpDownloadEventSender", O.C("real start label ", strOptString2));
                                if (!Intrinsics.areEqual(strOptString2, "real_start_download_for_no_wifi")) {
                                    return;
                                }
                                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("click_start_real_download", eventModel.getV3EventParams(), "com.ss.android.ugc.aweme.ad.download.depend.NormalGameEvent", "com.ss.android.ugc.aweme.ad.download.depend.NormalGameEvent", "onClickStartRealDownloadEvent", "(Lcom/ss/android/download/api/model/DownloadEventModel;)V", "0");
                            }

                            @Override // X.C11YE
                            public final void LIZ(DownloadEventModel eventModel) throws JSONException {
                                Integer numValueOf;
                                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                                if (!Intrinsics.areEqual(eventModel.getV3EventName(), "download_failed")) {
                                    return;
                                }
                                JSONObject v3EventParams2 = eventModel.getV3EventParams();
                                if (v3EventParams2 != null) {
                                    numValueOf = Integer.valueOf(v3EventParams2.optInt("fail_status"));
                                } else {
                                    numValueOf = null;
                                }
                                GameCPLogger.LIZ("GameCpDownloadEventSender", "handleSendV3Event eventName:" + eventModel + ".v3EventName fail:" + numValueOf);
                                if (numValueOf != null && numValueOf.intValue() == 1013) {
                                    try {
                                        eventModel.getV3EventParams().put("gamecp_is_real_download", false);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.nor11", "apfai2ep", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    GameCPLogger.LIZ("GameCpDownloadEventSender", "download_fail 1013 新增字段:gamecp_is_real_download");
                                }
                            }
                        };
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("event1013 ");
                    sb2.append(c11ye);
                    GameCPLogger.LIZ("GameCpDownloadEventSender", StringBuilderCache.release(sb2));
                    if (i == 1) {
                        c11ye.LIZ(downloadEventModel);
                        return;
                    } else if (i == 2) {
                        c11ye.LIZIZ(downloadEventModel);
                        return;
                    } else {
                        if (i == 3) {
                            c11ye.onClickStartRealDownloadEvent(downloadEventModel);
                            return;
                        }
                        return;
                    }
                }
                GameCPLogger.LIZ("GameCpDownloadEventSender", " 开关屏蔽 return");
            }
        }).setDownloadUIFactory(new DownloadUIFactory() { // from class: X.11bG
            @Override // com.ss.android.download.api.config.DownloadUIFactory
            public final Notification buildNotification(NotificationCompat.Builder builder) {
                return builder.build();
            }

            @Override // com.ss.android.download.api.config.DownloadUIFactory
            public final Dialog showAlertDialog(final DownloadAlertDialogInfo downloadAlertDialogInfo) {
                this.LIZ.getClass();
                if (downloadAlertDialogInfo == null) {
                    return null;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(downloadAlertDialogInfo.mContext);
                builder.setTitle(downloadAlertDialogInfo.mTitle);
                builder.setMessage(downloadAlertDialogInfo.mMessage);
                builder.setPositiveButton(downloadAlertDialogInfo.mPositiveBtnText, new ACListenerS561S0100000_39(downloadAlertDialogInfo, 2));
                builder.setNegativeButton(downloadAlertDialogInfo.mNegativeBtnText, new ACListenerS561S0100000_39(downloadAlertDialogInfo, 3));
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.11bH
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = downloadAlertDialogInfo.mDialogStatusChangedListener;
                        if (onDialogStatusChangedListener != null) {
                            onDialogStatusChangedListener.onCancel(dialogInterface);
                        }
                    }
                });
                Drawable drawable = downloadAlertDialogInfo.mIcon;
                if (drawable != null) {
                    builder.setIcon(drawable);
                }
                AlertDialog alertDialogShow = builder.show();
                alertDialogShow.setCanceledOnTouchOutside(downloadAlertDialogInfo.mCancelableOnTouchOutside);
                return alertDialogShow;
            }

            @Override // com.ss.android.download.api.config.DownloadUIFactory
            public final void showToastWithDuration(int i, Context context2, DownloadModel downloadModel, String str, Drawable drawable, int i2) {
                DmtToast.makeNeutralToast(context2, str).show();
            }
        }).setDownloadNetworkFactory(new DownloadNetworkFactory() { // from class: X.0Hx8
            @Override // com.ss.android.download.api.config.DownloadNetworkFactory
            public final void execute(String str, String str2, Map<String, Object> map, IHttpCallback iHttpCallback) {
                try {
                    int iHashCode = str.hashCode();
                    if (iHashCode != 70454) {
                        if (iHashCode == 2461856 && str.equals("POST")) {
                            C461860Hx7.LIZJ(str2, map, iHttpCallback);
                            return;
                        }
                        return;
                    }
                    if (str.equals("GET")) {
                        C461860Hx7.LIZIZ(str2, map, iHttpCallback);
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ad.do.na.TTDownloaderFactory$12", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                    if (iHttpCallback != null) {
                        iHttpCallback.onError(th2);
                    }
                }
            }

            @Override // com.ss.android.download.api.config.DownloadNetworkFactory
            public final void postBody(String str, byte[] bArr, String str2, int i, IHttpCallback iHttpCallback) {
                try {
                    C461860Hx7.LIZ(str, bArr, str2, iHttpCallback);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.TTDownloaderFactory$12", "postBody", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }).setDownloadMonitorListener(this.LIZIZ.LIZLLL()).setDownloadTLogger(new DownloadTLogger() { // from class: X.11bX
            @Override // com.ss.android.download.api.config.DownloadTLogger
            public final void log(int i, String str, String str2, JSONObject jSONObject) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                this.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "null";
                }
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                String strRelease = StringBuilderCache.release(sb);
                if (CrashlyticsWrapper.isInit) {
                    if (i != 3) {
                        if (i != 6) {
                            CrashlyticsWrapper.log(2, str, strRelease);
                            return;
                        } else {
                            CrashlyticsWrapper.log(6, str, strRelease);
                            return;
                        }
                    }
                    CrashlyticsWrapper.log(3, str, strRelease);
                }
            }
        }).setDownloadSettings(new DownloadSettings() { // from class: X.11bi
            @Override // com.ss.android.download.api.config.DownloadSettings
            public final JSONObject get() {
                return this.LIZ.LIZJ();
            }
        }).setAppStatusChangeListener(new AppStatusChangeListener() { // from class: X.11be
            @Override // com.ss.android.download.api.config.AppStatusChangeListener
            public final boolean isAppInBackground() {
                C19575011bV c19575011bV = this.LIZ;
                InterfaceC19575811bd interfaceC19575811bd = c19575011bV.LIZIZ;
                if (interfaceC19575811bd != null && interfaceC19575811bd.isAppInBackground() != null) {
                    return c19575011bV.LIZIZ.isAppInBackground().booleanValue();
                }
                return false;
            }
        });
        InterfaceC19575811bd interfaceC19575811bd = this.LIZIZ;
        if (interfaceC19575811bd != null && interfaceC19575811bd.getAppInfo() != null) {
            appInfoBuild = this.LIZIZ.getAppInfo();
            IDownloadConfigDepend iDownloadConfigDepend = this.LIZJ;
            String userId = "";
            if (iDownloadConfigDepend == null) {
                deviceId = "";
            } else {
                deviceId = iDownloadConfigDepend.getDeviceId();
            }
            appInfoBuild.setDeviceId(deviceId);
            IDownloadConfigDepend iDownloadConfigDepend2 = this.LIZJ;
            if (iDownloadConfigDepend2 != null) {
                userId = iDownloadConfigDepend2.getUserId();
            }
            appInfoBuild.setUserId(userId);
        } else {
            appInfoBuild = new AppInfo.Builder().build();
        }
        DownloadConfigure appInfo = appStatusChangeListener.setAppInfo(appInfoBuild);
        InterfaceC19575811bd interfaceC19575811bd2 = this.LIZIZ;
        if (interfaceC19575811bd2 != null) {
            strLIZ = interfaceC19575811bd2.LIZ();
        } else {
            strLIZ = "com.ss.android.ugc.aweme.fileprovider";
        }
        DownloadConfigure downloaderMonitor = appInfo.setFileProviderAuthority(strLIZ).setDownloaderMonitor(new IDownloaderMonitor() { // from class: X.11bf
            @Override // com.ss.android.download.api.config.IDownloaderMonitor
            public final void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
                TerminalMonitor.monitorDuration(str, jSONObject, jSONObject2);
            }

            @Override // com.ss.android.download.api.config.IDownloaderMonitor
            public final void monitorStatusRate(String str, int i, JSONObject jSONObject) {
                TerminalMonitor.monitorStatusRate(str, i, jSONObject);
            }

            @Override // com.ss.android.download.api.config.IDownloaderMonitor
            public final void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                TerminalMonitor.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
            }
        });
        this.LIZIZ.LIZJ();
        DownloadConfigure downloadBusinessInterceptor = downloaderMonitor.setEncryptor(new IEncryptor() { // from class: X.0jeI
            @Override // com.ss.android.download.api.config.IEncryptor
            public final byte[] encrypt(byte[] bArr, int i) {
                return EncryptorUtil.LIZ(bArr, i);
            }
        }).setDownloadCertManager(new IDownloadCertManager() { // from class: X.11aq
            @Override // com.ss.android.download.api.config.IDownloadCertManager, com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor
            public final boolean intercept(AppTaskBuilder appTaskBuilder) {
                return C19570811ap.LIZ.intercept(appTaskBuilder);
            }

            @Override // com.ss.android.download.api.config.IDownloadCertManager
            public final Object getAdDownloadCert(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
                return TokenCert.with("bpea-TTDownloaderFactory_ad");
            }

            @Override // com.ss.android.download.api.config.IDownloadCertManager
            public final Object getCommonDownloadCert(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
                return TokenCert.with("bpea-TTDownloaderFactory_common");
            }

            @Override // com.ss.android.download.api.config.IDownloadCertManager
            public final Object getGameDownloadCert(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
                return TokenCert.with("bpea-TTDownloaderFactory_game");
            }
        }).setPackageChannelChecker(new IPackageChannelChecker() { // from class: X.11VW
            @Override // com.ss.android.download.api.config.IPackageChannelChecker
            public final boolean needHandle(final DownloadInfo downloadInfo) {
                C19575011bV c19575011bV = this.LIZ;
                Context context2 = context;
                c19575011bV.getClass();
                boolean z2 = false;
                if (downloadInfo == null || downloadInfo.getUrl() == null || !downloadInfo.getUrl().contains("append")) {
                    return false;
                }
                HumeSDK.setApkPathFetcher(new IApkPathFetcher() { // from class: X.11VX
                    @Override // com.bytedance.hume.readapk.IApkPathFetcher
                    public final String fetchApkPath(Context context3) {
                        return downloadInfo.getTargetFilePath();
                    }
                });
                String extra = HumeSDK.getExtra(context2);
                if (!TextUtils.isEmpty(extra)) {
                    try {
                        if (new JSONObject(extra.trim()).length() > 0) {
                            z2 = true;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.ttd", "paccha2ch", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                return !z2;
            }
        }).setDownloadTaskQueueHandleFactory(new DownloadTaskQueueHandleFactory() { // from class: X.11Mb
            @Override // com.ss.android.download.api.config.DownloadTaskQueueHandleFactory
            public final void handleDownloadTask(String str, JSONObject jSONObject) {
                if (GameCPManager.getGameCPService() != null && GameCPManager.getGameCPService().p() != null) {
                    GameCPManager.getGameCPService().p().handleDownloadTask(str, jSONObject);
                }
            }
        }).setDownloadProgressHandleFactory(new DownloadProgressHandleFactory() { // from class: X.11Mc
            @Override // com.ss.android.download.api.config.DownloadProgressHandleFactory
            public final int handleProgress(int i, long j) {
                if (GameCPManager.getGameCPService() != null && GameCPManager.getGameCPService().p() != null) {
                    return GameCPManager.getGameCPService().p().LJLLLL(i, j);
                }
                return i;
            }
        }).setDownloadUserEventLogger(new DownloadUserEventLogger() { // from class: X.11bc
            @Override // com.ss.android.download.api.config.DownloadUserEventLogger
            public final void onUserEvent(String str, JSONObject jSONObject) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory", "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory", "lambda$semisugar$onEventV3$0", "(Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
            }
        }).setDownloadBpeaCertFactory(new DownloadBpeaCertFactory() { // from class: X.11bs
            @Override // com.ss.android.download.api.config.DownloadBpeaCertFactory
            public final void startActivityByBpea(Context context2, Intent intent, int i) {
                TokenCert tokenCert;
                if (i != 2) {
                    if (i != 3) {
                        tokenCert = new TokenCert("bpea-ad_download_applink");
                    } else {
                        tokenCert = new TokenCert("bpea-ad_download_amplans");
                    }
                } else {
                    tokenCert = new TokenCert("bpea-ad_download_market");
                }
                AppJumpEntry.startActivity(context2, intent, tokenCert);
            }
        }).setDownloadPushFactory(new DownloadPushFactory() { // from class: X.11bR
            @Override // com.ss.android.download.api.config.DownloadPushFactory
            public final boolean pushMarketDownloadRetainMessage(DownloadModel downloadModel) {
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(downloadModel.getPackageName());
                sb.append(" 商店直投场景,展示非主观未安装完成push");
                DmtToast.makeNeutralToast(context2, StringBuilderCache.release(sb)).show();
                AppDownloadServiceDelegate.LJIIL().LIZJ(downloadModel, 7);
                return true;
            }

            @Override // com.ss.android.download.api.config.DownloadPushFactory
            public final boolean pushNonSubjectiveUnInstalledMessage(DownloadModel downloadModel) {
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(downloadModel.getPackageName());
                sb.append(" 展示非主观未安装完成push");
                DmtToast.makeNeutralToast(context2, StringBuilderCache.release(sb)).show();
                AppDownloadServiceDelegate.LJIIL().LIZJ(downloadModel, 4);
                return true;
            }

            @Override // com.ss.android.download.api.config.DownloadPushFactory
            public final boolean pushNonSubjectiveUnfinishedMessage(DownloadModel downloadModel) {
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(downloadModel.getPackageName());
                sb.append(" 展示非主观未下载完成push");
                DmtToast.makeNeutralToast(context2, StringBuilderCache.release(sb)).show();
                AppDownloadServiceDelegate.LJIIL().LIZJ(downloadModel, 3);
                return true;
            }

            @Override // com.ss.android.download.api.config.DownloadPushFactory
            public final boolean pushUnInstalledMessage(DownloadModel downloadModel) {
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(downloadModel.getPackageName());
                sb.append(" 展示未安装完成push");
                DmtToast.makeNeutralToast(context2, StringBuilderCache.release(sb)).show();
                AppDownloadServiceDelegate.LJIIL().LIZJ(downloadModel, 2);
                return true;
            }

            @Override // com.ss.android.download.api.config.DownloadPushFactory
            public final boolean pushUnfinishedMessage(DownloadModel downloadModel) {
                Context context2 = context;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(downloadModel.getPackageName());
                sb.append(" 展示未下载完成push");
                DmtToast.makeNeutralToast(context2, StringBuilderCache.release(sb)).show();
                AppDownloadServiceDelegate.LJIIL().LIZJ(downloadModel, 1);
                return true;
            }

            @Override // com.ss.android.download.api.config.DownloadPushFactory
            public final boolean pushOrderDownloadRetainMessage(DownloadModel downloadModel, int i) {
                AppDownloadServiceDelegate.LJIIL().LIZJ(downloadModel, 5);
                return true;
            }
        }).setDownloadLoggerListener(new DownloadLoggerListener(context) { // from class: X.11bg
            @Override // com.ss.android.download.api.config.DownloadLoggerListener
            public final void logD(String str) {
                ((ILocalTestService) ServiceManager.get().getService(ILocalTestService.class)).LIZIZ();
            }

            @Override // com.ss.android.download.api.config.DownloadLoggerListener
            public final void logE(String str) {
                ((ILocalTestService) ServiceManager.get().getService(ILocalTestService.class)).LIZIZ();
            }
        }).setDownloadActionFactory(new IAdDownloadActionProvider() { // from class: X.11bq
            @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
            public final void onDelayCheckOpenAppState(Context context2, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig, String str, String str2) {
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
            public final void onItemStart(Context context2, DownloadModel downloadModel, DownloadController downloadController) {
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
            public final boolean openUrl(Context context2, String str) {
                InterfaceC19575811bd interfaceC19575811bd3 = this.LIZ.LIZIZ;
                if (interfaceC19575811bd3 != null) {
                    return interfaceC19575811bd3.LIZIZ(context2, str).booleanValue();
                }
                return false;
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
            public final void onJumpManagementPage(Context context2, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1554290qRM c1554290qRM = new C1554290qRM();
                c1554290qRM.LIZ = context2;
                c1554290qRM.LJIIIZ = (String) DownloadManagementConfig.LIZ.getValue();
                c1554290qRM.LIZJ = true;
                c1554290qRM.LJ = true;
                iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
            public final void onItemClick(Context context2, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
                boolean z2;
                String webUrl;
                String webTitle;
                int downloadMode;
                try {
                    int linkMode = 0;
                    if (downloadModel.getDeepLink() != null && downloadModel.getDeepLink().isJumpToDetailPage() && !TextUtils.isEmpty(downloadModel.getDeepLink().getWebTitle()) && "应用详情页".equals(downloadModel.getDeepLink().getWebTitle())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
                    String openUrl = null;
                    if (downloadModel.getDeepLink() != null) {
                        webUrl = downloadModel.getDeepLink().getWebUrl();
                    } else {
                        webUrl = null;
                    }
                    if (downloadModel.getDeepLink() != null) {
                        webTitle = downloadModel.getDeepLink().getWebTitle();
                    } else {
                        webTitle = null;
                    }
                    long id = downloadModel.getId();
                    String logExtra = downloadModel.getLogExtra();
                    String downloadUrl = downloadModel.getDownloadUrl();
                    String packageName = downloadModel.getPackageName();
                    if (downloadController != null) {
                        downloadMode = downloadController.getDownloadMode();
                    } else {
                        downloadMode = 4;
                    }
                    if (downloadController != null) {
                        linkMode = downloadController.getLinkMode();
                    }
                    if (downloadModel.getDeepLink() != null) {
                        openUrl = downloadModel.getDeepLink().getOpenUrl();
                    }
                    downloadDepend.LIZ(context2, webUrl, webTitle, id, logExtra, downloadUrl, packageName, downloadMode, linkMode, openUrl, z2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.TTDownloaderFactory$7", "oitcl", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadActionProvider
            public final void onOpenApp(Context context2, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig, String str, String str2) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                if (downloadModel != null) {
                    try {
                        jSONObject.put(Constants.PACKAGE_NAME, downloadModel.getPackageName());
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.TTDownloaderFactory$7", "onOpenApp", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                C787810Uoa.LIZLLL(-1, ConvertPageType.OTHER_APP_PAGE, jSONObject);
                C787810Uoa.LIZIZ(-1);
            }
        }).setDownloadEventModelFactory(new DownloadEventModelFactory() { // from class: X.11aN
            @Override // com.ss.android.download.api.config.DownloadEventModelFactory
            public final String getReferForSdk(DownloadEventConfig downloadEventConfig) {
                Object extraEventObject = downloadEventConfig.getExtraEventObject();
                if (extraEventObject != null) {
                    if (extraEventObject instanceof C19568111aO) {
                        C19568111aO c19568111aO = (C19568111aO) extraEventObject;
                        if (!TextUtils.isEmpty(c19568111aO.LIZIZ)) {
                            return c19568111aO.LIZIZ;
                        }
                        JSONObject jSONObject = c19568111aO.LIZJ;
                        if (jSONObject != null) {
                            return jSONObject.optString("refer");
                        }
                        return null;
                    }
                    if (extraEventObject instanceof C19557211Wt) {
                        C19557211Wt c19557211Wt = (C19557211Wt) extraEventObject;
                        if (!TextUtils.isEmpty(c19557211Wt.LIZ)) {
                            return c19557211Wt.LIZ;
                        }
                        JSONObject jSONObject2 = c19557211Wt.LIZIZ;
                        if (jSONObject2 != null) {
                            return jSONObject2.optString("refer");
                        }
                        return null;
                    }
                    return null;
                }
                return null;
            }
        }).setDownloadCheckerFactory(new IAdDownloadCheckerProvider() { // from class: X.11bW
            @Override // com.ss.android.download.api.runtime.IAdDownloadCheckerProvider
            public final boolean installInterceptChecker(boolean z2) {
                return false;
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadCheckerProvider
            public final boolean isOpenUpgradeChecker() {
                return true;
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadCheckerProvider
            public final boolean packageChannelNeedHandleChecker(DownloadInfo downloadInfo) {
                return false;
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadCheckerProvider
            public final boolean checkBasicMode() {
                if (!ComplianceBusinessServiceImpl.LIZ().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.download.api.runtime.IAdDownloadCheckerProvider
            public final boolean isAppBackground() {
                C19575011bV c19575011bV = this.LIZ;
                InterfaceC19575811bd interfaceC19575811bd3 = c19575011bV.LIZIZ;
                if (interfaceC19575811bd3 != null && interfaceC19575811bd3.isAppInBackground() != null) {
                    return c19575011bV.LIZIZ.isAppInBackground().booleanValue();
                }
                return false;
            }
        }).setDownloadBusinessInterceptor(new DownloadBusinessInterceptor() { // from class: X.11SN
            @Override // com.ss.android.download.api.config.DownloadBusinessInterceptor
            public final void onInitFinish() {
                IGameCenterService iGameCenterServiceLIZIZ;
                if (this.LIZ.LIZJ().optInt("enable_game_union_init_listener", 1) == 1 && (iGameCenterServiceLIZIZ = GameCenterServiceImpl.LIZIZ()) != null) {
                    iGameCenterServiceLIZIZ.onDownloadSdkInitFinish();
                }
            }

            @Override // com.ss.android.download.api.config.DownloadBusinessInterceptor
            public final void beforeSendAdEvent(DownloadEventModel downloadEventModel) {
                C11SO c11so = this.LIZ.LIZ;
                if (c11so != null) {
                    c11so.beforeSendAdEvent(downloadEventModel);
                }
            }

            @Override // com.ss.android.download.api.config.DownloadBusinessInterceptor
            public void onSendAdEvent(DownloadEventModel downloadEventModel) {
                C11SO c11so = this.LIZ.LIZ;
                if (c11so != null) {
                    c11so.LIZJ(downloadEventModel);
                }
            }

            @Override // com.ss.android.download.api.config.DownloadBusinessInterceptor
            public final boolean checkInterceptAdEvent(DownloadEventModel downloadEventModel) {
                if (downloadEventModel.isAd() && "click".equals(downloadEventModel.getLabel())) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.download.api.config.DownloadBusinessInterceptor
            public final void onBeforeAppLink(AppLinkCallbackModel appLinkCallbackModel) throws JSONException {
                if (GameCPManager.getGameCPService() != null && GameCPManager.getGameCPService().p() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("deeplink_schema", appLinkCallbackModel.getDeeplinkScheme());
                        jSONObject.put(Constants.PACKAGE_NAME, appLinkCallbackModel.getPackageName());
                        jSONObject.put("applink_scene", appLinkCallbackModel.getAppLinkScene());
                        GameCPManager.getGameCPService().p().LLIFFJFJJ(jSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.TTDownloaderFactory$10", "onBeforeAppLink", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
        Logger.registerLogReport(new Logger.ILogReport() { // from class: X.11bb
            @Override // com.ss.android.socialbase.downloader.logger.Logger.ILogReport
            public final void monitorEvent(String str, String str2) {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(str, str2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_sdk_report", jSONObject, "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory", "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory$2", "monitorEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ad.do.na.TTDownloaderFactory$2", "moe", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        });
        GameDownloadService.LIZ().LJII(context);
        int iOptInt = LIZJ().optInt("download_exp_switch_temp", 0);
        DownloaderBuilder downloaderBuilder = new DownloaderBuilder(context);
        downloaderBuilder.downloadSetting(new IDownloadSettings() { // from class: X.11bh
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadSettings
            public final JSONObject get() {
                return this.LIZ.LIZJ();
            }
        });
        downloaderBuilder.addDownloadCompleteHandler(new InsertAppendHandler());
        IDownloadConfigDepend iDownloadConfigDepend3 = this.LIZJ;
        if (iDownloadConfigDepend3 != null) {
            tTNetDownloadHttpService = iDownloadConfigDepend3.getTTNetDownloadHttpService();
        }
        downloaderBuilder.httpService(tTNetDownloadHttpService);
        IDownloadConfigDepend iDownloadConfigDepend4 = this.LIZJ;
        if (iDownloadConfigDepend4 != null) {
            c12jd = iDownloadConfigDepend4.getTTNetHandler();
        } else {
            c12jd = new C12JD();
        }
        downloaderBuilder.ttNetHandler(c12jd);
        downloaderBuilder.downloadExpSwitch(iOptInt);
        downloaderBuilder.downloadMonitorListener(new IDownloadMonitorListener() { // from class: X.0iFe
            @Override // com.ss.android.socialbase.downloader.monitor.IDownloadMonitorListener
            public final void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
                C19584611d3.LIZ().monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
            }
        });
        if (LIZJ().optInt("enable_thread_opt") == 1) {
            JSONObject jSONObjectLIZJ = LIZJ();
            int iOptInt2 = jSONObjectLIZJ.optInt("cpu_thread_count", -1);
            int iOptInt3 = jSONObjectLIZJ.optInt("io_thread_count", -1);
            int iOptInt4 = jSONObjectLIZJ.optInt("mix_default_thread_count", -1);
            int iOptInt5 = jSONObjectLIZJ.optInt("mix_frequent_thread_count", -1);
            int iOptInt6 = jSONObjectLIZJ.optInt("mix_apk_thread_count", 4);
            int iOptInt7 = jSONObjectLIZJ.optInt("db_thread_count", -1);
            int iOptInt8 = jSONObjectLIZJ.optInt("chunk_thread_count", -1);
            if (jSONObjectLIZJ.optInt("use_default_okhttp_executor", 0) == 1) {
                z = true;
            } else {
                z = false;
            }
            downloaderBuilder.cpuThreadExecutor(LIZ(iOptInt2, "cpu", ThreadPoolHelper.getDefaultExecutor()));
            downloaderBuilder.ioThreadExecutor(LIZ(iOptInt3, "io", ThreadPoolHelper.getIOExecutor()));
            downloaderBuilder.mixDefaultDownloadExecutor(LIZ(iOptInt4, "mix-default", ThreadPoolHelper.getIOExecutor()));
            downloaderBuilder.mixFrequentDownloadExecutor(LIZ(iOptInt5, "mix-frequent", ThreadPoolHelper.getIOExecutor()));
            downloaderBuilder.mixApkDownloadExecutor(LIZ(iOptInt6, "mix-apk", ThreadPoolHelper.getIOExecutor()));
            downloaderBuilder.dbThreadExecutor(LIZ(iOptInt7, "db", ThreadPoolHelper.getIOExecutor()));
            downloaderBuilder.chunkThreadExecutor(LIZ(iOptInt8, "chunk", ThreadPoolHelper.getIOExecutor()));
            if (!z) {
                downloaderBuilder.okHttpDispatcherExecutor(ThreadPoolHelper.getIOExecutor());
            }
        }
        if (LIZJ().optInt("enable_game_union_custom_executor", 0) == 1) {
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors() + 1;
            int iOptInt9 = LIZJ().optInt("max_concurrency_thread_count", iAvailableProcessors);
            if (iOptInt9 <= 0) {
                iOptInt9 = iAvailableProcessors;
            }
            if (iOptInt9 != iAvailableProcessors && LIZJ().optInt("enable_download_task_queue", 0) == 1) {
                iOptInt9++;
            }
            downloaderBuilder.customThreadExecutor(LIZ(iOptInt9, "gamecp", ThreadPoolHelper.getIOExecutor()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("设置联运私有线程池 gameCpThreadCount: ");
            sb.append(iOptInt9);
            GameCPLogger.LIZJ("customThreadExecutor", StringBuilderCache.release(sb));
        }
        downloadBusinessInterceptor.initDownloader(downloaderBuilder);
        downloadBusinessInterceptor.configEnd();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init end, lru_download_info_cache_enable : ");
        sb2.append(LIZJ().optInt("lru_download_info_cache_enable"));
        AdALogHelper.LIZJ("TTDownloaderFactory", StringBuilderCache.release(sb2));
        if (LIZJ().optInt("anr_reverse_experiment_open", 0) == 1) {
            DownloadReverseExperimentInterface downloadReverseExperimentInterface = TTDownloader.inst(context).getDownloadReverseExperimentInterface();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("check_install_canceled_enable", Integer.valueOf(C1275480jBf.LIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.ttd", "gdowrevexp5", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            downloadReverseExperimentInterface.setReverseExperimentValue(jSONObject);
        }
        if (((Boolean) DownloadLogExp.LIZ.getValue()).booleanValue()) {
            Logger.setLogLevel(2);
        }
        AntiHijackUtils.tryHookAms();
        if (AppFloatingWindowInterceptor.getDownloadInstallFeatureCallback() == null) {
            AppFloatingWindowInterceptor.setDownloadInstallFeatureCallback(new IDownloadInstallFeatureCallback() { // from class: X.11RT
                @Override // com.ss.android.downloadlib.install.IDownloadInstallFeatureCallback
                public final void onAfterIntercept(boolean z2) {
                }

                @Override // com.ss.android.downloadlib.install.IDownloadInstallFeatureCallback
                public final void onBeforeIntercept(DownloadShortInfo downloadShortInfo, final IBeforeInterceptCallback iBeforeInterceptCallback) {
                    if (GameCPManager.getGameCPService() != null) {
                        IGameCPService gameCPService = GameCPManager.getGameCPService();
                        JSONObject jSONObject2 = downloadShortInfo.extra;
                        String str = downloadShortInfo.fileName;
                        String str2 = downloadShortInfo.downloadUrl;
                        Objects.requireNonNull(iBeforeInterceptCallback);
                        gameCPService.handleACRestore(jSONObject2, str, str2, new IAirCompressInterceptCallback() { // from class: X.11RU
                            @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback
                            public final void onNext() {
                                iBeforeInterceptCallback.onDenied();
                            }
                        });
                    }
                }
            });
        }
        if (!ComplianceBusinessServiceImpl.LIZ().isGuestMode() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            SchemeListHelper.inst().start();
        } else {
            EventBusWrapper.register(this);
        }
        Downloader.getInstance(context).setDownloadPluginDegradeListener(new IDownloadPluginDegradeListener() { // from class: X.11ba
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadPluginDegradeListener
            public final void onDegrade(String str) {
                this.LIZ.getClass();
                try {
                    TrackerAttributionWrapper.LJ("plugin_download_degrade_event", "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory", "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory", "reportDownloadPluginDegrade", "(Ljava/lang/String;)V", "0", new JSONObject().put("timeout", IPluginExperiment.CC.getInstance().LJFF()).put("errorMsg", str));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.do.na.ttd", "reportDownloadPluginDegrade", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                IPluginExperiment.CC.getInstance().LJIIIIZZ();
            }
        });
        if (((Boolean) InitDownloadMonitorTeaListener.LIZ.getValue()).booleanValue() && context != null) {
            Downloader.getInstance(context).setDownloadMonitorTeaListener(new IDownloadMonitorTeaListener() { // from class: X.11bZ
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadMonitorTeaListener
                public final void monitorEvent(String str, JSONObject jSONObject2) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject2, "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory", "com.ss.android.ugc.aweme.ad.download.na.TTDownloaderFactory$16", "monitorEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }
            });
        }
        AdALogHelper.LIZJ("TTDownloaderFactory", "init end");
    }

    public static ExecutorService LIZ(int i, String str, ExecutorService executorService) {
        ExecutorService executorService2 = executorService;
        if (i > 0) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DownloadThreadPool-");
            sb.append(str);
            sb.append("-fixed");
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i, 15L, timeUnit, linkedBlockingQueue, new DefaultThreadFactory(StringBuilderCache.release(sb), true));
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                return transmitThreadPoolExecutor;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.na.ttd", "cexe2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                executorService2 = transmitThreadPoolExecutor;
            }
        }
        return executorService2;
    }

    public final void LIZLLL(Context context, DownloadConfigDepend downloadConfigDepend, C19570211aj c19570211aj, C19567911aM c19567911aM) {
        if (!LJ) {
            synchronized (C19575011bV.class) {
                if (!LJ) {
                    this.LIZJ = downloadConfigDepend;
                    this.LIZIZ = c19570211aj;
                    this.LIZ = c19567911aM;
                    LIZIZ(context);
                    LJ = true;
                }
            }
        }
    }
}
