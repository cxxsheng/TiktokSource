package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.apibean.LunaComplianceInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaNotificationErrorType;
import com.ss.android.ugc.aweme.dsp.download.LunaNotificationType;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallScene;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallType;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.12OC, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_cold_start_apk_cache", String.valueOf(LunaDownloadUtils.LIZLLL ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("is_cold_start_cache", String.valueOf(LunaDownloadUtils.LIZJ ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("cold_start_cache_size", LunaDownloadUtils.LJ);
        eventMapBuilderNewBuilder.appendParam("is_install_luna", String.valueOf(GuideUseLunaUtils.LJIL(false) ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("can_reuse", String.valueOf(LunaDownloadUtils.LJFF ? 1 : 0));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cold_start_luna_download_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logColdStartLunaDownloadInfo", "()V", "0");
    }

    public static void LJIIIIZZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C12OY.LIZ().getClass();
    }

    public static void LJIILJJIL(BaseException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("session_install_error_code", error.getErrorCode());
        eventMapBuilderNewBuilder.appendParam("session_install_error_msg", error.getErrorMessage());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_session_install_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logSessionInstallError", "(Lcom/ss/android/socialbase/downloader/exception/BaseException;)V", "0");
    }

    public static void LIZ(String displayProgress, EventMapBuilder eventMapBuilder) {
        long realDownloadTime;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(displayProgress, "displayProgress");
        eventMapBuilder.appendParam("download_pct", displayProgress);
        String str = C12P2.LIZ;
        DownloadInfo downloadInfoLIZLLL = C12P2.LIZLLL();
        if (downloadInfoLIZLLL != null) {
            realDownloadTime = downloadInfoLIZLLL.getRealDownloadTime();
        } else {
            realDownloadTime = 0;
        }
        eventMapBuilder.appendParam("download_duration", String.valueOf(realDownloadTime / 1000));
    }

    public static void LIZIZ(C2196311Aqo c2196311Aqo, String displayProgress) {
        long realDownloadTime;
        Intrinsics.checkNotNullParameter(c2196311Aqo, "<this>");
        Intrinsics.checkNotNullParameter(displayProgress, "displayProgress");
        if (c2196311Aqo.LJIIIZ == null) {
            c2196311Aqo.LJIIIZ = new HashMap<>();
        }
        HashMap<String, String> map = c2196311Aqo.LJIIIZ;
        if (map != null) {
            map.put("download_pct", displayProgress);
        }
        HashMap<String, String> map2 = c2196311Aqo.LJIIIZ;
        if (map2 != null) {
            String str = C12P2.LIZ;
            DownloadInfo downloadInfoLIZLLL = C12P2.LIZLLL();
            if (downloadInfoLIZLLL != null) {
                realDownloadTime = downloadInfoLIZLLL.getRealDownloadTime();
            } else {
                realDownloadTime = 0;
            }
            map2.put("download_duration", String.valueOf(realDownloadTime / 1000));
        }
    }

    public static void LIZJ(EventMapBuilder eventMapBuilder, LunaApkInfo lunaApkInfo) {
        LunaComplianceInfo lunaComplianceInfo;
        if (lunaApkInfo != null && (lunaComplianceInfo = lunaApkInfo.a) != null) {
            eventMapBuilder.appendParam("luna_channel_name", lunaComplianceInfo.LIZ());
            eventMapBuilder.appendParam("luna_version_code", lunaComplianceInfo.LJIIL());
            eventMapBuilder.appendParam("luna_version_name", lunaComplianceInfo.LJIILIIL());
        }
    }

    public static void LJIIL(DownloadInfo downloadInfo, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("notification_click_action", C12OJ.LIZJ);
        eventMapBuilderNewBuilder.appendParam("is_app_background", String.valueOf(z ? 1 : 0));
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LJ(downloadInfo, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_apk_install_notification_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logNotificationClickEvent", "(Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Z)V", "0");
    }

    public static void LJIILIIL(DownloadInfo downloadInfo, LunaNotificationErrorType lunaNotificationErrorType) {
        String value;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (lunaNotificationErrorType == null || (value = lunaNotificationErrorType.getValue()) == null) {
            value = "";
        }
        eventMapBuilderNewBuilder.appendParam("notification_show_error_type", value);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LJ(downloadInfo, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_apk_install_notification_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logNotificationErrorEvent", "(Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Lcom/ss/android/ugc/aweme/dsp/download/LunaNotificationErrorType;)V", "0");
    }

    public static void LIZLLL(DownloadInfo downloadInfo, EventMapBuilder eventMapBuilder) {
        Integer numValueOf;
        String errorMessage;
        String value;
        eventMapBuilder.appendParam("info_name", downloadInfo.getName());
        eventMapBuilder.appendParam("info_progress", downloadInfo.getDownloadProcess());
        eventMapBuilder.appendParam("info_url", downloadInfo.getUrl());
        eventMapBuilder.appendParam("info_status", downloadInfo.getRealStatus());
        eventMapBuilder.appendParam("info_file_length", downloadInfo.getExpectFileLength());
        eventMapBuilder.appendParam("info_real_download_time", downloadInfo.getRealDownloadTime());
        BaseException failedException = downloadInfo.getFailedException();
        String strSubstring = null;
        if (failedException != null) {
            numValueOf = Integer.valueOf(failedException.getErrorCode());
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("info_exception_error_code", numValueOf);
        BaseException failedException2 = downloadInfo.getFailedException();
        if (failedException2 != null && (errorMessage = failedException2.getErrorMessage()) != null) {
            MatchResult matchResultFind$default = Regex.find$default(new Regex(".\\w*Exception"), errorMessage, 0, 2, null);
            if (matchResultFind$default != null && (value = matchResultFind$default.getValue()) != null && value.length() != 0) {
                strSubstring = value.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = "[UnknownClass]";
            }
        }
        eventMapBuilder.appendParam("info_exception_error_class", strSubstring);
        eventMapBuilder.appendParam("info_http_status_message", downloadInfo.getHttpStatusMessage());
        eventMapBuilder.appendParam("info_retry_time", downloadInfo.getCurRetryTime());
        eventMapBuilder.appendParam("info_retry_total_time", downloadInfo.getCurRetryTimeInTotal());
        eventMapBuilder.appendParam("info_retry_count", downloadInfo.getRetryCount());
        eventMapBuilder.appendParam("info_throttle_speed", downloadInfo.getThrottleNetSpeed());
    }

    public static void LJ(DownloadInfo downloadInfo, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParam("is_cold_start_apk_cache", String.valueOf(LunaDownloadUtils.LIZLLL ? 1 : 0));
        eventMapBuilder.appendParam("is_cold_start_cache", String.valueOf(LunaDownloadUtils.LIZJ ? 1 : 0));
        eventMapBuilder.appendParam("cold_start_cache_size", LunaDownloadUtils.LJ);
        int i = 0;
        eventMapBuilder.appendParam("is_install_luna", String.valueOf(GuideUseLunaUtils.LJIL(false) ? 1 : 0));
        eventMapBuilder.appendParam("can_reuse", String.valueOf(LunaDownloadUtils.LJFF ? 1 : 0));
        LunaNotificationType lunaNotificationType = C12OJ.LIZ;
        Lazy lazy = MusicKVUtils.LIZ;
        eventMapBuilder.appendParam("resume_install_notification_show_count", ((Number) MusicKVUtils.LIZLLL("luna_resume_install_notification_count", 0L)).longValue());
        eventMapBuilder.appendParam("is_download_success_auto_show", String.valueOf(C12OJ.LIZLLL ? 1 : 0));
        eventMapBuilder.appendParam("notification_type", C12OJ.LIZ.getValue());
        eventMapBuilder.appendParam("notification_show_count", ((Number) MusicKVUtils.LIZLLL("luna_install_notification_show_count", 0)).intValue());
        eventMapBuilder.appendParam("notification_show_time", ((Number) MusicKVUtils.LIZLLL("luna_install_notification_show_time", 0L)).longValue());
        eventMapBuilder.appendParam("notification_click_time", ((Number) MusicKVUtils.LIZLLL("luna_install_notification_click_time", 0L)).longValue());
        eventMapBuilder.appendParam("click_after_show_time", C12OJ.LIZIZ);
        if (downloadInfo != null) {
            eventMapBuilder.appendParam("download_process", downloadInfo.getDownloadProcess());
            eventMapBuilder.appendParam("real_download_time", downloadInfo.getRealDownloadTime());
            eventMapBuilder.appendParam("download_time", downloadInfo.getDownloadTime());
            eventMapBuilder.appendParam("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            eventMapBuilder.appendParam("total_byte_size", downloadInfo.getTotalBytes());
            eventMapBuilder.appendParam("cur_retry_time_total", downloadInfo.getCurRetryTimeInTotal());
            eventMapBuilder.appendParam("cur_byte_size", downloadInfo.getCurBytes());
            if (downloadInfo.getLastDownloadTime() >= 0) {
                i = 1;
            }
            eventMapBuilder.appendParam("user_has_downloaded", i);
            eventMapBuilder.appendParam("last_failed_resume_time", downloadInfo.getLastFailedResumeTime());
            eventMapBuilder.appendParam("last_uninstall_resume_time", downloadInfo.getLastUninstallResumeTime());
            eventMapBuilder.appendParam("all_connect_time", downloadInfo.getAllConnectTime());
            eventMapBuilder.appendParam("user_start_download_time_stamp", downloadInfo.getDownloadStartTimeStamp());
            eventMapBuilder.appendParam("user_finish_download_time_stamp", downloadInfo.getDownloadFinishTimeStamp());
            eventMapBuilder.appendParam("user_download_speed", Double.valueOf(downloadInfo.getDownloadSpeed()));
            eventMapBuilder.appendParam("task_retry_count", downloadInfo.getCurNetworkRetryCount());
            eventMapBuilder.appendParam("schedule_retry_count", downloadInfo.getRetryScheduleCount());
        }
    }

    public static void LJIIIZ(boolean z, boolean z2, boolean z3, boolean z4, LunaApkInfo lunaApkInfo) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("issue_name", "on_install");
        eventMapBuilderNewBuilder.appendParam("install_task_exist", String.valueOf(z ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("install_from_dialog", String.valueOf(z3 ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("install_by_click", String.valueOf(z2 ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("install_dialog_shown", String.valueOf(z4 ? 1 : 0));
        if (lunaApkInfo != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LIZJ(eventMapBuilderNewBuilder, lunaApkInfo);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("custom_download_issue", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logInstall", "(ZZZZLcom/ss/android/ugc/aweme/dsp/luna/LunaApkInfo;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIJ(LunaAPKDownloadStatus statusLunaAPK, DownloadInfo downloadInfo, C12OH c12oh, LunaApkInfo lunaApkInfo, BaseException baseException, Map map) {
        int i;
        String str;
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(statusLunaAPK, "statusLunaAPK");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_status", statusLunaAPK.getValue());
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        int i2 = 0;
        if (lunaDownloadDelegate != null) {
            i = lunaDownloadDelegate.LIZ;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("user_download_is_dialog_show", String.valueOf(i));
        boolean z = LunaDownloadUtils.LIZLLL;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start_apk_cache", str);
        if (!LunaDownloadUtils.LIZJ) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start_cache", str2);
        eventMapBuilderNewBuilder.appendParam("cold_start_cache_size", LunaDownloadUtils.LJ);
        eventMapBuilderNewBuilder.appendParam("session_multi_write", String.valueOf(MusicABTest.createIMusicABTestbyMonsterPlugin(false).lunaSessionInstallPreTimeOpt() ? 1 : 0));
        if (downloadInfo != null) {
            eventMapBuilderNewBuilder.appendParam("download_process", downloadInfo.getDownloadProcess());
            eventMapBuilderNewBuilder.appendParam("real_download_time", downloadInfo.getRealDownloadTime());
            eventMapBuilderNewBuilder.appendParam("download_time", downloadInfo.getDownloadTime());
            eventMapBuilderNewBuilder.appendParam("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            eventMapBuilderNewBuilder.appendParam("total_byte_size", downloadInfo.getTotalBytes());
            eventMapBuilderNewBuilder.appendParam("cur_retry_time_total", downloadInfo.getCurRetryTimeInTotal());
            eventMapBuilderNewBuilder.appendParam("cur_byte_size", downloadInfo.getCurBytes());
            if (downloadInfo.getLastDownloadTime() >= 0) {
                i2 = 1;
            }
            eventMapBuilderNewBuilder.appendParam("user_has_downloaded", i2);
            eventMapBuilderNewBuilder.appendParam("last_failed_resume_time", downloadInfo.getLastFailedResumeTime());
            eventMapBuilderNewBuilder.appendParam("last_uninstall_resume_time", downloadInfo.getLastUninstallResumeTime());
            eventMapBuilderNewBuilder.appendParam("all_connect_time", downloadInfo.getAllConnectTime());
            eventMapBuilderNewBuilder.appendParam("user_start_download_time_stamp", downloadInfo.getDownloadStartTimeStamp());
            eventMapBuilderNewBuilder.appendParam("user_finish_download_time_stamp", downloadInfo.getDownloadFinishTimeStamp());
            eventMapBuilderNewBuilder.appendParam("user_download_speed", Double.valueOf(downloadInfo.getDownloadSpeed()));
            eventMapBuilderNewBuilder.appendParam("task_retry_count", downloadInfo.getCurNetworkRetryCount());
            eventMapBuilderNewBuilder.appendParam("schedule_retry_count", downloadInfo.getRetryScheduleCount());
        }
        if (c12oh != null) {
            eventMapBuilderNewBuilder.appendParam("user_apk_install_time", c12oh.LIZJ);
            eventMapBuilderNewBuilder.appendParam("user_apk_install_after_download_time", c12oh.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("user_apk_installed_time", c12oh.LJ);
            eventMapBuilderNewBuilder.appendParam("user_apk_install_stage_time", c12oh.LJFF);
            eventMapBuilderNewBuilder.appendParam("user_apk_install_frequency", c12oh.LIZIZ);
            LunaAPKInstallScene lunaAPKInstallScene = c12oh.LIZ;
            String str3 = "";
            if (lunaAPKInstallScene == null || (value = lunaAPKInstallScene.getValue()) == null) {
                value = "";
            }
            eventMapBuilderNewBuilder.appendParam("user_apk_install_scene", value);
            LunaAPKInstallType lunaAPKInstallType = c12oh.LJIIIZ;
            if (lunaAPKInstallType != null && (value2 = lunaAPKInstallType.getValue()) != null) {
                str3 = value2;
            }
            eventMapBuilderNewBuilder.appendParam("install_type", str3);
            eventMapBuilderNewBuilder.appendParam("install_permission_after_install_time", c12oh.LJI);
            eventMapBuilderNewBuilder.appendParam("installing_after_permission_time", c12oh.LJII);
            eventMapBuilderNewBuilder.appendParam("installed_after_installing_time", c12oh.LJIIIIZZ);
        }
        if (baseException != null) {
            eventMapBuilderNewBuilder.appendParam("error_code", baseException.getErrorCode());
            eventMapBuilderNewBuilder.appendParam("error_msg", baseException.getErrorMessage());
            eventMapBuilderNewBuilder.appendParam("error_extra", baseException.getExtraInfo());
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZJ(eventMapBuilderNewBuilder, lunaApkInfo);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue().toString());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_apk_download_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logInstallProcess", "(Lcom/ss/android/ugc/aweme/dsp/download/LunaAPKDownloadStatus;Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Lcom/ss/android/ugc/aweme/dsp/download/LunaAPKInstallInfo;Lcom/ss/android/ugc/aweme/dsp/luna/LunaApkInfo;Lcom/ss/android/socialbase/downloader/exception/BaseException;Ljava/util/Map;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI(LunaAPKDownloadStatus statusLunaAPK, DownloadInfo downloadInfo, LunaApkInfo lunaApkInfo, Long l, BaseException baseException, Integer num, Map map) {
        String str;
        int i;
        long jLongValue;
        Intrinsics.checkNotNullParameter(statusLunaAPK, "statusLunaAPK");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_status", statusLunaAPK.getValue());
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        boolean z = LunaDownloadUtils.LIZLLL;
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start_apk_cache", str);
        if (!LunaDownloadUtils.LIZJ) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start_cache", str2);
        eventMapBuilderNewBuilder.appendParam("cold_start_cache_size", LunaDownloadUtils.LJ);
        if (downloadInfo != null) {
            eventMapBuilderNewBuilder.appendParam("download_process", downloadInfo.getDownloadProcess());
            eventMapBuilderNewBuilder.appendParam("real_download_time", downloadInfo.getRealDownloadTime());
            eventMapBuilderNewBuilder.appendParam("download_time", downloadInfo.getDownloadTime());
            eventMapBuilderNewBuilder.appendParam("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            eventMapBuilderNewBuilder.appendParam("total_byte_size", downloadInfo.getTotalBytes());
            eventMapBuilderNewBuilder.appendParam("cur_retry_time_total", downloadInfo.getCurRetryTimeInTotal());
            eventMapBuilderNewBuilder.appendParam("cur_byte_size", downloadInfo.getCurBytes());
            int i2 = 0;
            if (downloadInfo.getLastDownloadTime() >= 0) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("user_has_downloaded", i);
            eventMapBuilderNewBuilder.appendParam("last_failed_resume_time", downloadInfo.getLastFailedResumeTime());
            eventMapBuilderNewBuilder.appendParam("last_uninstall_resume_time", downloadInfo.getLastUninstallResumeTime());
            eventMapBuilderNewBuilder.appendParam("all_connect_time", downloadInfo.getAllConnectTime());
            eventMapBuilderNewBuilder.appendParam("user_start_download_time_stamp", downloadInfo.getDownloadStartTimeStamp());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            eventMapBuilderNewBuilder.appendParam("user_perception_time", jLongValue);
            eventMapBuilderNewBuilder.appendParam("user_finish_download_time_stamp", downloadInfo.getDownloadFinishTimeStamp());
            eventMapBuilderNewBuilder.appendParam("user_download_speed", Double.valueOf(downloadInfo.getDownloadSpeed()));
            LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
            if (lunaDownloadDelegate != null) {
                i2 = lunaDownloadDelegate.LIZ;
            }
            eventMapBuilderNewBuilder.appendParam("user_download_is_dialog_show", String.valueOf(i2));
            eventMapBuilderNewBuilder.appendParam("task_retry_count", downloadInfo.getCurNetworkRetryCount());
            eventMapBuilderNewBuilder.appendParam("schedule_retry_count", downloadInfo.getRetryScheduleCount());
            if (downloadInfo.getLastDownloadTime() >= 0) {
                eventMapBuilderNewBuilder.appendParam("user_download_interval_time", downloadInfo.getDownloadFinishTimeStamp() - downloadInfo.getLastUninstallResumeTime());
            }
        }
        if (baseException != null) {
            eventMapBuilderNewBuilder.appendParam("error_code", baseException.getErrorCode());
            eventMapBuilderNewBuilder.appendParam("error_msg", baseException.getErrorMessage());
            eventMapBuilderNewBuilder.appendParam("error_extra", baseException.getExtraInfo());
        }
        if (num != null) {
            eventMapBuilderNewBuilder.appendParam("low_speed_retry_count", num.intValue());
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZJ(eventMapBuilderNewBuilder, lunaApkInfo);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue().toString());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_apk_download_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logDownloadProcess", "(Lcom/ss/android/ugc/aweme/dsp/download/LunaAPKDownloadStatus;Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Lcom/ss/android/ugc/aweme/dsp/luna/LunaApkInfo;Ljava/lang/Long;Lcom/ss/android/socialbase/downloader/exception/BaseException;Ljava/lang/Integer;Ljava/util/Map;)V", "0");
    }
}
