package X;

import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.ss.android.socialbase.appdownloader.notification.AppNotificationItem;
import com.ss.android.socialbase.appdownloader.notification.NotificationIconCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.11X2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11X2 {
    public static void LJ(int i) {
        DownloadInfo downloadInfo;
        if (NotificationIconCache.inst().getAppIconByInfoId(i) == null && (downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i)) != null) {
            NotificationIconCache.inst().parseAndCacheIcon(i, downloadInfo.getIconUrl());
        }
    }

    public final void LIZIZ(final C11XA c11xa, long j) {
        final int i = c11xa.LJFF;
        if (DownloadSetting.obtain(i).optInt("notification_opt_2") != 1) {
            return;
        }
        LJ(i);
        C11L7.LIZ.LJ(new Runnable() { // from class: X.11WS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i);
                JSONObject jSONObject = new JSONObject();
                C11ZL.LJJIIJ(jSONObject, "ttdownloader_type", 1);
                C11XB.LJIIJ(downloadInfo, jSONObject);
                if (downloadInfo != null && -2 == downloadInfo.getRealStatus() && !downloadInfo.isPauseReserveOnWifi()) {
                    C11X2 c11x2 = this.c;
                    int i2 = i;
                    C11XA c11xa2 = c11xa;
                    c11x2.getClass();
                    C11X2.LIZ(i2, c11xa2, jSONObject);
                } else {
                    C11ZL.LJJIIJ(jSONObject, "error_code", 1001);
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XA c11xa3 = c11xa;
                adEventHandler.getClass();
                AdEventHandler.LJIIJJI(null, "download_notification_try_show", jSONObject, c11xa3);
            }
        }, j * 1000);
    }

    public final void LIZJ(final C11XA c11xa, long j) {
        final int i = c11xa.LJFF;
        if (DownloadSetting.obtain(i).optInt("notification_opt_2") != 1) {
            return;
        }
        LJ(i);
        C11L7.LIZ.LJ(new Runnable() { // from class: X.11WR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i);
                JSONObject jSONObject = new JSONObject();
                C11ZL.LJJIIJ(jSONObject, "ttdownloader_type", 2);
                C11XB.LJIIJ(downloadInfo, jSONObject);
                if (C11ZL.LJJII(c11xa)) {
                    C11ZL.LJJIIJ(jSONObject, "error_code", 1002);
                } else {
                    C11X2 c11x2 = this.c;
                    int i2 = i;
                    C11XA c11xa2 = c11xa;
                    c11x2.getClass();
                    C11X2.LIZ(i2, c11xa2, jSONObject);
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XA c11xa3 = c11xa;
                adEventHandler.getClass();
                AdEventHandler.LJIIJJI(null, "download_notification_try_show", jSONObject, c11xa3);
            }
        }, j * 1000);
    }

    public final void LIZLLL(final C11XA c11xa, long j) {
        final int i = c11xa.LJFF;
        if (DownloadSetting.obtain(i).optInt("notification_opt_2") != 1) {
            return;
        }
        LJ(i);
        C11L7.LIZ.LJ(new Runnable() { // from class: X.11WQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i);
                JSONObject jSONObject = new JSONObject();
                C11ZL.LJJIIJ(jSONObject, "ttdownloader_type", 3);
                C11XB.LJIIJ(downloadInfo, jSONObject);
                if (C11ZL.LJIL(c11xa.LIZ.LJFF)) {
                    C11ZL.LJJIIJ(jSONObject, "error_code", 1003);
                } else {
                    C11X2 c11x2 = this.c;
                    int i2 = i;
                    C11XA c11xa2 = c11xa;
                    c11x2.getClass();
                    C11X2.LIZ(i2, c11xa2, jSONObject);
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XA c11xa3 = c11xa;
                adEventHandler.getClass();
                AdEventHandler.LJIIJJI(null, "download_notification_try_show", jSONObject, c11xa3);
            }
        }, j * 1000);
    }

    public static void LIZ(int i, C11XA c11xa, JSONObject jSONObject) {
        if (!C19549511Tu.LIZ()) {
            C11ZL.LJJIIJ(jSONObject, "error_code", 1004);
            return;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(i);
        if (downloadInfo == null) {
            C11ZL.LJJIIJ(jSONObject, "error_code", 1005);
            return;
        }
        if (DownloadNotificationManager.getInstance().getNotificationItem(i) != null) {
            DownloadNotificationManager.getInstance().cancelNotification(i);
        }
        AppNotificationItem appNotificationItem = new AppNotificationItem(C11XO.LIZ(), i, downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
        appNotificationItem.setCurBytes(downloadInfo.getCurBytes());
        appNotificationItem.setTotalBytes(downloadInfo.getTotalBytes());
        appNotificationItem.refreshStatus(downloadInfo.getStatus(), null, false, false);
        DownloadNotificationManager.getInstance().addNotification(appNotificationItem);
        appNotificationItem.updateNotification(null, false);
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIIJJI(null, "download_notification_show", jSONObject, c11xa);
    }
}
