package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.addownload.compliance.ComplianceResultCache;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.socialbase.appdownloader.AhAttempt;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.depend.AbsOnAhAttemptListener;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.depend.AbsOpenInstallerListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.md5.TTMd5;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.NetTrafficManager;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11X9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11X9 extends AbsOpenInstallerListener implements AhUtils.OnAhAttemptListener, AppStatusManager.AppStatusChangeListener {
    public static final String d = C11X9.class.getSimpleName();
    public static volatile C11X9 e;
    public long a;
    public RunnableC19553311Vg b;
    public C19551211Ul c;

    public static String LJII(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1486475980);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static String LJIIIIZZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1689603938);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static String LJIIIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(537460286);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    @Override // com.ss.android.socialbase.downloader.depend.AbsOpenInstallerListener, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public final void onAppBackground() {
        LIZLLL(6);
    }

    public C11X9() {
        AhUtils.setOnAhAttemptListener(new AbsOnAhAttemptListener() { // from class: X.11Xe
            @Override // com.ss.android.socialbase.appdownloader.depend.AbsOnAhAttemptListener, com.ss.android.socialbase.downloader.depend.IBizCallback
            public final String getMonitorScene() {
                this.a.getClass();
                return "game_promote_download";
            }

            @Override // com.ss.android.socialbase.appdownloader.AhUtils.OnAhAttemptListener
            public final void onAhAttemptResult(DownloadInfo downloadInfo, AhAttempt ahAttempt) {
                this.a.onAhAttemptResult(downloadInfo, ahAttempt);
            }
        });
        AppStatusManager.getInstance().registerAppSwitchListener(this);
    }

    public static C11X9 LJIILIIL() {
        if (e == null) {
            synchronized (C11X9.class) {
                if (e == null) {
                    e = new C11X9();
                }
            }
        }
        return e;
    }

    public final void LJ() {
        RunnableC19553311Vg runnableC19553311Vg = this.b;
        C19551211Ul c19551211Ul = this.c;
        if (runnableC19553311Vg != null) {
            runnableC19553311Vg.e = System.currentTimeMillis();
            this.b = null;
        }
        if (c19551211Ul != null) {
            c19551211Ul.e = System.currentTimeMillis();
            this.c = null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public final void onAppForeground() {
        JSONObject jSONObject = C11XO.LJIJJLI;
        if (jSONObject != null && jSONObject.optInt("check_install_canceled_enable") == 1) {
            RunnableC19553311Vg runnableC19553311Vg = this.b;
            C19551211Ul c19551211Ul = this.c;
            if (runnableC19553311Vg != null) {
                runnableC19553311Vg.e = System.currentTimeMillis();
                this.b = null;
            }
            if (c19551211Ul != null) {
                c19551211Ul.e = System.currentTimeMillis();
                this.c = null;
            }
        } else {
            LJ();
        }
        if (C11X5.a != null && C11X5.b != null && C11X5.c.compareAndSet(true, false)) {
            Context contextLIZ = C11XO.LIZ();
            if (contextLIZ != null) {
                try {
                    Settings.canDrawOverlays(contextLIZ);
                } catch (RuntimeException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ins.OverlayPermissionUtils", "haove1pe", "java/lang/RuntimeException", ProfileManager.VERSION);
                }
            }
            C11X5.a.LIZIZ();
            C11X5.b.onInterceptFinish();
        }
        LIZLLL(5);
    }

    public final void LIZLLL(final int i) {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.a;
        if (jCurrentTimeMillis - j2 < 120000) {
            return;
        }
        C19569611ad c19569611ad = C11L7.LIZ;
        Runnable runnable = new Runnable(i) { // from class: X.11Mj
            public CallbackRunnable _d_p;
            public final int a;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C11UL c11ul = C11MF.LIZ;
                    c11ul.getClass();
                    C11L7.LIZ.LIZJ(new RunnableC19530311Mk(c11ul), true);
                    ConcurrentHashMap<Long, C11XA> concurrentHashMap = c11ul.LJ;
                    if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                        this.b.LJIJI(concurrentHashMap, this.a);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl$CheckAdEventRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }

            {
                this.a = i;
            }
        };
        if (j2 > 0) {
            j = 2000;
        } else {
            j = 8000;
        }
        c19569611ad.LJ(runnable, j);
        this.a = jCurrentTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF(com.ss.android.socialbase.downloader.model.DownloadInfo r5) {
        /*
            com.ss.android.socialbase.downloader.file.DownloadFile r3 = new com.ss.android.socialbase.downloader.file.DownloadFile
            java.lang.String r1 = r5.getSavePath()
            java.lang.String r0 = r5.getName()
            r3.<init>(r1, r0)
            boolean r0 = r3.exists()
            if (r0 == 0) goto L3d
            android.content.Context r0 = X.C11XO.LIZ()     // Catch: java.lang.Exception -> L2e
            android.content.pm.PackageManager r2 = r0.getPackageManager()     // Catch: java.lang.Exception -> L2e
            java.lang.String r1 = r3.getPath()     // Catch: java.lang.Exception -> L2e
            int r0 = com.ss.android.socialbase.appdownloader.AppDownloadUtils.getPackageInfoFlag()     // Catch: java.lang.Exception -> L2e
            android.content.pm.PackageInfo r0 = r2.getPackageArchiveInfo(r1, r0)     // Catch: java.lang.Exception -> L2e
            if (r0 == 0) goto L3d
            java.lang.String r1 = LJII(r0)     // Catch: java.lang.Exception -> L2e
            goto L3e
        L2e:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl"
            java.lang.String r2 = "checkPackageNameError"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L3d:
            r1 = 0
        L3e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L4f
            java.lang.String r0 = r5.getPackageName()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4f
            return r1
        L4f:
            java.lang.String r0 = r5.getPackageName()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11X9.LJFF(com.ss.android.socialbase.downloader.model.DownloadInfo):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(X.C11XA r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11X9.LJIJ(X.11XA):void");
    }

    public static JSONObject LIZ(JSONObject jSONObject, DownloadInfo downloadInfo) {
        if (downloadInfo == null || DownloadSetting.obtain(downloadInfo.getId()).optInt("download_event_opt", 1) == 0) {
            return jSONObject;
        }
        try {
            long jLJIILL = C11ZL.LJIILL();
            jSONObject.put("available_space", DownloadUtils.getReportableSpaceMB(jLJIILL));
            long totalBytes = downloadInfo.getTotalBytes();
            double d2 = totalBytes;
            jSONObject.put("apk_size", d2 / 1048576.0d);
            if (jLJIILL > 0 && totalBytes > 0) {
                jSONObject.put("available_space_ratio", jLJIILL / d2);
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "appendSpaceExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return jSONObject;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IOpenInstallerListener
    public final void onOpenInstaller(final DownloadInfo downloadInfo, String str) {
        int iOptInt;
        if (downloadInfo == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "info is null");
            return;
        }
        if ((DownloadSetting.obtain(downloadInfo).optInt("check_applink_mode") & 2) != 0) {
            final JSONObject jSONObject = (JSONObject) downloadInfo.getTempCacheData().get("anti_config");
            C11XV c11xv = C19558711Xi.LIZ;
            InterfaceC19560211Xx interfaceC19560211Xx = new InterfaceC19560211Xx() { // from class: X.11Vc
                @Override // X.InterfaceC19560211Xx
                public final void onResult(boolean z) {
                    String str2;
                    if (!z) {
                        Intent intent = (Intent) downloadInfo.getTempCacheData().get("intent");
                        if (intent != null) {
                            JSONObject jSONObject2 = (JSONObject) downloadInfo.getTempCacheData().get("anti_config");
                            downloadInfo.getTempCacheData().remove("intent");
                            downloadInfo.getTempCacheData().remove("anti_config");
                            if (jSONObject2 != null) {
                                AhUtils.tryShowUnknownSource(C11XO.LIZ(), intent, jSONObject2, downloadInfo.getId(), null);
                            } else {
                                AppDownloadUtils.startPackageInstaller(C11XO.LIZ(), intent);
                            }
                            C11ZL.LJJIIJ(jSONObject, "backup", 1);
                        } else {
                            C11ZL.LJJIIJ(jSONObject, "backup", 2);
                        }
                    }
                    C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
                    if (c11xaLJI != null) {
                        AdEventHandler adEventHandler = C19531211Mt.LIZ;
                        if (z) {
                            str2 = "installer_delay_success";
                        } else {
                            str2 = "installer_delay_failed";
                        }
                        JSONObject jSONObject3 = jSONObject;
                        adEventHandler.getClass();
                        AdEventHandler.LJIILJJIL(0, c11xaLJI, str2, jSONObject3);
                    } else {
                        C1303280juV.LIZ.getClass();
                        C19555011Vx.LJFF("ah nativeModel=null");
                    }
                    if (z) {
                        C19567811aL c19567811aL = C19565611Zz.LIZ;
                        InterfaceC19562711Yw interfaceC19562711Yw = (InterfaceC19562711Yw) C19565611Zz.LIZIZ(InterfaceC19562711Yw.class);
                        if (interfaceC19562711Yw != null) {
                            interfaceC19562711Yw.LIZJ(C11XO.LIZ(), String.valueOf(1));
                        }
                    }
                }
            };
            c11xv.getClass();
            C19567811aL c19567811aL = C19565611Zz.LIZ;
            C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
            int i = 1200;
            if (c11pa != null) {
                iOptInt = c11pa.getTTDownloaderAdSettings().optInt("check_an_result_delay", 1200);
                if (iOptInt > 0) {
                }
                long j = i;
                C11L7.LIZ.LJ(new C11XT(c11xv, interfaceC19560211Xx, j), j);
            }
            iOptInt = 1200;
            i = iOptInt;
            long j2 = i;
            C11L7.LIZ.LJ(new C11XT(c11xv, interfaceC19560211Xx, j2), j2);
        }
    }

    public static void LIZJ(C11XA c11xa, DownloadInfo downloadInfo) throws JSONException {
        PackageInfo packageArchiveInfo;
        boolean z;
        DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
        try {
            if (downloadFile.exists() && (packageArchiveInfo = C11XO.LIZ().getPackageManager().getPackageArchiveInfo(downloadFile.getPath(), AppDownloadUtils.getPackageInfoFlag())) != null) {
                C11UI c11ui = c11xa.LIZ;
                String str = c11ui.LJFF;
                String strOptString = c11ui.LJJIFFI;
                C11XF c11xf = c11xa.LIZIZ;
                if (c11xf.LJIIIIZZ != 0) {
                    C19581511cY authInfo = ComplianceResultCache.getInstance().getAuthInfo(ComplianceResultCache.getResultId(c11xa.LIZ.LJIIJ));
                    if (authInfo != null) {
                        if (TextUtils.isEmpty(null)) {
                            str = "NULL";
                        } else {
                            str = null;
                        }
                        strOptString = TextUtils.isEmpty(null) ? "NULL" : authInfo.LIZIZ;
                    }
                } else {
                    JSONObject jSONObject = c11xf.LJIILLIIL;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("version_name", "NULL");
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                int i = 0;
                if (!TextUtils.isEmpty(str) && !LJIIIZ(packageArchiveInfo).equals(str)) {
                    jSONObject2.put("lp_compliance_package_name", str);
                    z = true;
                } else {
                    z = false;
                }
                if (!TextUtils.isEmpty(strOptString) && !packageArchiveInfo.versionName.equals(strOptString)) {
                    jSONObject2.put("lp_compliance_version_name", strOptString);
                    z = true;
                }
                if (z) {
                    i = 1;
                }
                jSONObject2.put("lp_app_info_error", i);
                jSONObject2.put("real_package_name", LJIIIZ(packageArchiveInfo));
                jSONObject2.put("real_version_name", packageArchiveInfo.versionName);
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                String str2 = c11xa.LIZIZ.LIZ;
                adEventHandler.getClass();
                AdEventHandler.LJIIJJI(str2, "package_name_error", jSONObject2, c11xa);
                return;
            }
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIILL(c11xa, "failed_package_info");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "checkAppInfoError", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            C1303280juV.LIZ.monitorException(true, true, e2, "checkLpAppInfoError");
        }
    }

    public static JSONObject LJIIJJI(C11XA c11xa, int i) {
        C11XW c11xwLJFF;
        int iIntValue;
        try {
            Pair<C11XW, Integer> pairLIZJ = C11XD.LJ().LIZJ(c11xa);
            if (pairLIZJ != null) {
                c11xwLJFF = (C11XW) pairLIZJ.first;
                iIntValue = ((Integer) pairLIZJ.second).intValue();
                if (i == 0) {
                    c11xa.LJIL.compareAndSet(false, true);
                } else if (i == 1) {
                    c11xa.LJJ.compareAndSet(false, true);
                }
                c11xa.LJJI.compareAndSet(false, true);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("installed_app_name", c11xwLJFF.LIZLLL);
                jSONObject.put("installed_pkg_name", c11xwLJFF.LIZ);
                jSONObject.put("install_hijack_error_code", iIntValue);
                c11xa.LJJIIJZLJL = jSONObject;
                C11L4.LIZ.LIZJ(c11xa);
            } else {
                c11xwLJFF = C11XD.LJ().LJFF(c11xa);
                iIntValue = -1;
            }
            if (c11xwLJFF == null) {
                return null;
            }
            C11XD.LJ().LJII(c11xwLJFF.LIZ);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installed_app_name", c11xwLJFF.LIZLLL);
            jSONObject2.put("installed_pkg_name", c11xwLJFF.LIZ);
            jSONObject2.put("install_hijack_error_code", iIntValue);
            return jSONObject2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "generateInstallFinishHijackParams", "java/lang/Throwable", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, th, "trySendInstallFinishHijack");
            return null;
        }
    }

    public static DownloadInfo LJIIL(List<DownloadInfo> list, String str) {
        PackageInfo packageArchiveInfo;
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            for (DownloadInfo downloadInfo : list) {
                if (downloadInfo != null) {
                    if (str.equals(downloadInfo.getPackageName())) {
                        return downloadInfo;
                    }
                    String targetFilePath = downloadInfo.getTargetFilePath();
                    Context contextLIZ = C11XO.LIZ();
                    if (contextLIZ != null && !TextUtils.isEmpty(targetFilePath) && !TextUtils.isEmpty(str)) {
                        try {
                            File file = new File(targetFilePath);
                            if (file.exists() && (packageArchiveInfo = contextLIZ.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) != null && C11ZL.LIZJ(packageArchiveInfo).equals(str)) {
                                int i = packageArchiveInfo.versionCode;
                                try {
                                    PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(contextLIZ.getPackageManager(), str, 0);
                                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null && i == packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode) {
                                        return downloadInfo;
                                    }
                                } catch (PackageManager.NameNotFoundException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ut.ToolUtils", "isPackageMatchApk", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
                                }
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.g.do.ut.ToolUtils", "isPackageMatchApk", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static void LJIJJLI(C11XA c11xa, String str) {
        int i;
        if (C11ZL.LJJII(c11xa) && c11xa.LJIJ.compareAndSet(false, true)) {
            if (c11xa.LJJIIZ == 4) {
                i = 4;
            } else {
                i = 3;
            }
            JSONObject jSONObjectLJIIJ = LJIIJ(i, c11xa, str);
            if (i == 4) {
                C11ZL.LJJIIJ(jSONObjectLJIIJ, "enable_applink_sdk", Integer.valueOf(c11xa.LJJLIL ? 1 : 0));
                if (c11xa.LJJIJLIJ != 0) {
                    C11ZL.LJJIIJ(jSONObjectLJIIJ, "market_install_finish_check_duration", Long.valueOf(System.currentTimeMillis() - c11xa.LJJIJLIJ));
                }
                int i2 = c11xa.LJJLIIIJLJLI;
                if (i2 == 1) {
                    if (c11xa.LJIJI.get()) {
                        C11ZL.LJJIIJ(jSONObjectLJIIJ, "market_install_finish_source", 3);
                    } else if (c11xa.LJJIJLIJ > 0) {
                        C11ZL.LJJIIJ(jSONObjectLJIIJ, "market_install_finish_source", 1);
                    }
                } else if (i2 == 2) {
                    C11ZL.LJJIIJ(jSONObjectLJIIJ, "market_install_finish_source", 2);
                } else if (i2 == 4) {
                    C11ZL.LJJIIJ(jSONObjectLJIIJ, "market_install_finish_source", 5);
                }
            }
            c11xa.LJJJJI = false;
            int i3 = C11Y3.LIZ;
            if (c11xa.LJJIIZ == 4 && RomUtils.isMiui()) {
                C11W1.LJ(d, "handleLink", "需要对小米商店的广播进行解注册");
            }
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIIL(c11xa, jSONObjectLJIIJ);
            C11MF.LIZ.LJIIJJI(c11xa);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.AhUtils.OnAhAttemptListener
    public final void onAhAttemptResult(DownloadInfo downloadInfo, AhAttempt ahAttempt) {
        C11XA c11xaLJI;
        if (downloadInfo != null && ahAttempt != null) {
            JSONArray jSONArrayOptJSONArray = DownloadSetting.obtain(downloadInfo.getId()).optJSONArray("ah_report_config");
            if (ahAttempt.error_code != 0 || ("plan_i".equals(ahAttempt.anti_plan_type) && downloadInfo.getTempCacheData().get("anti_config") == null)) {
                downloadInfo.getTempCacheData().remove("intent");
            }
            if (jSONArrayOptJSONArray != null && (c11xaLJI = C11MF.LIZ.LJI(downloadInfo)) != null) {
                JSONObject jSONObject = new JSONObject();
                ahAttempt.appendJSONObject(jSONObject);
                try {
                    jSONObject.put("download_id", downloadInfo.getId());
                    jSONObject.put("name", downloadInfo.getName());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "trySendAhResultEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                C11XB.LIZ(jSONObject, downloadInfo.getId());
                C19531211Mt.LIZ.getClass();
                AdEventHandler.LJIIJJI("embeded_ad", "ah_result", jSONObject, c11xaLJI);
                downloadInfo.getTempCacheData().put("ah_ext_json", jSONObject);
            }
        }
    }

    public static JSONObject LJIILJJIL(JSONObject jSONObject, DownloadInfo downloadInfo) {
        int i;
        int i2;
        int i3;
        if (downloadInfo != null) {
            int i4 = 1;
            if (DownloadSetting.obtain(downloadInfo.getId()).optInt("download_event_opt", 1) == 0) {
                return jSONObject;
            }
            try {
                jSONObject.put("download_id", downloadInfo.getId());
                jSONObject.put("name", downloadInfo.getName());
                jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
                jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
                jSONObject.put("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.put("current_network_quality", NetTrafficManager.getInstance().getCurrentNetworkQuality().name());
                int i5 = 0;
                if (downloadInfo.isOnlyWifi()) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("only_wifi", i);
                if (downloadInfo.isNeedHttpsToHttpRetry()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("need_https_degrade", i2);
                if (downloadInfo.isHttpsToHttpRetryUsed()) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                jSONObject.put("https_degrade_retry_used", i3);
                jSONObject.put("retry_count", downloadInfo.getRetryCount());
                jSONObject.put("cur_retry_time", downloadInfo.getCurRetryTime());
                if (downloadInfo.isBackUpUrlUsed()) {
                    i5 = 1;
                }
                jSONObject.put("backup_url_used", i5);
                jSONObject.put("need_independent_process", downloadInfo.isNeedIndependentProcess() ? 1 : 0);
                jSONObject.put("total_retry_count", downloadInfo.getTotalRetryCount());
                jSONObject.put("cur_retry_time_in_total", downloadInfo.getCurRetryTimeInTotal());
                jSONObject.put("real_download_time", downloadInfo.getRealDownloadTime());
                jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
                jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
                jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
                jSONObject.put("download_time", downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
                jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
                jSONObject.put("md5", downloadInfo.getMd5());
                jSONObject.put("expect_file_length", downloadInfo.getExpectFileLength());
                jSONObject.put("retry_schedule_count", downloadInfo.getRetryScheduleCount());
                double curBytes = downloadInfo.getCurBytes() / 1048576.0d;
                double realDownloadTime = downloadInfo.getRealDownloadTime() / 1000.0d;
                if (curBytes > 0.0d && realDownloadTime > 0.0d) {
                    double d2 = curBytes / realDownloadTime;
                    try {
                        jSONObject.put("download_speed", d2);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "monitorDownloadInfo", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Logger.d(d, "download speed : " + d2 + "MB/s");
                }
                if (downloadInfo.getBackUpUrls() != null) {
                    jSONObject.put("backup_url_count", downloadInfo.getBackUpUrls().size());
                    jSONObject.put("cur_backup_url_index", downloadInfo.getCurBackUpUrlIndex());
                }
                jSONObject.put("clear_space_restart_times", C19529711Me.LIZIZ().LIZJ(downloadInfo.getUrl()));
                jSONObject.put("mime_type", downloadInfo.getMimeType());
                if (!DownloadUtils.isNetworkConnected(C11XO.LIZ())) {
                    i4 = 2;
                }
                jSONObject.put("network_available", i4);
                jSONObject.put("status_code", downloadInfo.getHttpStatusCode());
                jSONObject.put("redirect_partial_url", downloadInfo.getRedirectPartialUrlResults());
                LIZ(jSONObject, downloadInfo);
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "monitorDownloadInfo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return jSONObject;
    }

    public static synchronized void LJIIZILJ(final C11XA c11xa, final DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "onDownloadFinish info null");
            return;
        }
        if (c11xa.LIZLLL != 1) {
            return;
        }
        C11X1.LIZ.LIZJ(c11xa, DownloadSetting.obtain(c11xa.LJFF).optInt("noti_install_delay_secs", 5));
        final String strLJFF = LJFF(downloadInfo);
        LIZJ(c11xa, downloadInfo);
        C11UL c11ul = C11MF.LIZ;
        String url = downloadInfo.getUrl();
        c11ul.getClass();
        if (!TextUtils.isEmpty(url) && !TextUtils.isEmpty(strLJFF)) {
            for (C11UM c11um : c11ul.LIZIZ.values()) {
                if ((c11um instanceof C11UI) && TextUtils.equals(c11um.getDownloadUrl(), url)) {
                    ((C11UI) c11um).LJFF = strLJFF;
                }
            }
        }
        Map<Long, C11XA> mapLIZIZ = C11MF.LIZ.LIZIZ(downloadInfo.getUrl(), strLJFF);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            c11xa.LJ = jCurrentTimeMillis;
        }
        c11xa.LIZLLL = 2;
        C11UI c11ui = c11xa.LIZ;
        c11ui.LJFF = strLJFF;
        HashMap map = (HashMap) mapLIZIZ;
        map.put(Long.valueOf(c11ui.LIZ), c11xa);
        C11L4.LIZ.LIZLLL(map.values());
        LJIJ(c11xa);
        C11V2.LIZ.LIZIZ(c11xa);
        if (C11YS.LIZLLL(c11xa) && C11YS.LIZLLL(c11xa)) {
            C11YR.LJ().getClass();
            C11YR.LJIIIZ(c11xa);
        }
        c11xa.LJJIJL = System.currentTimeMillis();
        final C19550011Tz c19550011TzLJIIIIZZ = C19550011Tz.LJIIIIZZ();
        c19550011TzLJIIIIZZ.LIZ.post(new Runnable(downloadInfo, strLJFF) { // from class: X.11Pw
            public CallbackRunnable _d_p;
            public final /* synthetic */ DownloadInfo a;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<Object> it = this.b.LIZLLL.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof InterfaceC19539211Pv) {
                        ((InterfaceC19539211Pv) next).LIZIZ(this.a);
                    } else if (next instanceof SoftReference) {
                        SoftReference softReference = (SoftReference) next;
                        if (softReference.get() instanceof InterfaceC19539211Pv) {
                            ((InterfaceC19539211Pv) softReference.get()).LIZIZ(this.a);
                        }
                    }
                }
            }
        });
        if ("application/vnd.android.package-archive".equals(downloadInfo.getMimeType())) {
            C19559311Xo.LIZ.getClass();
            C19569511ac.LIZIZ(c11xa, false);
            LJIILIIL().getClass();
            if (DownloadSetting.obtain(downloadInfo.getId()).optInt("install_finish_check_ttmd5", 1) != 0) {
                final String targetFilePath = downloadInfo.getTargetFilePath();
                if (!TextUtils.isEmpty(targetFilePath)) {
                    C11L7.LIZ.LIZLLL(new Runnable() { // from class: X.11LA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strLIZ = C11LB.LIZ(targetFilePath);
                            if (TextUtils.isEmpty(strLIZ)) {
                                return;
                            }
                            KevaSpAopHook.getSharedPreferences(C11XO.LIZ(), "sp_game_promote_ttdownloader_md5", 0).edit().putString(String.valueOf(c11xa.LIZ.LIZ), strLIZ).apply();
                        }
                    }, false);
                }
            }
            if (c11xa.LIZJ.LIZJ) {
                C11WH c11whLIZ = C11WH.LIZ();
                long id = downloadInfo.getId();
                C11UI c11ui2 = c11xa.LIZ;
                c11whLIZ.LIZIZ(id, c11ui2.LIZ, c11ui2.LIZIZ, strLJFF, downloadInfo.getTitle(), c11xa.LIZ.LJ, downloadInfo.getTargetFilePath());
            }
        }
    }

    public final synchronized void LJIILL(final String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C11ZL.LJJIII()) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "handleAppInstalled in main thread.");
            return;
        }
        C11XA c11xaLJIIIIZZ = C11MF.LIZ.LJIIIIZZ(str);
        if (c11xaLJIIIIZZ == null) {
            C11XD.LJ().LIZ(str);
            return;
        }
        final C19560511Ya c19560511YaLJFF = C19550011Tz.LJIIIIZZ().LJFF(c11xaLJIIIIZZ.LIZ.LJIIJ);
        if (c19560511YaLJFF != null) {
            c19560511YaLJFF.LIZ.post(new Runnable() { // from class: X.11U3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = ((ArrayList) C11YZ.LIZJ(InterfaceC19536711Ow.class, c19560511YaLJFF.LJ)).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC19536711Ow) it.next()).LIZJ(c19560511YaLJFF.LJI());
                    }
                }
            });
        }
        if (c11xaLJIIIIZZ.LJIJ.get()) {
            return;
        }
        if (DownloadSetting.obtain(c11xaLJIIIIZZ.LJFF).optInt("notification_opt_2") == 1) {
            DownloadNotificationManager.getInstance().cancelNotification(c11xaLJIIIIZZ.LJFF);
        }
        C11L7.LIZ.LJ(new C11YF(c11xaLJIIIIZZ, new C11XJ(c11xaLJIIIIZZ, str)), C11X4.LJIILIIL(c11xaLJIIIIZZ).optInt("try_applink_delay_after_installed", 0));
        C11X1.LIZ.LIZLLL(c11xaLJIIIIZZ, DownloadSetting.obtain(c11xaLJIIIIZZ.LJFF).optInt("noti_open_delay_secs", 5));
        if (c11xaLJIIIIZZ.LJJLIIIJLJLI == 0) {
            c11xaLJIIIIZZ.LJJLIIIJLJLI = i;
        }
        LJIJJLI(c11xaLJIIIIZZ, str);
        C11V2.LIZ.LIZJ(c11xaLJIIIIZZ);
        C11MO.LIZ(c11xaLJIIIIZZ.LIZ.LIZ);
        C11UI c11ui = c11xaLJIIIIZZ.LIZ;
        if (c11ui.LJJIL == 0) {
            c11ui.LJJIL = System.currentTimeMillis();
        }
        C11WH c11whLIZ = C11WH.LIZ();
        c11whLIZ.getClass();
        if (TextUtils.isEmpty(str) || TextUtils.equals(c11whLIZ.LIZIZ, str)) {
            c11whLIZ.LIZIZ = "";
        }
        final DownloadInfo downloadInfoLJIIL = LJIIL(Downloader.getInstance(C11XO.LIZ()).getSuccessedDownloadInfosWithMimeType("application/vnd.android.package-archive"), str);
        if (downloadInfoLJIIL != null) {
            if (DownloadSetting.obtain(downloadInfoLJIIL.getId()).optInt("no_hide_notification") != 1) {
                DownloadNotificationManager.getInstance().hideNotification(downloadInfoLJIIL.getId());
            }
            final C19550011Tz c19550011TzLJIIIIZZ = C19550011Tz.LJIIIIZZ();
            c19550011TzLJIIIIZZ.LIZ.post(new Runnable() { // from class: X.11Px
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<Object> it = c19550011TzLJIIIIZZ.LIZLLL.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof InterfaceC19539211Pv) {
                            ((InterfaceC19539211Pv) next).onInstalled(downloadInfoLJIIL, str);
                        } else if (next instanceof SoftReference) {
                            SoftReference softReference = (SoftReference) next;
                            if (softReference.get() instanceof InterfaceC19539211Pv) {
                                ((InterfaceC19539211Pv) softReference.get()).onInstalled(downloadInfoLJIIL, str);
                            }
                        }
                    }
                }
            });
            C19529711Me.LIZ(downloadInfoLJIIL);
        } else {
            final C19550011Tz c19550011TzLJIIIIZZ2 = C19550011Tz.LJIIIIZZ();
            final DownloadInfo downloadInfo = null;
            c19550011TzLJIIIIZZ2.LIZ.post(new Runnable() { // from class: X.11Px
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<Object> it = c19550011TzLJIIIIZZ2.LIZLLL.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof InterfaceC19539211Pv) {
                            ((InterfaceC19539211Pv) next).onInstalled(downloadInfo, str);
                        } else if (next instanceof SoftReference) {
                            SoftReference softReference = (SoftReference) next;
                            if (softReference.get() instanceof InterfaceC19539211Pv) {
                                ((InterfaceC19539211Pv) softReference.get()).onInstalled(downloadInfo, str);
                            }
                        }
                    }
                }
            });
        }
    }

    public final void LJIJI(ConcurrentHashMap<Long, C11XA> concurrentHashMap, int i) {
        DownloadInfo downloadInfo;
        int realStatus;
        int i2;
        DownloadInfo downloadInfo2;
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (C11XA c11xa : concurrentHashMap.values()) {
            if (c11xa.LJIJ.get()) {
                if (jCurrentTimeMillis - c11xa.LJ >= DownloadSetting.obtain(c11xa.LJFF).optInt("start_event_expire_hours", 168) * 60 * 60 * 1000) {
                    arrayList.add(Long.valueOf(c11xa.LIZ.LIZ));
                }
            } else {
                int i3 = c11xa.LIZLLL;
                if (i3 == 1) {
                    double dOptDouble = DownloadSetting.obtain(c11xa.LJFF).optDouble("download_failed_finally_hours", 48.0d);
                    if (dOptDouble > 0.0d) {
                        if (System.currentTimeMillis() - c11xa.LJ >= dOptDouble * 60.0d * 60.0d * 1000.0d) {
                            if (!c11xa.LJIJJ.get() && (downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF)) != null && (realStatus = downloadInfo.getRealStatus()) != -3 && realStatus != -4) {
                                if (!DownloadStatus.isDownloading(realStatus) && c11xa.LJIJJ.compareAndSet(false, true)) {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        LJIILJJIL(jSONObject, downloadInfo);
                                        jSONObject.putOpt("download_status", Integer.valueOf(realStatus));
                                        jSONObject.putOpt("fail_status", Integer.valueOf(c11xa.LJIIL));
                                        jSONObject.putOpt("fail_msg", c11xa.LJIILIIL);
                                        jSONObject.put("download_failed_times", c11xa.LJI);
                                        if (downloadInfo.getTotalBytes() > 0) {
                                            jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
                                        }
                                        if (c11xa.LJIILJJIL) {
                                            i2 = 1;
                                        } else {
                                            i2 = 2;
                                        }
                                        jSONObject.put("is_update_download", i2);
                                        C19531211Mt.LIZ.getClass();
                                        AdEventHandler.LJII(c11xa, jSONObject);
                                        C11L4.LIZ.LIZJ(c11xa);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "trySendDownloadFailedFinallyEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    }
                                }
                            }
                        }
                    }
                    if (jCurrentTimeMillis - c11xa.LJ >= DownloadSetting.obtain(c11xa.LJFF).optInt("start_event_expire_hours", 168) * 60 * 60 * 1000) {
                        arrayList.add(Long.valueOf(c11xa.LIZ.LIZ));
                    }
                } else if (i3 == 2) {
                    if (C11ZL.LJJII(c11xa)) {
                        String str = d;
                        C11W1.LJ(str, "trySendAndRefreshAdEvent", "冷启兜底逻辑,检测到有安装完成的任务");
                        c11xa.LJJLIIIJLJLI = 3;
                        String str2 = c11xa.LIZ.LJFF;
                        int i4 = c11xa.LJJIIZ;
                        if (i4 != 4) {
                            i4 = i;
                        }
                        JSONObject jSONObjectLJIIJ = LJIIJ(i4, c11xa, str2);
                        C11ZL.LJJIIJ(jSONObjectLJIIJ, "market_install_finish_source", 4);
                        if (c11xa.LJJIJLIJ != 0) {
                            C11ZL.LJJIIJ(jSONObjectLJIIJ, "market_install_finish_check_duration", Long.valueOf(System.currentTimeMillis() - c11xa.LJJIJLIJ));
                        }
                        if (c11xa.LJIJ.compareAndSet(false, true)) {
                            int i5 = C11Y3.LIZ;
                            if (c11xa.LJJIIZ == 4 && RomUtils.isMiui()) {
                                C11ZL.LJJIIJ(jSONObjectLJIIJ, "enable_applink_sdk", Integer.valueOf(c11xa.LJJLIL ? 1 : 0));
                                C11W1.LJ(str, "handleLink", "需要对小米商店的广播进行解注册");
                            }
                            C19531211Mt.LIZ.getClass();
                            AdEventHandler.LJIIL(c11xa, jSONObjectLJIIJ);
                        }
                        c11xa.LJJJJI = false;
                        C11V2.LIZ.LIZJ(c11xa);
                        C11MO.LIZ(c11xa.LIZ.LIZ);
                        C11UI c11ui = c11xa.LIZ;
                        if (c11ui.LJJIL == 0) {
                            c11ui.LJJIL = System.currentTimeMillis();
                        }
                        arrayList.add(Long.valueOf(c11xa.LIZ.LIZ));
                        if (c11xa.LIZ.LIZ > 0 && (downloadInfo2 = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF)) != null) {
                            C19529711Me.LIZ(downloadInfo2);
                        }
                    } else if (c11xa.LJJJJI && c11xa.LJJIIZ == 4 && i == 1 && !C11ZL.LJJII(c11xa)) {
                        C11W1.LJ(d, "trySendAndRefreshAdEvent", "冷启兜底逻辑,对正在检测中的任务再进行一次检测");
                        C19559311Xo.LIZ.getClass();
                        C19569511ac.LIZIZ(c11xa, true);
                    } else if (jCurrentTimeMillis - c11xa.LJ >= DownloadSetting.obtain(c11xa.LJFF).optInt("finish_event_expire_hours", 168) * 60 * 60 * 1000) {
                        arrayList.add(Long.valueOf(c11xa.LIZ.LIZ));
                    } else if (TextUtils.isEmpty(c11xa.LIZ.LJFF)) {
                        arrayList.add(Long.valueOf(c11xa.LIZ.LIZ));
                    }
                } else {
                    arrayList.add(Long.valueOf(c11xa.LIZ.LIZ));
                }
            }
        }
        C11UL c11ul = C11MF.LIZ;
        synchronized (c11ul) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                arrayList2.add(String.valueOf(jLongValue));
                c11ul.LJ.remove(Long.valueOf(jLongValue));
            }
            C11L3 c11l3 = C11L4.LIZ;
            if (!arrayList2.isEmpty()) {
                C11L7.LIZ.LIZJ(new C11L6(c11l3, arrayList2), true);
            }
        }
    }

    public static void LJI(C11XA c11xa, DownloadInfo downloadInfo, JSONObject jSONObject) throws JSONException {
        boolean z;
        try {
            PackageInfo packageInfo = AppDownloadUtils.getPackageInfo(downloadInfo, new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName()).getFile());
            int i = 1;
            if (packageInfo != null && LJIIIIZZ(packageInfo) != null && TextUtils.equals(LJIIIIZZ(packageInfo), c11xa.LIZ.LJFF)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i = 0;
            }
            jSONObject.putOpt("is_package_same", Integer.valueOf(i));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "checkPackageNameSame", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static JSONObject LJIIJ(int i, C11XA c11xa, String str) {
        int i2;
        int i3;
        String str2;
        AhAttempt ahAttemptFromJson;
        JSONObject jSONObject = new JSONObject();
        try {
            DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF);
            jSONObject.putOpt(Scene.SCENE_SERVICE, Integer.valueOf(i));
            C11XB.LIZ(jSONObject, c11xa.LJFF);
            C11XB.LJIILIIL(c11xa, jSONObject);
            if (c11xa.LJIILJJIL) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.put("is_update_download", i2);
            if (c11xa.LJJJJZI) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.put("install_after_back_app", i3);
            int i4 = c11xa.LJJLIIIJLJLI;
            if (i4 > 0) {
                jSONObject.putOpt("install_finish_send_way", Integer.valueOf(i4));
            }
            if (!TextUtils.isEmpty(c11xa.LJJLIIIJLLLLLLLZ)) {
                jSONObject.putOpt("before_install_failed_codes", c11xa.LJJLIIIJLLLLLLLZ);
            }
            if (c11xa.LJIILLIIL) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "2";
            }
            jSONObject.putOpt("clean_space_install_params", str2);
            jSONObject.putOpt("install_finish_check_loop_sum_time", Long.valueOf(System.currentTimeMillis() - 0));
            String string = null;
            if (downloadInfo != null) {
                LJIILJJIL(jSONObject, downloadInfo);
                try {
                    jSONObject.put("uninstall_resume_count", downloadInfo.getUninstallResumeCount());
                    if (c11xa.LJIIIZ > 0) {
                        jSONObject.put("install_time", System.currentTimeMillis() - c11xa.LJIIIZ);
                    }
                    if (c11xa.LJIIJ > 0) {
                        jSONObject.putOpt("real_install_time", Long.valueOf(System.currentTimeMillis() - c11xa.LJIIJ));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "generateInstallFinishEventParams", "java/lang/Throwable", ProfileManager.VERSION);
                }
                String string2 = DownloadUtils.getString(downloadInfo.getTempCacheData().get("ah_attempt"), null);
                if (!TextUtils.isEmpty(string2) && (ahAttemptFromJson = AhAttempt.fromJson(string2)) != null) {
                    ahAttemptFromJson.appendJSONObject(jSONObject);
                }
            }
            int iLIZIZ = LIZIZ(c11xa, downloadInfo, str, jSONObject);
            jSONObject.put("fail_status", iLIZIZ);
            if (iLIZIZ == 3000) {
                jSONObject.put("hijack", 2);
            } else if (iLIZIZ != 3001) {
                jSONObject.put("hijack", 1);
            } else {
                jSONObject.put("hijack", 0);
            }
            PackageManager packageManager = C11XO.LIZ().getPackageManager();
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, AppDownloadUtils.getPackageInfoFlag());
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                string = packageManager.getApplicationLabel(applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo).toString();
            }
            if (!TextUtils.isEmpty(string)) {
                jSONObject.put("installed_app_name", string);
            }
            int i5 = c11xa.LJJLIIIJJI + 1;
            c11xa.LJJLIIIJJI = i5;
            jSONObject.put("install_failed_send_count", i5);
            return jSONObject;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "generateInstallFinishEventParams", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            return jSONObject;
        }
    }

    public static int LIZIZ(C11XA c11xa, DownloadInfo downloadInfo, String str, JSONObject jSONObject) {
        int iCheckMd5;
        Context contextLIZ = C11XO.LIZ();
        if (contextLIZ == null) {
            return 3001;
        }
        int apkFileVersionCode = AppDownloadUtils.getApkFileVersionCode(contextLIZ, downloadInfo);
        int iLJIJJLI = C11ZL.LJIJJLI(C11XO.LIZ(), str);
        if (apkFileVersionCode > 0 && iLJIJJLI > 0 && apkFileVersionCode != iLJIJJLI) {
            if (iLJIJJLI > apkFileVersionCode) {
                return 3011;
            }
            return 3010;
        }
        if (DownloadSetting.obtain(c11xa.LJFF).optInt("install_finish_check_ttmd5", 1) == 1) {
            String str2 = null;
            String string = KevaSpAopHook.getSharedPreferences(contextLIZ, "sp_game_promote_ttdownloader_md5", 0).getString(String.valueOf(c11xa.LIZ.LIZ), null);
            if (TextUtils.isEmpty(string) && downloadInfo != null) {
                string = C11LB.LIZ(downloadInfo.getTargetFilePath());
            }
            if (!TextUtils.isEmpty(str)) {
                try {
                    ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(C11XO.LIZ().getPackageManager(), str, 0);
                    if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                        str2 = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.sourceDir;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ut.AntiHijackUtils", "getApkFilePath", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                iCheckMd5 = 5;
            } else {
                iCheckMd5 = TTMd5.checkMd5(string, new File(str2));
            }
            try {
                jSONObject.put("ttmd5_status", iCheckMd5);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "checkApkHijack", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (iCheckMd5 == 0) {
                return 3000;
            }
            if (iCheckMd5 == 1) {
                return 3002;
            }
        }
        return 3001;
    }

    public final void LJIILLIIL(DownloadInfo downloadInfo, final C11XA c11xa, int i, BaseException baseException) {
        long jMax;
        JSONObject jSONObjectLJIIIZ;
        if (downloadInfo != null) {
            LJ();
            if (c11xa.LJJIJIIJIL == 0) {
                c11xa.LJIIJ = System.currentTimeMillis();
            }
            c11xa.LJJIJIIJIL++;
            final C19550011Tz c19550011TzLJIIIIZZ = C19550011Tz.LJIIIIZZ();
            c19550011TzLJIIIIZZ.LIZ.post(new Runnable() { // from class: X.11Q1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<InterfaceC19539611Pz> listLJII = C19550011Tz.LJII(c11xa);
                    if (listLJII != null) {
                        Iterator it = ((ArrayList) listLJII).iterator();
                        while (it.hasNext()) {
                            InterfaceC19539611Pz interfaceC19539611Pz = (InterfaceC19539611Pz) it.next();
                            C11XA c11xa2 = c11xa;
                            if (c11xa2.LIZ.LJIJ && c11xa2.LJIIIZ == 1) {
                                c19550011TzLJIIIIZZ.getClass();
                                interfaceC19539611Pz.LIZLLL(C19550011Tz.LJI(c11xa2), 1);
                            } else {
                                c19550011TzLJIIIIZZ.getClass();
                                interfaceC19539611Pz.LIZLLL(C19550011Tz.LJI(c11xa2), 0);
                            }
                        }
                    }
                }
            });
            long jCurrentTimeMillis = System.currentTimeMillis();
            c11xa.LJIIIZ = jCurrentTimeMillis;
            c11xa.LJJJJ = C11ZL.LJIIL(Environment.getDataDirectory(), -1L);
            if (i != 2000) {
                jMax = 2000;
            } else {
                long jOptLong = DownloadSetting.obtain(downloadInfo.getId()).optLong("check_install_failed_delay_time", 120000L);
                if (jOptLong < 0) {
                    return;
                } else {
                    jMax = Math.max(jOptLong, 30000L);
                }
            }
            if (C11YS.LJIILJJIL(c11xa.LIZ) && DownloadSetting.obtain(downloadInfo.getId()).optInt("check_install_correct", 1) == 1) {
                C11X9 c11x9LJIILIIL = LJIILIIL();
                c11x9LJIILIIL.getClass();
                if (!c11xa.LJJJJIZL) {
                    c11xa.LJJJJIZL = true;
                    c11xa.LJJLIIIJ = jCurrentTimeMillis;
                    C11MM c11mm = C11MN.LIZ;
                    c11mm.getClass();
                    String strValueOf = String.valueOf(c11xa.LIZ.LIZ);
                    if (!c11mm.LIZ.containsKey(strValueOf)) {
                        c11mm.LIZ.put(strValueOf, String.valueOf(c11xa.LJJLIIIJ));
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(c11mm.LIZ));
                    C19569611ad c19569611ad = C11L7.LIZ;
                    c19569611ad.LIZLLL(new C11L8(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), false);
                    if (!c11xa.LJIJJLI.get()) {
                        long jOptLong2 = C11X4.LJIILIIL(c11xa).optLong("check_install_correct_delay_time", 1800000L);
                        if (jOptLong2 == 1800000 && (jSONObjectLJIIIZ = C11X4.LJIIIZ()) != null) {
                            jOptLong2 = jSONObjectLJIIIZ.optLong("check_install_correct_delay_time", 1800000L);
                        }
                        C19551211Ul c19551211Ul = new C19551211Ul(c11x9LJIILIIL, c11xa, i);
                        c19569611ad.LJ(c19551211Ul, jOptLong2);
                        c11x9LJIILIIL.c = c19551211Ul;
                    }
                }
            }
            RunnableC19553311Vg runnableC19553311Vg = new RunnableC19553311Vg(c11xa.LIZ.LIZ, downloadInfo.getId(), jCurrentTimeMillis, i, baseException);
            C11L7.LIZ.LJ(runnableC19553311Vg, jMax);
            this.b = runnableC19553311Vg;
            C11L4.LIZ.LIZJ(c11xa);
        }
    }

    public final void LJIJJ(DownloadInfo downloadInfo, long j, long j2, long j3, long j4, long j5, boolean z) throws JSONException {
        C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
        int i = 1;
        if (c11xaLJI == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "trySendClearSpaceEvent nativeModel null");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("space_before", Double.valueOf(j / 1048576.0d));
            jSONObject.putOpt("space_cleaned", Double.valueOf((j2 - j) / 1048576.0d));
            jSONObject.putOpt("clean_up_time_cost", Long.valueOf(j4));
            if (!z) {
                i = 0;
            }
            jSONObject.putOpt("is_download_restarted", Integer.valueOf(i));
            jSONObject.putOpt("byte_required", Long.valueOf(j3));
            jSONObject.putOpt("byte_required_after", Double.valueOf((j3 - j2) / 1048576.0d));
            jSONObject.putOpt("clear_sleep_time", Long.valueOf(j5));
            C11XB.LJIIJ(downloadInfo, jSONObject);
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIILJJIL(0, c11xaLJI, "cleanup", jSONObject);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "trySendClearSpaceEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
