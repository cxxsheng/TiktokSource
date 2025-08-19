package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.addownload.compliance.OriginUrlCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AppUtils;
import com.ss.android.socialbase.appdownloader.util.AnUtils;
import com.ss.android.socialbase.appdownloader.util.HarmonyUtils;
import com.ss.android.socialbase.appdownloader.util.MIUIUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11XB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XB {
    public static final String LIZ = C11XB.class.getSimpleName();

    public static void LJ(JSONObject jSONObject) {
        try {
            jSONObject.putOpt("sdk_name", "download_ad");
            jSONObject.putOpt("sdk_version", "1.2.20");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendDownloadSdkBasicInfo", "org/json/JSONException", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendDownloadSdkBasicInfo", e.getMessage());
        }
    }

    public static void LJIIJJI(JSONObject jSONObject) {
        int i;
        try {
            int pureModeState = MIUIUtils.readPureModeState(C11XO.LIZ());
            int i2 = 2;
            if (pureModeState == 1) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("pure_mode", Integer.valueOf(i));
            if (pureModeState != -1) {
                i2 = 1;
            }
            jSONObject.putOpt("pure_mode_enable", Integer.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendMIUIPureModeInfo", "java/lang/Exception", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendMIUIPureModeInfo", e.getMessage());
        }
    }

    public static void LIZIZ(JSONObject jSONObject) throws JSONException {
        C11XK appUserInfo;
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        InterfaceC19555211Vz interfaceC19555211Vz = (InterfaceC19555211Vz) C19565611Zz.LIZIZ(InterfaceC19555211Vz.class);
        if (interfaceC19555211Vz != null && (appUserInfo = interfaceC19555211Vz.getAppUserInfo()) != null) {
            try {
                jSONObject.putOpt("ttdownloader_app_name", appUserInfo.LIZ);
                jSONObject.putOpt("ttdownloader_app_id", appUserInfo.LIZIZ);
                jSONObject.putOpt("ttdownloader_app_channel", appUserInfo.LIZJ);
                jSONObject.putOpt("ttdownloader_app_version", appUserInfo.LIZLLL);
                jSONObject.putOpt("ttdownloader_app_version_code", appUserInfo.LJ);
                jSONObject.putOpt("ttdownloader_app_package_name", C11XO.LIZ().getPackageName());
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendAppInfoForUserEvents", "org/json/JSONException", ProfileManager.VERSION);
                C11W1.LJFF(LIZ, "appendAppInfoForUserEvents", e.getMessage());
                return;
            }
        }
        C1303280juV.LIZ.getClass();
        C19555011Vx.LJ(false, true, "未获取到用户信息,无法进行相应的信息上报");
    }

    public static void LJFF(JSONObject jSONObject) {
        try {
            jSONObject.putOpt("downloading_num", Integer.valueOf(C11YR.LIZ.size()));
            jSONObject.putOpt("waiting_num", Integer.valueOf(C11YR.LIZIZ.size()));
            jSONObject.putOpt("failed_num", Integer.valueOf(C11YR.LIZLLL.get()));
            jSONObject.putOpt("manual_paused_num", Integer.valueOf(C11YR.LIZJ.get()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendDownloadTaskManagerInfo", "java/lang/Exception", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendDownloadTaskManagerInfo", e.getMessage());
        }
    }

    public static void LJII(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        boolean z;
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        InterfaceC19555211Vz interfaceC19555211Vz = (InterfaceC19555211Vz) C19565611Zz.LIZIZ(InterfaceC19555211Vz.class);
        boolean z2 = true;
        if (interfaceC19555211Vz == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(false, true, "未获取到宿主注入的用户相关信息,相关属性无法上报");
            return;
        }
        C11XK appUserInfo = interfaceC19555211Vz.getAppUserInfo();
        String str4 = "0";
        if (appUserInfo == null) {
            str = "0";
        } else {
            try {
                str = appUserInfo.LJFF;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendExtraUserInfo", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        jSONObject.putOpt("user_id", str);
        if (appUserInfo == null) {
            str2 = "0";
        } else {
            str2 = appUserInfo.LJIIIZ;
        }
        jSONObject.putOpt("sec_user_id", str2);
        if (appUserInfo == null) {
            str3 = "0";
        } else {
            str3 = appUserInfo.LJII;
        }
        jSONObject.putOpt("unique_user_id", str3);
        if (appUserInfo != null) {
            str4 = appUserInfo.LJI;
        }
        jSONObject.putOpt("device_id", str4);
        if (appUserInfo != null && appUserInfo.LJIIIIZZ) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.putOpt("has_bound_phone", Boolean.valueOf(z));
        if (appUserInfo == null || !appUserInfo.LJIIJ) {
            z2 = false;
        }
        jSONObject.putOpt("has_login", Boolean.valueOf(z2));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(org.json.JSONObject r6) {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.getMarketPackageName()
            java.lang.String r4 = "\\."
            java.lang.String r3 = "_"
            java.lang.String r0 = r0.replaceAll(r4, r3)
            r1.append(r0)
            java.lang.String r0 = "_versionCode"
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.content.Context r1 = X.C11XO.LIZ()
            java.lang.String r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.getMarketPackageName()
            int r0 = X.C11ZL.LJIJJLI(r1, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            X.C11ZL.LJJIIJ(r6, r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = com.ss.android.socialbase.appdownloader.util.RomUtils.getMarketPackageName()
            java.lang.String r0 = r0.replaceAll(r4, r3)
            r1.append(r0)
            java.lang.String r0 = "_versionName"
            r1.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.content.Context r1 = X.C11XO.LIZ()
            java.lang.String r2 = com.ss.android.socialbase.appdownloader.util.RomUtils.getMarketPackageName()
            if (r1 == 0) goto L71
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L71
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L65
            r0 = 0
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r2, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L65
            if (r0 == 0) goto L71
            java.lang.String r0 = r0.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L65
            goto L73
        L65:
            r4 = move-exception
            java.lang.String r3 = "android/content/pm/PackageManager$NameNotFoundException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.do.ut.ToolUtils"
            java.lang.String r0 = "gvena"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L71:
            java.lang.String r0 = ""
        L73:
            X.C11ZL.LJJIIJ(r6, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11XB.LJIIL(org.json.JSONObject):void");
    }

    public static void LJIILJJIL(JSONObject jSONObject) {
        try {
            if (!RomUtils.isMiui()) {
                jSONObject.putOpt("pure_mode", 4);
                jSONObject.putOpt("pure_mode_enable", 4);
            }
            jSONObject.putOpt("pure_enhanced_mode", 4);
            jSONObject.putOpt("pure_enhanced_mode_enable", 4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendPureModeSupportInfo", "java/lang/Exception", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendPureModeSupportInfo", e.getMessage());
        }
    }

    public static void LJIIIZ(JSONObject jSONObject) {
        int i;
        int i2;
        int i3;
        try {
            jSONObject.putOpt("harmony_api_version", HarmonyUtils.getHarmonyApiVersion());
            jSONObject.putOpt("harmony_release_type", HarmonyUtils.getHarmonyReleaseType());
            jSONObject.putOpt("harmony_build_version", HarmonyUtils.getHarmonyBuildVersion());
            int i4 = 1;
            if (HarmonyUtils.isPureModeOpened(C11XO.LIZ())) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("pure_mode", Integer.valueOf(i));
            if (HarmonyUtils.checkPureModeEnabled()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.putOpt("pure_mode_enable", Integer.valueOf(i2));
            jSONObject.putOpt("harmony_version", HarmonyUtils.getHarmonyVersion());
            if (HarmonyUtils.isPureEnhancedModeOpened(C11XO.LIZ())) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.putOpt("pure_enhanced_mode", Integer.valueOf(i3));
            if (!HarmonyUtils.checkPureEnhancedModeEnabled()) {
                i4 = 2;
            }
            jSONObject.putOpt("pure_enhanced_mode_enable", Integer.valueOf(i4));
            jSONObject.putOpt("harmony_display_version", HarmonyUtils.getHarmonyDisplayVersion());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendHarmonyOsInfo", "java/lang/Exception", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendHarmonyOsInfo", e.getMessage());
        }
    }

    public static void LJI(String str, JSONObject jSONObject) {
        try {
            jSONObject.put("download_web_url", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendDownloadWebUrl", "java/lang/Exception", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendDownloadWebUrl", e.getMessage());
        }
    }

    public static void LJIIIIZZ(C11XA c11xa, JSONObject jSONObject) {
        int i;
        try {
            C11XF c11xf = c11xa.LIZIZ;
            if (c11xf.LJIILL) {
                if (c11xf.LJIILLIIL == null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (c11xf.LJIILLIIL == null) {
                i = 3;
            } else {
                i = 4;
            }
            jSONObject.putOpt("show_pkg_info_type", Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendFeedPkgInfo", "java/lang/Exception", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendFeedPkgInfo", e.getMessage());
        }
    }

    public static void LIZ(JSONObject jSONObject, int i) {
        int i2;
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = DownloadSetting.obtain(i).optJSONArray("ah_report_config");
        if (jSONArrayOptJSONArray != null) {
            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i3);
                    AppUtils.AppInfo appInfoQueryPackageInfo = AnUtils.queryPackageInfo(string);
                    if (appInfoQueryPackageInfo != null) {
                        jSONObject.put(string.replaceAll("\\.", "_"), appInfoQueryPackageInfo.getVersionCode() + "_" + appInfoQueryPackageInfo.getVersionName());
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.do.ut.EventAppendUtils", "appendAhExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
        try {
            if (AhUtils.isUnknownSourceEnabled(DownloadComponentManager.getAppContext())) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.put("is_unknown_source_enabled", i2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.do.ut.EventAppendUtils", "appendAhExtraInfo", "java/lang/Throwable", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendAhExtraInfo", th2.getMessage());
        }
    }

    public static void LIZJ(C11XA c11xa, JSONObject jSONObject) {
        try {
            jSONObject.putOpt("id", Long.valueOf(c11xa.LIZ.LIZ));
            jSONObject.putOpt("biz_type", c11xa.LIZIZ().LIZ);
            jSONObject.putOpt("appstore_permit", Integer.valueOf(c11xa.LIZIZ().LIZLLL));
            jSONObject.putOpt("download_uniform", Integer.valueOf(c11xa.LIZIZ().LIZJ));
            String originUrl = OriginUrlCache.getInstance().getOriginUrl(c11xa.LIZ.LJIIJ);
            if (!TextUtils.isEmpty(originUrl)) {
                jSONObject.putOpt("origin_url", originUrl);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendComplianceInfo", "java/lang/Exception", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendComplianceInfo", e.getMessage());
        }
    }

    public static void LIZLLL(C11XA c11xa, JSONObject jSONObject) {
        int i;
        int i2;
        try {
            C11XI.LIZ.getClass();
            int i3 = 1;
            if (C11XI.LIZLLL.get()) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("enable_ad_runtime_event", Integer.valueOf(i));
            if (c11xa.LJLIIL) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.putOpt("ad_segment_download_switch", Integer.valueOf(i2));
            if (!c11xa.LJLIL) {
                i3 = 2;
            }
            jSONObject.putOpt("enable_download_chain_process_opt", Integer.valueOf(i3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendDownloadKeyStrategyInfo", "org/json/JSONException", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendDownloadKeyStrategyInfo", e.getMessage());
        }
    }

    public static void LJIILIIL(C11XA c11xa, JSONObject jSONObject) {
        if (c11xa == null) {
            return;
        }
        try {
            C11UI c11ui = c11xa.LIZ;
            DownloadSetting downloadSettingObtain = DownloadSetting.obtain(c11ui.LJIJJ);
            String str = c11ui.LJIILJJIL;
            int i = 1;
            if (downloadSettingObtain == null || downloadSettingObtain.optInt("apk_update_handler_enable", 1) != 1 || !"application/ttpatch".equals(str)) {
                i = 0;
            }
            jSONObject.put("is_patch_apply_handled", i);
            jSONObject.putOpt("download_mode", Integer.valueOf(c11xa.LIZJ.LIZIZ));
            jSONObject.put("origin_mime_type", c11xa.LIZ.LJIILJJIL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.ut.EventAppendUtils", "appendPatchApplyArgJson", "java/lang/Throwable", ProfileManager.VERSION);
            C11W1.LJFF(LIZ, "appendPatchApplyArgJson", th.getMessage());
        }
    }

    public static void LJIILL(C11XA c11xa, JSONObject jSONObject) {
        if (c11xa != null) {
            try {
                jSONObject.putOpt("is_package_download_from_rollback", Boolean.valueOf(c11xa.LJJLL));
                jSONObject.putOpt("package_download_rollback_scene", Integer.valueOf(c11xa.LJJZ));
                jSONObject.putOpt("jump_rollback_landing_page_result", Boolean.valueOf(c11xa.LJJZZI));
                jSONObject.putOpt("market_download_off_shelf", Boolean.valueOf(c11xa.LJJZZIII));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendRollbackPackageDownloadInfo", "org/json/JSONException", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e, "补充兜底渠道包下载场景信息时，json解析异常");
            }
        }
    }

    public static void LJIIJ(DownloadInfo downloadInfo, JSONObject jSONObject) {
        int i;
        int i2;
        if (downloadInfo != null) {
            try {
                jSONObject.putOpt("total_bytes", Long.valueOf(downloadInfo.getTotalBytes()));
                jSONObject.putOpt("cur_bytes", Long.valueOf(downloadInfo.getCurBytes()));
                jSONObject.putOpt("app_name", downloadInfo.getTitle());
                jSONObject.putOpt("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.putOpt("save_path", downloadInfo.getSavePath());
                jSONObject.putOpt("file_name", downloadInfo.getName());
                jSONObject.putOpt("download_status", Integer.valueOf(downloadInfo.getRealStatus()));
                C11XA c11xaLJII = C11MF.LIZ.LJII(downloadInfo.getId());
                if (c11xaLJII != null) {
                    jSONObject.putOpt("click_download_time", Long.valueOf(c11xaLJII.LJJIJ));
                    jSONObject.putOpt("click_download_size", Long.valueOf(c11xaLJII.LJJIJIIJI));
                }
                jSONObject.putOpt("redirect_partial_url", downloadInfo.getRedirectPartialUrlResults());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.EventAppendUtils", "appendInfoJson", "java/lang/Exception", ProfileManager.VERSION);
                C11W1.LJFF(LIZ, "appendInfoJson", e.getMessage());
                return;
            }
        }
        int i3 = 1;
        if (C19549511Tu.LIZ()) {
            i = 1;
        } else {
            i = 2;
        }
        jSONObject.putOpt("permission_notification", Integer.valueOf(i));
        if (DownloadUtils.isNetworkConnected(C11XO.LIZ())) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        jSONObject.putOpt("network_available", Integer.valueOf(i2));
        if (!DownloadUtils.isWifi(C11XO.LIZ())) {
            i3 = 2;
        }
        jSONObject.putOpt("network_is_wifi", Integer.valueOf(i3));
    }
}
