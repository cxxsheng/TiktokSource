package X;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Q7, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11Q7 implements DownloadStatusChangeListener {
    public final JSONObject a;
    public final DownloadModel b;
    public boolean c;
    public final /* synthetic */ C11UT d;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() throws JSONException {
        if (this.c) {
            LIZ("status", "update");
        } else {
            LIZ("status", "idle");
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) throws JSONException {
        LIZ("status", "installed");
    }

    public final void LIZ(String... strArr) throws JSONException {
        if (strArr.length % 2 == 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("message", "success");
                jSONObject.put("appad", this.a);
                for (int i = 0; i < strArr.length; i += 2) {
                    jSONObject.put(strArr[i], strArr[i + 1]);
                }
                this.d.LIZ.LIZ(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.AdDownloadHandlerPresenter$JsAdDownloadStatusChangeListener", "sencalbac", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) throws JSONException {
        LIZ("status", "download_failed", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) throws JSONException {
        LIZ("status", "download_finished", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) throws JSONException {
        LIZ("status", "download_active", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) throws JSONException {
        LIZ("status", "download_paused", "total_bytes", String.valueOf(downloadShortInfo.totalBytes), "current_bytes", String.valueOf(downloadShortInfo.currentBytes));
    }

    public C11Q7(C11UT c11ut, DownloadModel downloadModel, JSONObject jSONObject) {
        String str;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        this.d = c11ut;
        this.b = downloadModel;
        this.a = jSONObject;
        String downloadUrl = downloadModel.getDownloadUrl();
        String versionName = downloadModel.getVersionName();
        if (!TextUtils.isEmpty(downloadUrl) && !TextUtils.isEmpty(versionName)) {
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(GlobalInfo.getContext().getPackageManager(), downloadModel.getPackageName(), 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.AdDownloadHandlerPresenter$JsAdDownloadStatusChangeListener", "chu", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                str = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
            } else {
                str = null;
            }
            this.c = ToolUtils.compareVersion(versionName, str) > 0;
        }
    }
}
