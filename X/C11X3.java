package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadLaunchResumeListener;
import com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11X3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11X3 extends AbsAppDownloadLaunchResumeListener implements IDownloadCacheSyncStatusListener {
    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadLaunchResumeListener, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener
    public final void onLaunchResume(List<DownloadInfo> list) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener
    public final void onStart() {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadCacheSyncStatusListener
    public final void onSuccess() {
        C11L7.LIZ.LJ(new Runnable() { // from class: X.11X0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                DownloadInfo downloadInfo;
                int spIntVal;
                C11UL c11ul = C11MF.LIZ;
                c11ul.getClass();
                C11L7.LIZ.LIZJ(new RunnableC19530311Mk(c11ul), true);
                for (C11XA c11xa : c11ul.LJ.values()) {
                    int i = c11xa.LJFF;
                    if (i != 0) {
                        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(i);
                        if (downloadSettingObtain.optInt("notification_opt_2") == 1 && (downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i)) != null) {
                            if (C11ZL.LJJII(c11xa) && !C11ZL.LJIL(c11xa.LIZ.LJFF)) {
                                int spIntVal2 = downloadInfo.getSpIntVal("restart_notify_open_app_count");
                                if (spIntVal2 < downloadSettingObtain.optInt("noti_open_restart_times", 1)) {
                                    C11X1.LIZ.LIZLLL(c11xa, 5L);
                                    downloadInfo.setSpValue("restart_notify_open_app_count", String.valueOf(spIntVal2 + 1));
                                }
                            } else if (downloadInfo.getRealStatus() == -2) {
                                int spIntVal3 = downloadInfo.getSpIntVal("restart_notify_continue_count");
                                if (spIntVal3 < downloadSettingObtain.optInt("noti_continue_restart_times", 1)) {
                                    C11X1.LIZ.LIZIZ(c11xa, 5L);
                                    downloadInfo.setSpValue("restart_notify_continue_count", String.valueOf(spIntVal3 + 1));
                                }
                            } else if (downloadInfo.getRealStatus() == -3 && DownloadUtils.isFileDownloaded(downloadInfo) && !C11ZL.LJJII(c11xa) && (spIntVal = downloadInfo.getSpIntVal("restart_notify_install_count")) < downloadSettingObtain.optInt("noti_install_restart_times", 1)) {
                                C11X1.LIZ.LIZJ(c11xa, 5L);
                                downloadInfo.setSpValue("restart_notify_install_count", String.valueOf(spIntVal + 1));
                            }
                        }
                    }
                }
            }
        }, 5000L);
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadLaunchResumeListener
    public final void onResumeDownload(DownloadInfo downloadInfo, boolean z) {
        boolean z2;
        boolean z3;
        int i;
        int i2;
        if (downloadInfo == null) {
            return;
        }
        int realStatus = downloadInfo.getRealStatus();
        C11UL c11ul = C11MF.LIZ;
        c11ul.getClass();
        C11L7.LIZ.LIZJ(new RunnableC19530311Mk(c11ul), true);
        C11XA c11xaLJI = c11ul.LJI(downloadInfo);
        if (c11xaLJI != null) {
            try {
                if (!z) {
                    if (c11xaLJI.LJIIJJI != -1) {
                        c11xaLJI.LJIIJJI = -1;
                    } else {
                        return;
                    }
                } else {
                    c11xaLJI.LJIIJJI = downloadInfo.getFailedResumeCount();
                }
                C11L4.LIZ.LIZJ(c11xaLJI);
                DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
                int iOptInt = downloadSettingObtain.optInt("failed_resume_max_count", 0);
                double dOptDouble = downloadSettingObtain.optDouble("failed_resume_max_hours", 72.0d);
                double dOptDouble2 = downloadSettingObtain.optDouble("failed_resume_min_hours", 12.0d);
                if (downloadSettingObtain.optInt("failed_resume_need_wifi", 1) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (downloadSettingObtain.optInt("failed_resume_need_wait_wifi", 0) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("download_id", downloadInfo.getId());
                jSONObject.put("name", downloadInfo.getName());
                jSONObject.put("url", downloadInfo.getUrl());
                jSONObject.put("download_time", downloadInfo.getDownloadTime());
                jSONObject.put("download_status", realStatus);
                jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
                jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
                if (downloadInfo.isOnlyWifi()) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("only_wifi", i);
                jSONObject.put("last_download_time", downloadInfo.getLastDownloadTime());
                jSONObject.put("last_uninstalled_resume_time", downloadInfo.getLastFailedResumeTime());
                jSONObject.put("is_pause_reserve_on_wifi", downloadInfo.isPauseReserveOnWifi());
                jSONObject.put("current_timestamp", System.currentTimeMillis());
                jSONObject.put("current_is_wifi", DownloadUtils.isWifi(C11XO.LIZ()));
                jSONObject.put("failed_resume_max_count", iOptInt);
                jSONObject.put("failed_resume_max_hours", dOptDouble);
                jSONObject.put("failed_resume_min_hours", dOptDouble2);
                jSONObject.put("failed_resume_need_wifi", z2);
                jSONObject.put("failed_resume_need_wait_wifi", z3);
                if (z) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                jSONObject.put("launch_resumed", i2);
                jSONObject.put("failed_resume_count", downloadInfo.getFailedResumeCount());
                C19531211Mt.LIZ.getClass();
                AdEventHandler.LJIIJJI("embeded_ad", "download_uncompleted", jSONObject, c11xaLJI);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.do.dow.AppDownloadLaunchResumeListener", "trySendDownloadUnCompleteEvent", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }
}
