package X;

import Y.ACallableS16S1300000_31;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import bolts.Task;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.monitor.RLReportInfo;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529860pnx {
    public static final SharedPreferences LIZ;
    public static final List<String> LIZIZ;
    public static final String LIZJ;

    static {
        SharedPreferences sharedPreferences;
        Context applicationContext;
        Application application = ResourceLoader.INSTANCE.getApplication();
        if (application != null && (applicationContext = application.getApplicationContext()) != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "resourceloader_sp", 0);
        } else {
            sharedPreferences = null;
        }
        LIZ = sharedPreferences;
        ArrayList arrayList = new ArrayList();
        arrayList.add("fe_lynx_group");
        arrayList.add("fe_app_lynx");
        arrayList.add("fe_lynx_knowledge");
        LIZIZ = arrayList;
        LIZJ = "geckoResourceFirstLoad: ";
    }

    public static boolean LIZ(TaskConfig taskConfig) {
        boolean zLJII;
        MonitorSettingsConfig monitorSettingsConfig;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (monitorSettingsConfig = (MonitorSettingsConfig) iBulletSettingsService.obtainSettings(MonitorSettingsConfig.class)) != null) {
            zLJII = monitorSettingsConfig.LJII();
        } else {
            zLJII = false;
        }
        if (taskConfig.getEngineViewHash() == null || taskConfig.getEngineUrl() == null || !zLJII) {
            return false;
        }
        return true;
    }

    public static void LIZJ(JSONObject jSONObject, ResourceInfo resourceInfo) throws JSONException {
        if (((ArrayList) LIZIZ).contains(resourceInfo.getChannel())) {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences == null) {
                RLLogger.INSTANCE.getClass();
                RLLogger.LIZIZ("sp is null");
                return;
            }
            if (!sharedPreferences.getBoolean(resourceInfo.getChannel(), false)) {
                sharedPreferences.edit().putBoolean(resourceInfo.getChannel(), true).apply();
                jSONObject.put("res_first_try_fetch", ProfileManager.VERSION);
                RLLogger rLLogger = RLLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZJ);
                sb.append("first load！");
                String strRelease = StringBuilderCache.release(sb);
                rLLogger.getClass();
                RLLogger.LIZ(strRelease);
                return;
            }
            jSONObject.put("res_first_try_fetch", "0");
            RLLogger rLLogger2 = RLLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZJ);
            sb2.append("loaded！");
            String strRelease2 = StringBuilderCache.release(sb2);
            rLLogger2.getClass();
            RLLogger.LIZ(strRelease2);
        }
    }

    public static void LJ(final ResourceLoaderConfig config, final ResourceInfo resInfo, final TaskConfig taskConfig, final long j) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Task.callInBackground(new Callable() { // from class: X.0pnz
            /* JADX WARN: Removed duplicated region for block: B:40:0x0105  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 738
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1529880pnz.call():java.lang.Object");
            }
        });
    }

    public static void LIZIZ(final ResourceInfo resInfo, final ResourceLoaderConfig config, final TaskConfig taskConfig, final String errorMessage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        Task.callInBackground(new Callable() { // from class: X.0pny
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                boolean z;
                String strLIZIZ;
                Object obj;
                C1529900po1.LIZIZ(resInfo, taskConfig);
                if (resInfo.getStatisic()) {
                    InterfaceC1529930po4 commonService = config.getCommonService();
                    TaskConfig taskConfig2 = taskConfig;
                    RLReportInfo rLReportInfo = new RLReportInfo("bdx_resourceloader_fetch");
                    TaskConfig taskConfig3 = taskConfig;
                    ResourceInfo resourceInfo = resInfo;
                    ResourceLoaderConfig resourceLoaderConfig = config;
                    String str = errorMessage;
                    long j = jElapsedRealtime;
                    if (taskConfig3.getCdnUrl().length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str2 = "";
                    if (z) {
                        strLIZIZ = taskConfig3.getCdnUrl();
                    } else {
                        ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
                        Uri srcUri = resourceInfo.getSrcUri();
                        resourceLoaderUtils.getClass();
                        strLIZIZ = ResourceLoaderUtils.LIZIZ(srcUri);
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                    }
                    if (strLIZIZ.length() == 0) {
                        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                        Uri srcUri2 = resourceInfo.getSrcUri();
                        loaderUtil.getClass();
                        strLIZIZ = LoaderUtil.LIZLLL(srcUri2);
                    }
                    rLReportInfo.LIZIZ = strLIZIZ;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("res_url", strLIZIZ);
                    jSONObject.put("res_state", "fail");
                    jSONObject.put("res_message", str);
                    jSONObject.put("preload_fail_message", resourceInfo.getPreloadFailMessage());
                    jSONObject.put("gecko_fail_message", resourceInfo.getGeckoFailMessage());
                    jSONObject.put("buildIn_fail_message", resourceInfo.getBuldinFailedMessage());
                    jSONObject.put("cdn_failed_message", resourceInfo.getCdnFailedMessage());
                    String resTag = taskConfig3.getResTag();
                    if (Intrinsics.areEqual(resTag, "template")) {
                        jSONObject.put("res_tag", "template");
                    } else if (Intrinsics.areEqual(resTag, "web")) {
                        jSONObject.put("res_tag", "web");
                    } else {
                        jSONObject.put("res_tag", "sub_resource");
                    }
                    boolean zIsPreload = taskConfig3.isPreload();
                    String str3 = ProfileManager.VERSION;
                    if (!zIsPreload) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    jSONObject.put("preload", obj);
                    if (!taskConfig3.getPreloadHighPriority()) {
                        str3 = "0";
                    }
                    jSONObject.put("preload_high_priority", str3);
                    rLReportInfo.LIZLLL = jSONObject;
                    C1529860pnx.LIZJ(jSONObject, resourceInfo);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("res_duration", j - resourceInfo.getStartLoadTime());
                    rLReportInfo.LIZ(jSONObject2);
                    String string = resourceInfo.getSrcUri().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "resInfo.srcUri.toString()");
                    rLReportInfo.LJ = Boolean.valueOf(C1529900po1.LIZ(string, resourceLoaderConfig));
                    commonService.LIZ(taskConfig2, rLReportInfo);
                    if (C1529860pnx.LIZ(taskConfig)) {
                        IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
                        String engineViewHash = taskConfig.getEngineViewHash();
                        if (engineViewHash == null) {
                            engineViewHash = "";
                        }
                        String engineUrl = taskConfig.getEngineUrl();
                        if (engineUrl != null) {
                            str2 = engineUrl;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        LoaderUtil loaderUtil2 = LoaderUtil.INSTANCE;
                        Uri uri = Uri.parse(strLIZIZ);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(resourceUrl)");
                        loaderUtil2.getClass();
                        linkedHashMap.put("res_format_src", LoaderUtil.LIZLLL(uri));
                        Intrinsics.checkNotNull(strLIZIZ, "null cannot be cast to non-null type kotlin.String");
                        linkedHashMap.put("res_full_src", strLIZIZ);
                        linkedHashMap.put("request_method", "GET");
                        webViewMonitorHelper.LIZ("anniex_ssp_res_loader_info", engineViewHash, str2, linkedHashMap);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(ResourceInfo resInfo, ResourceLoaderConfig config, TaskConfig taskConfig, String status) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        Intrinsics.checkNotNullParameter(status, "status");
        Task.callInBackground(new ACallableS16S1300000_31(resInfo, config, taskConfig, status, 5));
    }
}
