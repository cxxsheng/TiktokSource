package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IApkUpdateHandler;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Pj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19538011Pj implements InterfaceC19528811Lv {
    public final JSONObject a;
    public final AdDownloadModel b;
    public final C11N4 c;

    @Override // X.InterfaceC19528811Lv
    public final void LLLFF(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC19528811Lv
    public final void Q0(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC19528811Lv
    public final void S0(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC19528811Lv
    public final void onInstallFailed(DownloadShortInfo downloadShortInfo, int i) {
    }

    @Override // X.InterfaceC19528811Lv
    public final void onShow() {
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() throws JSONException {
        LIZ(null, "status", "idle");
    }

    @Override // X.InterfaceC19528811Lv
    public final void onUpdate() throws JSONException {
        IApkUpdateHandler apkUpdateHandler = GlobalInfo.getApkUpdateHandler();
        if (apkUpdateHandler != null) {
            LIZ(apkUpdateHandler.getApkUpdateConfig(this.b.getPackageName()), "status", "update");
        } else {
            LIZ(null, "status", "update");
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws JSONException {
        LIZ(null, "status", "installed");
    }

    @Override // X.InterfaceC19528811Lv
    public final void C0(DownloadShortInfo downloadShortInfo) throws JSONException {
        LIZ(null, "status", "cancel_download", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // X.InterfaceC19528811Lv
    public final void k(DownloadInfo downloadInfo) throws JSONException {
        downloadInfo.getPackageName();
        GameCenterBase.LJIIIIZZ().getClass();
        LIZ(null, "status", "waiting_patch_apply", "total_bytes", String.valueOf(100), "current_bytes", String.valueOf(0));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws JSONException {
        LIZ(null, "status", "download_failed", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes), "fail_status", String.valueOf(downloadShortInfo.failStatus));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws JSONException {
        LIZ(null, "status", "download_finished", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener2
    public final void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) throws JSONException {
        LIZ(null, "status", "waiting_patch_apply", "total_bytes", String.valueOf(downloadInfo.getTotalBytes()), "current_bytes", String.valueOf(downloadInfo.getCurBytes()));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) throws JSONException {
        LIZ(null, "status", "download_start");
    }

    @Override // X.InterfaceC19528811Lv
    public final void onJumpInstall(DownloadShortInfo downloadShortInfo, int i) throws JSONException {
        LIZ(null, "status", "jump_install", "jump_source", String.valueOf(i));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) throws JSONException {
        LIZ(null, "status", "download_active", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws JSONException {
        LIZ(null, "status", "download_paused", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    public final void LIZ(JSONObject jSONObject, String... strArr) throws JSONException {
        if (strArr.length % 2 == 0) {
            if (jSONObject == null) {
                try {
                    jSONObject = new JSONObject();
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.h5d", "sencalbac", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            jSONObject.put("message", "success");
            jSONObject.put("appad", this.a);
            String strOptString = "";
            JSONObject jSONObject2 = this.a;
            if (jSONObject2 != null) {
                strOptString = jSONObject2.optString("task_group");
            }
            jSONObject.put("hit_group", strOptString);
            for (int i = 0; i < strArr.length; i += 2) {
                jSONObject.put(strArr[i], strArr[i + 1]);
            }
            C11N4 c11n4 = this.c;
            if (c11n4 != null) {
                c11n4.LJ("app_ad_event", jSONObject);
            }
        }
    }

    public C19538011Pj(JSONObject jSONObject, AdDownloadModel adDownloadModel, C11N4 c11n4) {
        this.a = jSONObject;
        this.b = adDownloadModel;
        this.c = c11n4;
    }
}
