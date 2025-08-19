package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.addownload.compliance.OriginUrlCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.util.HarmonyUtils;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.NetTrafficManager;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11XC, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XC {
    public static void LIZIZ(JSONObject jSONObject) throws JSONException {
        try {
            jSONObject.putOpt("harmony_api_version", HarmonyUtils.getHarmonyApiVersion());
            jSONObject.putOpt("harmony_release_type", HarmonyUtils.getHarmonyReleaseType());
            jSONObject.putOpt("harmony_build_version", HarmonyUtils.getHarmonyBuildVersion());
            jSONObject.putOpt("harmony_version", HarmonyUtils.getHarmonyVersion());
            jSONObject.putOpt("harmony_display_version", HarmonyUtils.getHarmonyDisplayVersion());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "appendMetricHarmonyOsInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(JSONObject jSONObject) throws JSONException {
        int i;
        int i2;
        int i3;
        try {
            int i4 = 1;
            if (HarmonyUtils.isPureEnhancedModeOpened(C11XO.LIZ())) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.putOpt("harmony_pure_mode", Integer.valueOf(i));
            if (HarmonyUtils.checkPureModeEnabled()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.putOpt("harmony_pure_mode_enable", Integer.valueOf(i2));
            if (HarmonyUtils.isPureEnhancedModeOpened(C11XO.LIZ())) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.putOpt("harmony_pure_enhanced_mode", Integer.valueOf(i3));
            if (!HarmonyUtils.checkPureEnhancedModeEnabled()) {
                i4 = 2;
            }
            jSONObject.putOpt("harmony_pure_enhanced_mode_enable", Integer.valueOf(i4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "appendCategoryHarmonyOsInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static JSONObject LIZJ(DownloadInfo downloadInfo) {
        int i;
        int i2;
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo != null) {
            try {
                jSONObject.putOpt("network_quality", downloadInfo.getNetworkQuality());
                jSONObject.putOpt("download_status", Integer.valueOf(downloadInfo.getRealStatus()));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "getClickCommonCategoryJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject;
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
        jSONObject.putOpt("download_click_type", Integer.valueOf(i2));
        if (!DownloadUtils.isWifi(C11XO.LIZ())) {
            i3 = 2;
        }
        jSONObject.putOpt("network_is_wifi", Integer.valueOf(i3));
        return jSONObject;
    }

    public static JSONObject LIZLLL(DownloadInfo downloadInfo) {
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo != null) {
            try {
                jSONObject.putOpt("total_bytes", Long.valueOf(downloadInfo.getTotalBytes()));
                jSONObject.putOpt("cur_bytes", Long.valueOf(downloadInfo.getCurBytes()));
                jSONObject.putOpt("app_name", downloadInfo.getTitle());
                jSONObject.putOpt("save_path", downloadInfo.getSavePath());
                jSONObject.putOpt("file_name", downloadInfo.getName());
                C11XA c11xaLJII = C11MF.LIZ.LJII(downloadInfo.getId());
                if (c11xaLJII != null) {
                    jSONObject.putOpt("click_download_time", Long.valueOf(c11xaLJII.LJJIJ));
                    jSONObject.putOpt("click_download_size", Long.valueOf(c11xaLJII.LJJIJIIJI));
                    return jSONObject;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "getClickCommonMetricJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public static JSONObject LJ(DownloadInfo downloadInfo) {
        int i;
        int i2;
        int i3;
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("network_quality", downloadInfo.getNetworkQuality());
            jSONObject.put("current_network_quality", NetTrafficManager.getInstance().getCurrentNetworkQuality().name());
            int i4 = 0;
            int i5 = 1;
            if (downloadInfo.isOnlyWifi()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("network_is_wifi", i);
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
            if (downloadInfo.isBackUpUrlUsed()) {
                i4 = 1;
            }
            jSONObject.put("backup_url_used", i4);
            jSONObject.put("need_independent_process", downloadInfo.isNeedIndependentProcess() ? 1 : 0);
            jSONObject.put("mime_type", downloadInfo.getMimeType());
            if (!DownloadUtils.isNetworkConnected(C11XO.LIZ())) {
                i5 = 2;
            }
            jSONObject.put("network_quality", i5);
            jSONObject.put("status_code", downloadInfo.getHttpStatusCode());
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.ev.SlardarEventHandler", "getDownloadCommonCategoryJson", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public static JSONObject LJFF(DownloadInfo downloadInfo) {
        JSONObject jSONObject = new JSONObject();
        if (downloadInfo == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("download_id", downloadInfo.getId());
            jSONObject.put("name", downloadInfo.getName());
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            jSONObject.put("retry_count", downloadInfo.getRetryCount());
            jSONObject.put("cur_retry_time", downloadInfo.getCurRetryTime());
            jSONObject.put("total_retry_count", downloadInfo.getTotalRetryCount());
            jSONObject.put("cur_retry_time_in_total", downloadInfo.getCurRetryTimeInTotal());
            jSONObject.put("clear_space_restart_times", C19529711Me.LIZIZ().LIZJ(downloadInfo.getUrl()));
            jSONObject.put("real_download_time", downloadInfo.getRealDownloadTime());
            jSONObject.put("first_speed_time", downloadInfo.getFirstSpeedTime());
            jSONObject.put("all_connect_time", downloadInfo.getAllConnectTime());
            jSONObject.put("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            jSONObject.put("download_time", downloadInfo.getRealDownloadTime() + downloadInfo.getAllConnectTime() + downloadInfo.getDownloadPrepareTime());
            jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
            jSONObject.put("expect_file_length", downloadInfo.getExpectFileLength());
            jSONObject.put("retry_schedule_count", downloadInfo.getRetryScheduleCount());
            double curBytes = downloadInfo.getCurBytes() / 1048576.0d;
            double realDownloadTime = downloadInfo.getRealDownloadTime() / 1000.0d;
            if (curBytes > 0.0d && realDownloadTime > 0.0d) {
                double d = curBytes / realDownloadTime;
                try {
                    jSONObject.put("download_speed", d);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "getDownloadCommonMetricJson", "java/lang/Exception", ProfileManager.VERSION);
                }
                Logger.d("SlardarEventHandler", "download speed : " + d + "MB/s");
            }
            long jLJIILL = C11ZL.LJIILL();
            jSONObject.put("available_space", DownloadUtils.getReportableSpaceMB(jLJIILL));
            long totalBytes = downloadInfo.getTotalBytes();
            double d2 = totalBytes;
            jSONObject.put("apk_size", d2 / 1048576.0d);
            if (jLJIILL > 0 && totalBytes > 0) {
                jSONObject.put("available_space_ratio", jLJIILL / d2);
                return jSONObject;
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ev.SlardarEventHandler", "getDownloadCommonMetricJson", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return jSONObject;
    }

    public static void LJII(String str, long j) {
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        if (c11xaLJFF != null) {
            LJI(str, null, null, c11xaLJFF);
        }
    }

    public static void LJIIIIZZ(C11XA c11xa, DownloadInfo downloadInfo, JSONObject jSONObject) {
        JSONObject jSONObjectLJ = LJ(downloadInfo);
        JSONObject jSONObjectLJFF = LJFF(downloadInfo);
        try {
            jSONObjectLJ.putOpt("permission_notification", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "permission_notification")));
            jSONObjectLJ.putOpt("network_is_wifi", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "network_is_wifi")));
            jSONObjectLJ.putOpt("fail_status", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "fail_status")));
            jSONObjectLJ.putOpt("has_send_download_failed_finally", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "has_send_download_failed_finally")));
            jSONObjectLJ.putOpt("is_patch_apply_handled", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_patch_apply_handled")));
            jSONObjectLJ.putOpt("origin_mime_type", JSONObjectProtectorUtils.getString(jSONObject, "origin_mime_type"));
            jSONObjectLJ.putOpt("is_update_download", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "is_update_download")));
            jSONObjectLJFF.putOpt("app_name", JSONObjectProtectorUtils.getString(jSONObject, "app_name"));
            jSONObjectLJFF.putOpt("save_path", JSONObjectProtectorUtils.getString(jSONObject, "save_path"));
            jSONObjectLJFF.putOpt("file_name", JSONObjectProtectorUtils.getString(jSONObject, "file_name"));
            jSONObjectLJFF.putOpt("click_download_time", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "click_download_time")));
            jSONObjectLJFF.putOpt("click_download_size", Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, "click_download_size")));
            jSONObjectLJFF.putOpt("fail_msg", JSONObjectProtectorUtils.getString(jSONObject, "fail_msg"));
            jSONObjectLJFF.putOpt("download_failed_times", Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "download_failed_times")));
            jSONObjectLJFF.putOpt("download_percent", Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, "download_percent")));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "sendSlardarDownloadFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJI("download_failed", jSONObjectLJ, jSONObjectLJFF, c11xa);
    }

    public static void LJI(String str, JSONObject jSONObject, JSONObject jSONObject2, C11XA c11xa) {
        int i;
        int i2;
        JSONObject[] jSONObjectArr = new JSONObject[2];
        jSONObjectArr[0] = jSONObject;
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        JSONObject jSONObject3 = new JSONObject();
        try {
            C11UP.LIZ(c11xa.LIZ.LJIIIZ, jSONObject3);
            C11UP.LIZ(c11xa.LIZIZ.LJIILIIL, jSONObject3);
            jSONObject3.putOpt("android_int", Integer.valueOf(Build.VERSION.SDK_INT));
            if (c11xa.LIZJ.LIZIZ == 4) {
                i = 5;
            } else {
                i = c11xa.LIZ.LJJJIL;
            }
            jSONObject3.putOpt("funnel_type", Integer.valueOf(i));
            jSONObject3.putOpt("os", RomUtils.getOs());
            jSONObject3.putOpt("call_scene", Integer.valueOf(c11xa.LIZ.LJJIJIL));
            jSONObject3.putOpt("download_scene", Integer.valueOf(c11xa.LIZIZ.LJIIIIZZ));
            jSONObject3.putOpt("download_mode", Integer.valueOf(c11xa.LIZJ.LIZIZ));
            if (c11pa != null && c11pa.getTTDownloaderAdSettings().length() > 0) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject3.putOpt("settings_enable", Integer.valueOf(i2));
            C11XI.LIZ.getClass();
            jSONObject3.putOpt("enable_ad_runtime", Boolean.valueOf(C11XI.LJ.get()));
            c11xa.LIZIZ();
            jSONObject3.putOpt("biz_type", c11xa.LIZIZ().LIZ);
            jSONObject3.putOpt("appstore_permit", Integer.valueOf(c11xa.LIZIZ().LIZLLL));
            jSONObject3.putOpt("download_uniform", Integer.valueOf(c11xa.LIZIZ().LIZJ));
            if (RomUtils.isHarmony()) {
                LIZ(jSONObject3);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.ev.SlardarEventHandler", "getBaseCategoryJson", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "getBaseCategoryJson");
        }
        jSONObjectArr[1] = jSONObject3;
        JSONObject jSONObjectLIZLLL = C11UP.LIZLLL(jSONObjectArr);
        JSONObject[] jSONObjectArr2 = new JSONObject[2];
        jSONObjectArr2[0] = jSONObject2;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.putOpt("download_url", c11xa.LIZ.LJIIJ);
            jSONObject4.putOpt(Constants.PACKAGE_NAME, c11xa.LIZ.LJFF);
            jSONObject4.putOpt("rom_name", RomUtils.getName());
            jSONObject4.putOpt("rom_version", RomUtils.getVersion());
            c11xa.LIZIZ();
            jSONObject4.putOpt("id", Long.valueOf(c11xa.LIZ.LIZ));
            String originUrl = OriginUrlCache.getInstance().getOriginUrl(c11xa.LIZ.LJIIJ);
            if (!TextUtils.isEmpty(originUrl)) {
                jSONObject4.putOpt("origin_url", originUrl);
            }
            if (RomUtils.isHarmony()) {
                LIZIZ(jSONObject4);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.ev.SlardarEventHandler", "getBaseMetricJson", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e2, "getBaseMetricJson");
        }
        jSONObjectArr2[1] = jSONObject4;
        JSONObject jSONObjectLIZLLL2 = C11UP.LIZLLL(jSONObjectArr2);
        InterfaceC19559411Xp interfaceC19559411Xp = (InterfaceC19559411Xp) C19565611Zz.LIZIZ(InterfaceC19559411Xp.class);
        if (interfaceC19559411Xp != null) {
            interfaceC19559411Xp.LIZ(str, jSONObjectLIZLLL, jSONObjectLIZLLL2);
        }
    }
}
