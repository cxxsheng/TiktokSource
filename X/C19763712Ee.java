package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19763712Ee {
    public static PthreadTimer LIZ;
    public static final Map<String, C0X54> LIZIZ = new LinkedHashMap();

    public static String LIZIZ(String str) {
        if (Intrinsics.areEqual(str, "com.gorgeous.lite")) {
            return "beautyme";
        }
        return "sicily_cm";
    }

    public static boolean LIZ(String str) {
        if (!Intrinsics.areEqual(str, "com.gorgeous.lite") && !Intrinsics.areEqual(str, "com.ss.android.ugc.sicily_cm")) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append('_');
        sb.append(LIZIZ(str));
        return StringBuilderCache.release(sb);
    }

    public static void LJ(String str, String str2) {
        long jCurrentTimeMillis;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("from_market", Boolean.TRUE);
        eventMapBuilder.appendParam("app_name", LIZIZ(str));
        eventMapBuilder.appendParam("download_status", str2);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C0X54 c0x54 = (C0X54) ((LinkedHashMap) LIZIZ).get(str);
        if (c0x54 != null) {
            jCurrentTimeMillis = c0x54.LIZ;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() + 5;
        }
        eventMapBuilder.appendParam("user_perception_time", jCurrentTimeMillis2 - jCurrentTimeMillis);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sicily_apk_download_process", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.download.component_api.utils.BeautymeDownloadKeeper", "com.ss.android.ugc.aweme.download.component_api.utils.BeautymeDownloadKeeper", "mobMarketProcess", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.socialbase.downloader.model.DownloadInfo LIZJ(android.content.Context r8, java.lang.String r9, boolean r10) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r2 = 0
            if (r9 != 0) goto L9
            return r2
        L9:
            java.lang.String r0 = "set_time"
            java.lang.String r3 = LIZLLL(r9, r0)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r7 = "beauty_me_download_url_repo"
            long r0 = X.C1331430kdu.LIZIZ(r0, r7, r3)
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r0
            r3 = 172800000(0xa4cb800, double:8.53745436E-316)
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L46
            java.lang.String r0 = "key_download_url"
            java.lang.String r0 = LIZLLL(r9, r0)
            java.lang.String r4 = X.C1331430kdu.LIZJ(r7, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getCurrentDownloadUrl downloadUrl: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BeautymeDownloadKeeper"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
            if (r4 != 0) goto L48
        L46:
            java.lang.String r4 = ""
        L48:
            int r0 = r4.length()
            if (r0 <= 0) goto L7b
            com.ss.android.socialbase.downloader.downloader.Downloader r3 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r8)
            java.lang.String r1 = X.C19579811cH.LIZ(r8)
            java.lang.String r0 = "getSavePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r3.getDownloadId(r4, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 == 0) goto L7b
            int r1 = r0.intValue()
            com.ss.android.socialbase.downloader.downloader.Downloader r0 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r8)
            com.ss.android.socialbase.downloader.model.DownloadInfo r1 = r0.getDownloadInfo(r1)
            if (r1 == 0) goto L7a
            if (r10 == 0) goto L7a
            java.lang.String r0 = "cache_start"
            LJFF(r1, r2, r0)
        L7a:
            return r1
        L7b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19763712Ee.LIZJ(android.content.Context, java.lang.String, boolean):com.ss.android.socialbase.downloader.model.DownloadInfo");
    }

    public static void LJFF(DownloadInfo downloadInfo, BaseException baseException, String str) {
        boolean z;
        long jCurrentTimeMillis;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_status", str);
        eventMapBuilderNewBuilder.appendParam("is_app_background", Boolean.valueOf(ActivityStack.isAppBackGround()));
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
            eventMapBuilderNewBuilder.appendParam("user_has_downloaded", Boolean.valueOf(z));
            eventMapBuilderNewBuilder.appendParam("last_failed_resume_time", downloadInfo.getLastFailedResumeTime());
            eventMapBuilderNewBuilder.appendParam("last_uninstall_resume_time", downloadInfo.getLastUninstallResumeTime());
            eventMapBuilderNewBuilder.appendParam("all_connect_time", downloadInfo.getAllConnectTime());
            eventMapBuilderNewBuilder.appendParam("user_start_download_time_stamp", downloadInfo.getDownloadStartTimeStamp());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C0X54 c0x54 = (C0X54) ((LinkedHashMap) LIZIZ).get(downloadInfo.getPackageName());
            if (c0x54 != null) {
                jCurrentTimeMillis = c0x54.LIZ;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() + 5;
            }
            eventMapBuilderNewBuilder.appendParam("user_perception_time", jCurrentTimeMillis2 - jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("user_finish_download_time_stamp", downloadInfo.getDownloadFinishTimeStamp());
            eventMapBuilderNewBuilder.appendParam("user_download_speed", Double.valueOf(downloadInfo.getDownloadSpeed()));
            eventMapBuilderNewBuilder.appendParam("task_retry_count", downloadInfo.getCurNetworkRetryCount());
            eventMapBuilderNewBuilder.appendParam("schedule_retry_count", downloadInfo.getRetryScheduleCount());
            eventMapBuilderNewBuilder.appendParam("app_name", LIZIZ(downloadInfo.getPackageName()));
            if (downloadInfo.getLastDownloadTime() >= 0) {
                eventMapBuilderNewBuilder.appendParam("user_download_interval_time", downloadInfo.getDownloadFinishTimeStamp() - downloadInfo.getLastUninstallResumeTime());
            }
        }
        if (baseException != null) {
            eventMapBuilderNewBuilder.appendParam("error_code", baseException.getErrorCode());
            eventMapBuilderNewBuilder.appendParam("error_msg", baseException.getErrorMessage());
            eventMapBuilderNewBuilder.appendParam("error_extra", baseException.getExtraInfo());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sicily_apk_download_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.download.component_api.utils.BeautymeDownloadKeeper", "com.ss.android.ugc.aweme.download.component_api.utils.BeautymeDownloadKeeper", "mobProcess", "(Ljava/lang/String;Lcom/ss/android/socialbase/downloader/model/DownloadInfo;Lcom/ss/android/socialbase/downloader/exception/BaseException;)V", "0");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(com.ss.android.socialbase.downloader.model.DownloadInfo r6, com.ss.android.socialbase.downloader.exception.BaseException r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19763712Ee.LJI(com.ss.android.socialbase.downloader.model.DownloadInfo, com.ss.android.socialbase.downloader.exception.BaseException, java.lang.String):void");
    }
}
