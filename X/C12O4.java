package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.APKDownloadStatus;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12O4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12O4 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, C12O8 c12o8) {
        C19815912Yg c19815912Yg;
        if (c12o8 != null && (c19815912Yg = c12o8.LJFF) != null) {
            eventMapBuilder.appendParam("legou_channel_name", c19815912Yg.LIZ());
            eventMapBuilder.appendParam("legou_version_code", c19815912Yg.LIZLLL());
            eventMapBuilder.appendParam("legou_version_name", c19815912Yg.LJ());
        }
    }

    public static void LJ(APKDownloadStatus statusLunaAPK, DownloadInfo downloadInfo, C12O5 c12o5, C12O8 c12o8, BaseException baseException, Map map) {
        String str;
        boolean z;
        Intrinsics.checkNotNullParameter(statusLunaAPK, "statusLunaAPK");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_status", statusLunaAPK.getValue());
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        boolean z2 = C12OF.LJ;
        String str2 = ProfileManager.VERSION;
        if (!z2) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start_apk_cache", str);
        if (!C12OF.LIZLLL) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start_cache", str2);
        eventMapBuilderNewBuilder.appendParam("cold_start_cache_size", C12OF.LJFF);
        if (downloadInfo != null) {
            eventMapBuilderNewBuilder.appendParam("download_process", downloadInfo.getDownloadProcess());
            eventMapBuilderNewBuilder.appendParam("real_download_time", downloadInfo.getRealDownloadTime());
            eventMapBuilderNewBuilder.appendParam("download_time", downloadInfo.getDownloadTime());
            eventMapBuilderNewBuilder.appendParam("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            eventMapBuilderNewBuilder.appendParam("total_byte_size", downloadInfo.getTotalBytes());
            eventMapBuilderNewBuilder.appendParam("cur_retry_time_total", downloadInfo.getCurRetryTimeInTotal());
            eventMapBuilderNewBuilder.appendParam("cur_byte_size", downloadInfo.getCurBytes());
            if (downloadInfo.getLastDownloadTime() >= 0) {
                z = true;
            } else {
                z = false;
            }
            eventMapBuilderNewBuilder.appendParam("user_has_downloaded", ObjectExtKt.toInt(z));
            eventMapBuilderNewBuilder.appendParam("last_failed_resume_time", downloadInfo.getLastFailedResumeTime());
            eventMapBuilderNewBuilder.appendParam("last_uninstall_resume_time", downloadInfo.getLastUninstallResumeTime());
            eventMapBuilderNewBuilder.appendParam("all_connect_time", downloadInfo.getAllConnectTime());
            eventMapBuilderNewBuilder.appendParam("user_start_download_time_stamp", downloadInfo.getDownloadStartTimeStamp());
            eventMapBuilderNewBuilder.appendParam("user_finish_download_time_stamp", downloadInfo.getDownloadFinishTimeStamp());
            eventMapBuilderNewBuilder.appendParam("user_download_speed", Double.valueOf(downloadInfo.getDownloadSpeed()));
            eventMapBuilderNewBuilder.appendParam("task_retry_count", downloadInfo.getCurNetworkRetryCount());
            eventMapBuilderNewBuilder.appendParam("schedule_retry_count", downloadInfo.getRetryScheduleCount());
        }
        if (c12o5 != null) {
            eventMapBuilderNewBuilder.appendParam("user_apk_install_time", c12o5.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("user_apk_install_after_download_time", c12o5.LIZJ);
            eventMapBuilderNewBuilder.appendParam("user_apk_installed_time", c12o5.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("user_apk_install_stage_time", c12o5.LJ);
            eventMapBuilderNewBuilder.appendParam("user_apk_install_frequency", c12o5.LIZ);
        }
        if (baseException != null) {
            eventMapBuilderNewBuilder.appendParam("error_code", baseException.getErrorCode());
            eventMapBuilderNewBuilder.appendParam("error_msg", baseException.getErrorMessage());
            eventMapBuilderNewBuilder.appendParam("error_extra", baseException.getExtraInfo());
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder, c12o8);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue().toString());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("legou_apk_download_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadLogUtils", "com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadLogUtils", "logInstallProcess", "(Lcom/ss/android/ugc/aweme/commerce/sdk/legou_download/APKDownloadStatus;Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Lcom/ss/android/ugc/aweme/commerce/sdk/legou_download/LegouAPKInstallInfo;Lcom/ss/android/ugc/aweme/commerce/sdk/legou_download/model/LegouApkInfo;Lcom/ss/android/socialbase/downloader/exception/BaseException;Ljava/util/Map;)V", "0");
    }

    public static void LIZIZ(APKDownloadStatus status, DownloadInfo downloadInfo, C12O8 c12o8, Long l, BaseException baseException, Integer num, Map map) {
        String str;
        boolean z;
        long jLongValue;
        Intrinsics.checkNotNullParameter(status, "status");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_status", status.getValue());
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        boolean z2 = C12OF.LIZLLL;
        String str2 = ProfileManager.VERSION;
        if (!z2) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start_apk_cache", str);
        if (!C12OF.LJ) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start_cache", str2);
        eventMapBuilderNewBuilder.appendParam("cold_start_cache_size", C12OF.LJFF);
        if (downloadInfo != null) {
            eventMapBuilderNewBuilder.appendParam("download_process", downloadInfo.getDownloadProcess());
            eventMapBuilderNewBuilder.appendParam("real_download_time", downloadInfo.getRealDownloadTime());
            eventMapBuilderNewBuilder.appendParam("download_time", downloadInfo.getDownloadTime());
            eventMapBuilderNewBuilder.appendParam("download_prepare_time", downloadInfo.getDownloadPrepareTime());
            eventMapBuilderNewBuilder.appendParam("total_byte_size", downloadInfo.getTotalBytes());
            eventMapBuilderNewBuilder.appendParam("cur_retry_time_total", downloadInfo.getCurRetryTimeInTotal());
            eventMapBuilderNewBuilder.appendParam("cur_byte_size", downloadInfo.getCurBytes());
            if (downloadInfo.getLastDownloadTime() >= 0) {
                z = true;
            } else {
                z = false;
            }
            eventMapBuilderNewBuilder.appendParam("user_has_downloaded", ObjectExtKt.toInt(z));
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
        LIZ(eventMapBuilderNewBuilder, c12o8);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue().toString());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("legou_apk_download_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadLogUtils", "com.ss.android.ugc.aweme.commerce.sdk.legou_download.DownloadLogUtils", "logDownloadProcess", "(Lcom/ss/android/ugc/aweme/commerce/sdk/legou_download/APKDownloadStatus;Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Lcom/ss/android/ugc/aweme/commerce/sdk/legou_download/model/LegouApkInfo;Ljava/lang/Long;Lcom/ss/android/socialbase/downloader/exception/BaseException;Ljava/lang/Integer;Ljava/util/Map;)V", "0");
    }
}
