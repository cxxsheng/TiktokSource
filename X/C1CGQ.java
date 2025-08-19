package X;

import Y.ACallableS433S0100000_47;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import bolts.Task;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.aweme.storage.CompatJobService;
import com.aweme.storage.JobService;
import com.aweme.storage.StorageCleanTaskIntervalTimeEnable;
import com.aweme.storage.StorageCleanTaskIntervalTimeManager;
import com.aweme.storage.autoclean.CommonExpireAutoCleanV2;
import com.aweme.storage.autoclean.DiskUsageReportStorageIntervalOpt;
import com.aweme.storage.autoclean.DownloaderCleanOpt;
import com.aweme.storage.autoclean.PluginAutoCleanService;
import com.aweme.storage.disk.DiskTraceABConfig;
import com.aweme.storage.experiments.BackgroundClearStorageExperiment;
import com.aweme.storage.experiments.CleanByAvailableStorageAB;
import com.aweme.storage.experiments.CleanByAvailableStorageClientAB;
import com.aweme.storage.experiments.PluginAutoCleanExp;
import com.aweme.storage.experiments.StorageAbConfig;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.ugc.disktracing.DiskMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.services.apm.api.IFileUploadCallback;
import com.example.ug.explore.api.IDiskCacheService;
import com.google.gson.JsonSyntaxException;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.socialbase.downloader.depend.IDirectoryCleanerListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hamlet.api.IHamletService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerLevel;
import com.ss.android.ugc.aweme.miniapp_api.services.CleanTriggerType;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.ExCacheDir;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CGQ, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CGQ {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static C409610Fv2 LIZJ;
    public static C1CGT LIZLLL;
    public static InterfaceC1892060zE9 LJ;
    public static volatile boolean LJFF;
    public static long LJI;

    public static long LJIIIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-35221806);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static boolean LIZ() {
        C1CGT c1cgt;
        Lazy lazy = BackgroundClearStorageExperiment.LIZ;
        if (((Boolean) BackgroundClearStorageExperiment.LIZ.getValue()).booleanValue() && (c1cgt = LIZLLL) != null && !c1cgt.LIZIZ()) {
            LIZ = false;
            return true;
        }
        return false;
    }

    public static JSONObject LIZJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, String> entry : ApmContext.getQueryParamsMap().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "bucomp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public static void LJIIIIZZ() {
        try {
            if (ServiceManagerExt.getOrNull(ILiveService.class) != null) {
                ((ILiveService) ServiceManagerExt.getOrNull(ILiveService.class)).clearMarkResource();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "clegimarres2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static long LJIIJ() {
        long j = LJI;
        if (j != 0) {
            return j;
        }
        try {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            long jLJIIIZ = LJIIIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(appContextManager.getApplicationContext().getPackageManager(), appContextManager.getApplicationContext().getPackageName(), 0));
            LJI = jLJIIIZ;
            return jLJIIIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "firins2ti", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0L;
        }
    }

    public static void LIZIZ() {
        long jLIZLLL;
        if (!((Boolean) StorageAbConfig.LIZJ.getValue()).booleanValue() || System.currentTimeMillis() - LJIIJ() <= TimeUnit.DAYS.toMillis(7)) {
            return;
        }
        try {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            jLIZLLL = (C1CGB.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()).getParent()) + C1CGB.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(appContextManager.getApplicationContext()).getParent())) / 1024;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "agg2red8uscacle6", "java/lang/Exception", ProfileManager.VERSION);
            jLIZLLL = 0;
        }
        if (jLIZLLL > ((Number) StorageAbConfig.LIZLLL.getValue()).intValue()) {
            C1CGH.LIZ().LIZIZ();
            DiskCacheService.LJII().LJ("aggressiveRedlineUserCacheCleanup", null);
        }
    }

    public static void LJII() {
        if (C00FG.LIZ) {
            if (!C13QW.LIZ(PlayerSettingCenter.getCleanVideoCacheDir())) {
                Iterator<String> it = PlayerSettingCenter.getCleanVideoCacheDir().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCleanVideoCache,cleanDir = ");
                    sb.append(next);
                    StringBuilderCache.release(sb);
                    if (!TextUtils.isEmpty(next)) {
                        if (IVideoPreloadManager.Type.MediaLoader.getCacheDirName().equals(next)) {
                            C13J7.LIZ().LJJLIL();
                        } else {
                            for (ExCacheDir exCacheDir : ExCacheDir.values()) {
                                if (next.equals(exCacheDir.getCacheDir())) {
                                    C13J7.LIZ().LJIIJJI(exCacheDir, 0);
                                }
                            }
                        }
                    }
                }
                return;
            }
            C13J7.LIZ().clearCache();
        }
    }

    public static void LJFF() throws JSONException {
        if (!C00FE.LIZ) {
            try {
                Bundle bundle = new Bundle();
                if (ServiceManagerExt.getOrNull(ILiveService.class) != null) {
                    bundle = ((ILiveService) ServiceManagerExt.getOrNull(ILiveService.class)).clearOverdueResource();
                }
                long j = bundle.getLong("clear_bytes", 0L);
                int i = bundle.getInt("fail_number", 0);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("clear_bytes", j);
                jSONObject.put("fail_number", i);
                MonitorUtils.monitorEvent("auto_live_gift_clean_status", jSONObject, null, null);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "cle1livgi", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        long jLJII = BdFileSystem.LJII(appContextManager.getApplicationContext());
        if (jLJII > 32212254720L) {
            if (System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "clean_storage_pref", 0).getLong("key_clean_live_gift_date", 0L) < 2592000000L) {
                return;
            }
        } else if (jLJII > 16106127360L && System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "clean_storage_pref", 0).getLong("key_clean_live_gift_date", 0L) < 1296000000) {
            return;
        }
        try {
            Bundle bundle2 = new Bundle();
            if (ServiceManagerExt.getOrNull(ILiveService.class) != null) {
                bundle2 = ((ILiveService) ServiceManagerExt.getOrNull(ILiveService.class)).clearOverdueResource();
            }
            long j2 = bundle2.getLong("clear_bytes", 0L);
            int i2 = bundle2.getInt("fail_number", 0);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("clear_bytes", j2);
            jSONObject2.put("fail_number", i2);
            MonitorUtils.monitorEvent("auto_live_gift_clean_status", jSONObject2, null, null);
            KevaSpAopHook.getSharedPreferences(appContextManager.getApplicationContext(), "clean_storage_pref", 0).edit().putLong("key_clean_live_gift_date", System.currentTimeMillis()).apply();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.aw.sto1.fil5", "cle1livgi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIILLIIL(Context context) {
        if (context == null) {
            return;
        }
        Task.call(new ACallableS433S0100000_47(context.getApplicationContext(), 15), ThreadPoolHelper.getIOExecutor());
    }

    public static void LJIILJJIL(Context context) {
        try {
            IExternalService.Companion.getOrDefault().configService().cacheConfig().startCustomClean(context, new Function0() { // from class: X.1CGc
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(C1CGQ.LIZ());
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "startCustomClean", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJIILL(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                CompatJobService.LIZ(context);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "stjob", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    new JSONObject().put("model", Build.MODEL);
                    return;
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.aw.sto1.fil5", "stjob", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, new Intent(context, (Class<?>) JobService.class));
    }

    public static void LJI(Context context) {
        C409610Fv2 c409610Fv2;
        Set<String> setLIZ;
        if (context != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getParentFile() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context).getParentFile() != null && (c409610Fv2 = LIZJ) != null && c409610Fv2.LIZ() != null && c409610Fv2.LIZ().length > 0) {
            C1CGT c1cgt = LIZLLL;
            if (c1cgt == null) {
                setLIZ = null;
            } else {
                setLIZ = c1cgt.LIZ();
            }
            for (String str : c409610Fv2.LIZ()) {
                if (setLIZ != null && !setLIZ.contains(str)) {
                    File file = new File(str);
                    if ((LJIIJJI(file, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getParentFile()) || LJIIJJI(file, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context).getParentFile())) && file.exists()) {
                        if (file.isFile()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        } else {
                            C444080HMt.LIZIZ(file);
                        }
                    }
                }
            }
        }
    }

    public static void LIZLLL(Context context) throws Exception {
        C471740IVd c471740IVdLIZ;
        if (context == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Exception exc = new Exception("abortBackgroundClearStorageOpt");
        if (!LIZ()) {
            Forest.sweepCDNDiskCachedFiles();
            if (!LIZ()) {
                final long jOptInt = DownloadSetting.obtainGlobal().optInt("clean_directory_expired_time_d", -1);
                if (((Boolean) DownloaderCleanOpt.LIZ.getValue()).booleanValue() && jOptInt > 0) {
                    Lazy lazy = StorageCleanTaskIntervalTimeManager.LIZ;
                    if (((Boolean) StorageCleanTaskIntervalTimeEnable.LIZ.getValue()).booleanValue() && (c471740IVdLIZ = StorageCleanTaskIntervalTimeManager.LIZ()) != null) {
                        if (c471740IVdLIZ.LIZ != jOptInt) {
                            Keva keva = (Keva) StorageCleanTaskIntervalTimeManager.LIZ.getValue();
                            if (keva != null) {
                                keva.erase("download_sdk_clean");
                            }
                        } else if (System.currentTimeMillis() - c471740IVdLIZ.LIZIZ > c471740IVdLIZ.LIZLLL * 3600000) {
                        }
                        Downloader.getInstance(context).clearDirectory(new IDirectoryCleanerListener() { // from class: X.0IVe
                            @Override // com.ss.android.socialbase.downloader.depend.IDirectoryCleanerListener
                            public final void onFinish(Throwable th, int i, int i2, long j) {
                                long j2;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("download clean searchDBCount: ");
                                sb.append(i);
                                sb.append(" deleteFileCount: ");
                                sb.append(i2);
                                sb.append(" cleanDuration: ");
                                sb.append(j);
                                StringBuilderCache.release(sb);
                                if (th != null) {
                                    return;
                                }
                                Lazy lazy2 = StorageCleanTaskIntervalTimeManager.LIZ;
                                long j3 = jOptInt;
                                long j4 = i2;
                                if (((Boolean) StorageCleanTaskIntervalTimeEnable.LIZ.getValue()).booleanValue()) {
                                    C471740IVd c471740IVdLIZ2 = StorageCleanTaskIntervalTimeManager.LIZ();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    long j5 = 0;
                                    if (c471740IVdLIZ2 != null) {
                                        j2 = c471740IVdLIZ2.LIZLLL;
                                    } else {
                                        j2 = 0;
                                    }
                                    long j6 = 72;
                                    if (j2 > 0) {
                                        j6 = 168;
                                        if (j2 > 72) {
                                            j6 = 336;
                                            if (j2 > 168) {
                                                j6 = 672;
                                                if (j2 > 336 && j2 > 672) {
                                                    j6 = 0;
                                                }
                                            }
                                        }
                                    }
                                    if (j4 <= 0) {
                                        j5 = j6;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(j3);
                                    sb2.append('-');
                                    sb2.append(jCurrentTimeMillis2);
                                    sb2.append('-');
                                    sb2.append(j4);
                                    sb2.append('-');
                                    sb2.append(j5);
                                    String strRelease = StringBuilderCache.release(sb2);
                                    Keva keva2 = (Keva) StorageCleanTaskIntervalTimeManager.LIZ.getValue();
                                    if (keva2 != null) {
                                        keva2.storeString("download_sdk_clean", strRelease);
                                    }
                                }
                                C1CGQ.LJIIL(j, "download_sdk_clean");
                            }
                        });
                    } else {
                        Downloader.getInstance(context).clearDirectory(new IDirectoryCleanerListener() { // from class: X.0IVe
                            @Override // com.ss.android.socialbase.downloader.depend.IDirectoryCleanerListener
                            public final void onFinish(Throwable th, int i, int i2, long j) {
                                long j2;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("download clean searchDBCount: ");
                                sb.append(i);
                                sb.append(" deleteFileCount: ");
                                sb.append(i2);
                                sb.append(" cleanDuration: ");
                                sb.append(j);
                                StringBuilderCache.release(sb);
                                if (th != null) {
                                    return;
                                }
                                Lazy lazy2 = StorageCleanTaskIntervalTimeManager.LIZ;
                                long j3 = jOptInt;
                                long j4 = i2;
                                if (((Boolean) StorageCleanTaskIntervalTimeEnable.LIZ.getValue()).booleanValue()) {
                                    C471740IVd c471740IVdLIZ2 = StorageCleanTaskIntervalTimeManager.LIZ();
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    long j5 = 0;
                                    if (c471740IVdLIZ2 != null) {
                                        j2 = c471740IVdLIZ2.LIZLLL;
                                    } else {
                                        j2 = 0;
                                    }
                                    long j6 = 72;
                                    if (j2 > 0) {
                                        j6 = 168;
                                        if (j2 > 72) {
                                            j6 = 336;
                                            if (j2 > 168) {
                                                j6 = 672;
                                                if (j2 > 336 && j2 > 672) {
                                                    j6 = 0;
                                                }
                                            }
                                        }
                                    }
                                    if (j4 <= 0) {
                                        j5 = j6;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(j3);
                                    sb2.append('-');
                                    sb2.append(jCurrentTimeMillis2);
                                    sb2.append('-');
                                    sb2.append(j4);
                                    sb2.append('-');
                                    sb2.append(j5);
                                    String strRelease = StringBuilderCache.release(sb2);
                                    Keva keva2 = (Keva) StorageCleanTaskIntervalTimeManager.LIZ.getValue();
                                    if (keva2 != null) {
                                        keva2.storeString("download_sdk_clean", strRelease);
                                    }
                                }
                                C1CGQ.LJIIL(j, "download_sdk_clean");
                            }
                        });
                    }
                }
                if (!LIZ()) {
                    LJIIIIZZ();
                    if (C235700oq.LIZ) {
                        if (!LIZ()) {
                            TTWebSdk.clearStorage(new ValueCallback<Boolean>() { // from class: X.02RU
                                @Override // android.webkit.ValueCallback
                                public final void onReceiveValue(Boolean bool) throws JSONException {
                                    int i;
                                    Boolean bool2 = bool;
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        if (bool2.booleanValue()) {
                                            i = 1;
                                        } else {
                                            i = 0;
                                        }
                                        jSONObject.put("clean_status", i);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.aw.sto1.FileCacheManager$4", "orec1va", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                    MonitorUtils.monitorEvent("kweb_clean_status", jSONObject, null, null);
                                }
                            });
                        } else {
                            throw exc;
                        }
                    }
                    if (!LIZ()) {
                        C02RL.LIZIZ(context);
                        if (!LIZ()) {
                            LJFF();
                            if (!LIZ()) {
                                LJII();
                                int i = C3297019o.LIZ;
                                if (i > 0) {
                                    if (!LIZ()) {
                                        C1560330qb6.LIZIZ(i, 4, true, true);
                                    } else {
                                        throw exc;
                                    }
                                }
                                if (!LIZ()) {
                                    IMProxy.get().getMiscService().clearResource(false, 0L);
                                    if (!LIZ()) {
                                        IExternalService.Companion.getOrDefault().mainEntranceService().startCleanEffect(context);
                                        if (!LIZ() && !LIZ()) {
                                            MiniAppServiceProxy.inst().getService().cleanMiniAppStorage(context, CleanTriggerType.AUTO_CLEAN, CleanTriggerLevel.NORMAL);
                                            if (PluginAutoCleanExp.LIZ().getStrategy() == 0) {
                                                PluginAutoCleanService.LJ().LIZLLL();
                                            }
                                            if (!LIZ()) {
                                                IHamletService iHamletService = (IHamletService) ServiceManagerExt.getOrNull(IHamletService.class);
                                                if (iHamletService != null) {
                                                    iHamletService.LIZ();
                                                }
                                                if (!LIZ()) {
                                                    LIZIZ();
                                                    if (LIZLLL != null) {
                                                        if (!LIZ()) {
                                                            LIZLLL.onClean();
                                                        } else {
                                                            throw exc;
                                                        }
                                                    }
                                                    if (!LIZ()) {
                                                        LJI(context);
                                                        C629802Qz.LIZJ(context);
                                                        CommonExpireAutoCleanV2.LIZLLL(context);
                                                        LJIILJJIL(context);
                                                        LJ(context, false);
                                                        C1CGT c1cgt = LIZLLL;
                                                        if (c1cgt != null && c1cgt.LIZIZ()) {
                                                            LJIILIIL(context);
                                                        }
                                                        LJIIL(System.currentTimeMillis() - jCurrentTimeMillis, "clean_all");
                                                        return;
                                                    }
                                                    throw exc;
                                                }
                                                throw exc;
                                            }
                                            throw exc;
                                        }
                                        throw exc;
                                    }
                                    throw exc;
                                }
                                throw exc;
                            }
                            throw exc;
                        }
                        throw exc;
                    }
                    throw exc;
                }
                throw exc;
            }
            throw exc;
        }
        throw exc;
    }

    public static void LJIIZILJ(CompatJobService compatJobService) throws JSONException {
        C1CGU c1cgu;
        if (SettingsManager.getInstance().getBooleanValue("schedule_keva_storage_scan_job", false)) {
            Map<String, ?> all = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("xbridge-storage", 0).getAll();
            HashMap map = new HashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                Object value = entry.getValue();
                if ((value instanceof String) && !((String) value).isEmpty()) {
                    try {
                        c1cgu = (C1CGU) GsonProtectorUtils.fromJson(C2231661CGb.LIZ, (String) value, C1CGU.class);
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "val1xbrsto2", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        map.put(entry.getKey(), entry.getValue());
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.aw.sto1.fil5", "val1xbrsto2", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    if (c1cgu == null || c1cgu.LIZ == null || c1cgu.LIZIZ == null) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                } else {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                if (!map.isEmpty()) {
                    jSONObject.put("status", 0);
                    jSONObject2.put("key_value_pairs", map);
                    C1285320jRX c1285320jRX = new C1285320jRX();
                    c1285320jRX.LIZ = "monitor_xbridge_storage_file_content_condition";
                    c1285320jRX.LIZJ = jSONObject;
                    c1285320jRX.LJ = jSONObject2;
                    ApmAgent.monitorEvent(new C1285280jRT(c1285320jRX));
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.aw.sto1.fil5", "rval1sto2res", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            if (SettingsManager.getInstance().getBooleanValue("keva_storage_monitor_file_upload", false)) {
                try {
                    if (!map.isEmpty() && Build.VERSION.SDK_INT >= 24) {
                        File dataDir = compatJobService.getDataDir();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(dataDir.getAbsolutePath());
                        String str = File.separator;
                        sb.append(str);
                        sb.append("files");
                        sb.append(str);
                        sb.append("keva");
                        sb.append(str);
                        sb.append("repo");
                        sb.append(str);
                        sb.append("xbridge-storage");
                        String strRelease = StringBuilderCache.release(sb);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(str);
                        sb2.append("xbridge-storage.chk");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(str);
                        sb3.append("xbridge-storage.blk");
                        String strRelease3 = StringBuilderCache.release(sb3);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(strRelease2);
                        arrayList.add(strRelease3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(C466210I9w.LIZJ());
                        sb4.append("");
                        String strRelease4 = StringBuilderCache.release(sb4);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(AppContextManager.INSTANCE.getUpdateVersionCode());
                        sb5.append("_xbridge_storage");
                        String strRelease5 = StringBuilderCache.release(sb5);
                        new C445530HSi().uploadFiles(strRelease4, TeaAgent.getServerDeviceId(), strRelease5, arrayList, "xbridge_keva_storage_monitor", LIZJ(), new IFileUploadCallback() { // from class: X.1CGd
                            @Override // com.bytedance.services.apm.api.IFileUploadCallback
                            public final void onFail(String str2) {
                            }

                            @Override // com.bytedance.services.apm.api.IFileUploadCallback
                            public final void onSuccess() {
                            }
                        });
                    }
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.aw.sto1.fil5", "upkefiifnee1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            }
        }
    }

    public static void LJIILIIL(Context context) throws Throwable {
        long jLIZ;
        long jLIZ2;
        long jLIZ3;
        long j;
        Exception e;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2;
        if (LJ == null) {
            return;
        }
        Lazy lazy = DiskUsageReportStorageIntervalOpt.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0 && (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("clean_storage_keva", 1)) != null) {
            long j2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getLong("pre_report_storage_time", 0L);
            if (j2 > 0) {
                if (System.currentTimeMillis() - j2 < ((Number) lazy.getValue()).intValue() * 3600000) {
                    return;
                }
            }
        }
        if (((Number) lazy.getValue()).intValue() > 0 && (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("clean_storage_keva", 1)) != null) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("pre_report_storage_time", System.currentTimeMillis());
        }
        boolean z = AnonymousClass0005.LIZJ;
        if (!LJFF) {
            synchronized (C1CGQ.class) {
                try {
                    if (!LJFF) {
                        if (!z) {
                            try {
                                jLIZ = C444080HMt.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getParent());
                                jLIZ2 = C444080HMt.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context).getParent());
                                File fileLIZJ = C1289480jYF.LIZJ(context);
                                if (fileLIZJ != null) {
                                    jLIZ3 = C444080HMt.LIZ(fileLIZJ.getParent());
                                } else {
                                    jLIZ3 = 0;
                                }
                                j = jLIZ + jLIZ2;
                            } catch (Exception e2) {
                                e = e2;
                                CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "rsto2", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e, "du_error");
                                LJFF = true;
                            }
                        } else {
                            jLIZ = 0;
                            jLIZ2 = 0;
                            jLIZ3 = 0;
                            j = 0;
                        }
                        long jLJII = BdFileSystem.LJII(context) / 20971520;
                        DiskMonitor diskMonitor = C1296150jj0.LIZIZ;
                        if (diskMonitor != null) {
                            diskMonitor.LJ(true);
                        }
                        JSONObject jSONObjectLIZJ = C710802jH.LIZJ(context);
                        DiskMonitor diskMonitor2 = C1296150jj0.LIZIZ;
                        if (diskMonitor2 != null) {
                            diskMonitor2.LJ(false);
                        }
                        String strLJI = C1296120jix.LJI();
                        try {
                            if (AnonymousClass0005.LIZIZ) {
                                ArrayList arrayList = (ArrayList) C1296120jix.LJIIJ(((Number) DiskTraceABConfig.LIZLLL.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C1296120jix.LJFF(jSONObjectLIZJ)));
                                int size = arrayList.size();
                                Iterator it = arrayList.iterator();
                                int i = 0;
                                while (it.hasNext()) {
                                    String str = (String) it.next();
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("emit_id", strLJI);
                                    eventMapBuilderNewBuilder.appendParam("disk_total", str);
                                    eventMapBuilderNewBuilder.appendParam("version", 2);
                                    eventMapBuilderNewBuilder.appendParam("path_count", jSONObjectLIZJ.length());
                                    eventMapBuilderNewBuilder.appendParam("segment_path_count", str.length());
                                    eventMapBuilderNewBuilder.appendParam("segemnt_count", size);
                                    eventMapBuilderNewBuilder.appendParam("segment_index", i);
                                    if (i == 0) {
                                        if (!z) {
                                            z = false;
                                            eventMapBuilderNewBuilder.appendParam("apk_size", 0L);
                                            eventMapBuilderNewBuilder.appendParam("private_size", jLIZ);
                                            eventMapBuilderNewBuilder = eventMapBuilderNewBuilder;
                                            eventMapBuilderNewBuilder.appendParam("external_size", jLIZ2);
                                            eventMapBuilderNewBuilder.appendParam("sdcard_size", jLIZ3);
                                            eventMapBuilderNewBuilder.appendParam("total_size", j);
                                        }
                                        eventMapBuilderNewBuilder.appendParam("available_count", jLJII);
                                        eventMapBuilderNewBuilder.appendParam("strategy_enabled", Boolean.FALSE);
                                    }
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("disk_usage", eventMapBuilderNewBuilder.builder(), "com.aweme.storage.FileCacheManager", "com.aweme.storage.FileCacheManager", "reportStorage", "(Landroid/content/Context;)V", ProfileManager.VERSION);
                                    i++;
                                }
                            } else {
                                Iterator it2 = ((ArrayList) C1296120jix.LJIIIZ(jSONObjectLIZJ)).iterator();
                                int i2 = 0;
                                while (it2.hasNext()) {
                                    JSONObject jSONObject = (JSONObject) it2.next();
                                    if (AnonymousClass0005.LIZ) {
                                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                        eventMapBuilderNewBuilder2.appendParam("emit_id", strLJI);
                                        eventMapBuilderNewBuilder2.appendParam("disk_total", jSONObject);
                                        eventMapBuilderNewBuilder2.appendParam("version", 1);
                                        eventMapBuilderNewBuilder2.appendParam("path_count", jSONObjectLIZJ.length());
                                        eventMapBuilderNewBuilder2.appendParam("segment_path_count", jSONObject.length());
                                        eventMapBuilderNewBuilder2.appendParam("segment_index", i2);
                                        if (i2 == 0) {
                                            if (!z) {
                                                try {
                                                    try {
                                                        eventMapBuilderNewBuilder2.appendParam("apk_size", 0L);
                                                        eventMapBuilderNewBuilder2.appendParam("private_size", jLIZ);
                                                        eventMapBuilderNewBuilder2.appendParam("external_size", jLIZ2);
                                                        eventMapBuilderNewBuilder2.appendParam("sdcard_size", jLIZ3);
                                                        eventMapBuilderNewBuilder2.appendParam("total_size", j);
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "rsto2", "java/lang/Exception", ProfileManager.VERSION);
                                                        EnsureManager.ensureNotReachHere(e, "du_error");
                                                        LJFF = true;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    while (true) {
                                                        try {
                                                            throw th;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                        }
                                                    }
                                                }
                                            }
                                            eventMapBuilderNewBuilder2.appendParam("available_count", jLJII);
                                            eventMapBuilderNewBuilder2.appendParam("strategy_enabled", Boolean.FALSE);
                                        }
                                        TrackerAttributionWrapper.mobClickHelperOnEventV3("disk_usage", eventMapBuilderNewBuilder2.builder(), "com.aweme.storage.FileCacheManager", "com.aweme.storage.FileCacheManager", "reportStorage", "(Landroid/content/Context;)V", ProfileManager.VERSION);
                                    } else {
                                        jSONObject.put("emit_id", strLJI);
                                        jSONObject.put("path_count", jSONObjectLIZJ.length());
                                        jSONObject.put("segment_path_count", jSONObject.length());
                                        jSONObject.put("segment_index", i2);
                                        if (i2 == 0) {
                                            if (!z) {
                                                jSONObject.put("apk_size", 0L);
                                                jSONObject.put("private_size", jLIZ);
                                                jSONObject.put("external_size", jLIZ2);
                                                jSONObject.put("sdcard_size", jLIZ3);
                                                jSONObject.put("total_size", j);
                                            }
                                            jSONObject.put("available_count", jLJII);
                                            jSONObject.put("strategy_enabled", false);
                                        }
                                        LJ.LIZIZ(jSONObject);
                                    }
                                    i2++;
                                }
                            }
                        } catch (Exception e4) {
                            e = e4;
                        } catch (Throwable th3) {
                            th = th3;
                            while (true) {
                                throw th;
                            }
                        }
                        LJFF = true;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
    }

    public static boolean LJIIJJI(File file, File file2) {
        if (file2 != null) {
            try {
                if (file2.getCanonicalPath() == null) {
                    return false;
                }
                while (file != null) {
                    if (file.getCanonicalPath() == null) {
                        break;
                    }
                    if (!file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                        file = file.getParentFile();
                    } else {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.aw.sto1.fil5", "ismat", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    public static void LJIIL(long j, String str) {
        if (!TextUtils.isEmpty(str) && j >= 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("task", str);
                jSONObject.put("duration", j);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("storage_clean_time", jSONObject, "com.aweme.storage.FileCacheManager", "com.aweme.storage.FileCacheManager", "reportCleanTime", "(Ljava/lang/String;J)V", ProfileManager.VERSION);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.aw.sto1.fil5", "reportCleanTime", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LJ(Context context, boolean z) {
        if (context == null) {
            return;
        }
        try {
            C1791070wbG c1791070wbG = (C1791070wbG) CleanByAvailableStorageAB.LIZIZ.getValue();
            if (c1791070wbG != null && c1791070wbG.LIZJ().booleanValue()) {
                long j = Keva.getRepo("clean_by_available_storage").getLong("clean_by_available_storage_time", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - j < c1791070wbG.LIZIZ().longValue() * 3600000) {
                    return;
                }
                long jLJII = BdFileSystem.LJII(context);
                System.currentTimeMillis();
                IDiskCacheService iDiskCacheServiceLJII = DiskCacheService.LJII();
                if (iDiskCacheServiceLJII == null) {
                    return;
                }
                if (z) {
                    if (jLJII >= c1791070wbG.LJ().intValue() * Config.DEFAULT_MAX_FILE_LENGTH || !((Boolean) CleanByAvailableStorageClientAB.LIZ.getValue()).booleanValue()) {
                        return;
                    }
                    iDiskCacheServiceLJII.LJI("cleanByAvailableStorage_foreground", c1791070wbG.LIZLLL().booleanValue());
                    Keva.getRepo("clean_by_available_storage").storeLong("clean_by_available_storage_time", jCurrentTimeMillis);
                    return;
                }
                if (jLJII >= c1791070wbG.LIZ().intValue() * Config.DEFAULT_MAX_FILE_LENGTH || !((Boolean) CleanByAvailableStorageClientAB.LIZ.getValue()).booleanValue()) {
                    return;
                }
                iDiskCacheServiceLJII.LJI("cleanByAvailableStorage_background", c1791070wbG.LIZLLL().booleanValue());
                Keva.getRepo("clean_by_available_storage").storeLong("clean_by_available_storage_time", jCurrentTimeMillis);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.sto1.fil5", "cle1bavasto2", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
