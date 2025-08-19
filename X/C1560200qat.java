package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GkFSUtils;
import com.bytedance.geckox.IGeckoGlobalInit;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.policy.probe.ProbeInterceptor;
import com.bytedance.gkfs.GeckoFileSystem;
import com.bytedance.iesgurd.model.Common;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560200qat {
    public static GeckoGlobalConfig LJFF;
    public static long LJII;
    public static C1560800qbr LJIIIIZZ;
    public static final C1560200qat LJIIIZ = new C1560200qat();
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final Map<String, String> LIZLLL = new ConcurrentHashMap();
    public static final Common LJ = new Common();
    public static boolean LJI = true;

    public static Context LIZIZ() {
        GeckoGlobalConfig geckoGlobalConfig = LJFF;
        if (geckoGlobalConfig != null) {
            return geckoGlobalConfig.getContext();
        }
        return null;
    }

    public static void LIZLLL() {
        C1560800qbr c1560800qbr = LJIIIIZZ;
        if (c1560800qbr != null) {
            GeckoLogger.LIZ("gecko update resume");
            c1560800qbr.LIZ.set(false);
            synchronized (c1560800qbr.LIZIZ) {
                c1560800qbr.LIZIZ.notifyAll();
            }
        }
    }

    public final synchronized void LIZ() {
        GeckoGlobalConfig geckoGlobalConfig;
        if (LIZJ.get()) {
            return;
        }
        IGeckoGlobalInit iGeckoGlobalInit = (IGeckoGlobalInit) ServiceManager.get().getServiceForReal(IGeckoGlobalInit.class);
        if (iGeckoGlobalInit != null && (geckoGlobalConfig = iGeckoGlobalInit.getGeckoGlobalConfig()) != null) {
            LIZJ(geckoGlobalConfig);
        }
    }

    public static void LIZJ(final GeckoGlobalConfig geckoGlobalConfig) {
        int i;
        AtomicBoolean atomicBoolean = LIZJ;
        if (atomicBoolean.get()) {
            return;
        }
        GeckoLogger.LIZ("GeckoGlobalManager init");
        LJFF = geckoGlobalConfig;
        Context context = geckoGlobalConfig.getContext();
        atomicBoolean.set(true);
        LJII = System.currentTimeMillis();
        C1560780qbp c1560780qbp = C1560830qbu.LIZ;
        C1530920ppf c1530920ppf = C1530910ppe.LIZ;
        c1530920ppf.getClass();
        final GeckoGlobalConfig.IMonitorConfig monitorConfig = geckoGlobalConfig.getMonitorConfig();
        boolean z = false;
        if (monitorConfig != null && c1530920ppf.LIZIZ.compareAndSet(false, true)) {
            if (monitorConfig.isOversea()) {
                i = 3261;
            } else {
                i = 3262;
            }
            String strValueOf = String.valueOf(i);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("device_id", geckoGlobalConfig.getDeviceId());
                jSONObject.put("host_aid", geckoGlobalConfig.getAppId());
                jSONObject.put("sdk_version", "5.2.10.1-bugfix");
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, geckoGlobalConfig.getAppVersion());
                String channel = monitorConfig.getChannel();
                if (!TextUtils.isEmpty(channel)) {
                    jSONObject.put("channel", channel);
                }
                String updateVersionCode = monitorConfig.getUpdateVersionCode();
                if (!TextUtils.isEmpty(updateVersionCode)) {
                    jSONObject.put("update_version_code", updateVersionCode);
                }
                String packageId = monitorConfig.getPackageId();
                if (!TextUtils.isEmpty(packageId)) {
                    jSONObject.put(Constants.PACKAGE_NAME, packageId);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(monitorConfig.getMonitorHost());
                sb.append("/monitor/collect/");
                SDKMonitorUtils.setDefaultReportUrl(strValueOf, Collections.singletonList(StringBuilderCache.release(sb)));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(monitorConfig.getMonitorHost());
                sb2.append("/monitor/appmonitor/v2/settings");
                SDKMonitorUtils.setConfigUrl(strValueOf, Collections.singletonList(StringBuilderCache.release(sb2)));
                SDKMonitorUtils.initMonitor(context.getApplicationContext(), strValueOf, jSONObject, new SDKMonitor.IGetExtendParams() { // from class: X.0qav
                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public final String getSessionId() {
                        return null;
                    }

                    @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                    public final Map<String, String> getCommonParams() {
                        String str;
                        Map<String, String> commonParams = monitorConfig.getCommonParams();
                        if (commonParams == null) {
                            commonParams = new HashMap<>();
                        }
                        if (monitorConfig.isOversea()) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        commonParams.put("oversea", str);
                        commonParams.put("host_aid", String.valueOf(geckoGlobalConfig.getAppId()));
                        return commonParams;
                    }
                });
                c1530920ppf.LIZ = SDKMonitorUtils.getInstance(strValueOf);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.gec5.sta4.mon.MonitorManager", "in", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("monitor init failed:");
                sb3.append(e.getMessage());
                GeckoLogger.LIZ(StringBuilderCache.release(sb3));
            }
        }
        LJIIIIZZ = new C1560800qbr();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        AppSettingsManager.IGeckoAppSettings geckoAppSettings = appSettingsManagerInst.getGeckoAppSettings();
        if (geckoAppSettings != null && geckoAppSettings.LJFF()) {
            z = true;
        }
        if (!z) {
            C1560290qb2.LIZIZ("registerProbeListener_error", "", null);
            GeckoLogger.LIZ("[gecko probe] disabled");
        } else {
            C1560290qb2.LIZIZ = context;
            C1560290qb2.LIZJ = geckoGlobalConfig;
            C1560290qb2.LIZ = C1560840qbv.LIZ.LIZ(context, "tlb_probe", null);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[gecko probe] request interceptor registered,old probe:");
            sb4.append(C1560290qb2.LIZ);
            GeckoLogger.LIZ(StringBuilderCache.release(sb4));
            RetrofitUtils.addInterceptor(new ProbeInterceptor());
        }
        if (GkFSUtils.LIZJ()) {
            GeckoFileSystem.LIZIZ(context);
        }
        C1557550qWc.LIZIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "gecko_offline_res_x");
        File file = C1557550qWc.LIZIZ;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileRoot");
        }
        C1557550qWc.LIZJ = new File(file, "pending_delete");
        C1557550qWc.LIZ = true;
        LJ.init(geckoGlobalConfig);
        GeckoLogger.LIZ("GeckoGlobalManager init finish");
    }
}
