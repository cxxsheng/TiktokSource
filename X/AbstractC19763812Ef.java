package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12Ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19763812Ef implements InterfaceC19764512Em {
    public final InterfaceC19763412Eb LIZ;
    public Long LIZIZ;
    public JSONObject LIZJ;
    public DownloadInfo LIZLLL;

    public AbstractC19763812Ef(InterfaceC19763412Eb params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    @Override // X.InterfaceC19764512Em
    public final void LIZ(String str) {
        LJ(LIZLLL(this, null, "install_success", str, 1));
    }

    @Override // X.InterfaceC19764512Em
    public final void LIZIZ(String str) {
        LJ(LIZLLL(this, null, "install_start", str, 1));
    }

    public static void LJ(EventMapBuilder eventMapBuilder) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("apk_download_install_process", eventMapBuilder.builder(), "com.ss.android.ugc.ugc.appdownload.impl.mob.ApkMobBase", "com.ss.android.ugc.ugc.appdownload.impl.mob.ApkMobBase", "realMob", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
    }

    @Override // X.InterfaceC19764512Em
    public final void LIZJ(int i, String str) {
        EventMapBuilder eventMapBuilderLIZLLL = LIZLLL(this, null, "install_fail", str, 1);
        eventMapBuilderLIZLLL.appendParam("error_code", i);
        LJ(eventMapBuilderLIZLLL);
    }

    public static EventMapBuilder LIZLLL(AbstractC19763812Ef abstractC19763812Ef, DownloadInfo downloadInfo, String str, String str2, int i) {
        boolean z;
        if ((i & 1) != 0) {
            downloadInfo = abstractC19763812Ef.LIZLLL;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        abstractC19763812Ef.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("download_status", str);
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        if (str2 == null && ((downloadInfo == null || (str2 = downloadInfo.getPackageName()) == null) && (str2 = abstractC19763812Ef.LIZ.getPkg_name()) == null)) {
            str2 = "null";
        }
        eventMapBuilderNewBuilder.appendParam("pkg_name", str2);
        eventMapBuilderNewBuilder.appendParam("download_url", abstractC19763812Ef.LIZ.getDownload_url());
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
            eventMapBuilderNewBuilder.appendParam("user_finish_download_time_stamp", downloadInfo.getDownloadFinishTimeStamp());
            eventMapBuilderNewBuilder.appendParam("user_download_speed", Double.valueOf(downloadInfo.getDownloadSpeed()));
            eventMapBuilderNewBuilder.appendParam("task_retry_count", downloadInfo.getCurNetworkRetryCount());
            eventMapBuilderNewBuilder.appendParam("schedule_retry_count", downloadInfo.getRetryScheduleCount());
            Long l = abstractC19763812Ef.LIZIZ;
            if (l != null) {
                eventMapBuilderNewBuilder.appendParam("user_perception_time", System.currentTimeMillis() - l.longValue());
            }
            if (downloadInfo.getLastDownloadTime() >= 0) {
                eventMapBuilderNewBuilder.appendParam("user_download_interval_time", downloadInfo.getDownloadFinishTimeStamp() - downloadInfo.getLastUninstallResumeTime());
            }
        }
        eventMapBuilderNewBuilder.appendParam("is_app_background", ActivityStack.isAppBackGround() ? 1 : 0);
        try {
            if (abstractC19763812Ef.LIZJ == null) {
                String logExtra = abstractC19763812Ef.LIZ.getLogExtra();
                if (logExtra == null) {
                    logExtra = "{}";
                }
                abstractC19763812Ef.LIZJ = new JSONObject(logExtra);
            }
            JSONObject jSONObject = abstractC19763812Ef.LIZJ;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    eventMapBuilderNewBuilder.appendParam(next, jSONObject.get(next));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.u.app5.im.mob.ApkMobBase", "appendFEParams", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return eventMapBuilderNewBuilder;
    }
}
