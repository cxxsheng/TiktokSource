package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.utils.DownloadUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19570711ao implements DownloadCompletedListener {
    public final JsDownloadListener LIZ;
    public Context LJ;
    public final Map<String, AdDownloadModel> LIZIZ = new HashMap();
    public final Map<String, DownloadStatusChangeListener> LIZJ = new HashMap();
    public final Map<String, JSONObject> LIZLLL = new HashMap();
    public final int LJFF = hashCode();

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
    }

    public final boolean LIZIZ() {
        return ToolUtils.isMainProcess(this.LJ);
    }

    public final boolean LIZJ() {
        String curProcessName = ToolUtils.getCurProcessName(this.LJ);
        if (!TextUtils.isEmpty(curProcessName) && curProcessName.contains("minigame")) {
            return true;
        }
        return false;
    }

    public final void LIZLLL() {
        DownloadUtils.LJFF("onPause download unBind, cancel downloadStatusChangeListener");
        for (AdDownloadModel adDownloadModel : ((HashMap) this.LIZIZ).values()) {
            if (adDownloadModel != null) {
                if (LIZIZ()) {
                    DownloadUtils.LIZIZ().unbind(adDownloadModel.getDownloadUrl(), this.LJFF);
                } else if (LIZJ()) {
                    MiniGameServiceProxy.inst().getService().getTTDownloaderIpcService().unbind(adDownloadModel.getDownloadUrl(), this.LJFF);
                } else {
                    MiniAppServiceProxy.inst().getService().getTTDownloaderIpcService().unbind(adDownloadModel.getDownloadUrl(), this.LJFF);
                }
            }
        }
    }

    public final JSONArray LIZ(List<DownloadModel> list) {
        if (list != null && this.LIZLLL != null) {
            JSONArray jSONArray = new JSONArray();
            for (DownloadModel downloadModel : list) {
                if (downloadModel != null) {
                    if (((HashMap) this.LIZLLL).containsKey(downloadModel.getDownloadUrl())) {
                        jSONArray.put(((HashMap) this.LIZLLL).get(downloadModel.getDownloadUrl()));
                    }
                }
            }
            return jSONArray;
        }
        return null;
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onCanceled(DownloadInfo downloadInfo) throws JSONException {
        NativeDownloadModel nativeModelByTaskKey;
        String url = downloadInfo.getUrl();
        if (!((HashMap) this.LIZIZ).containsKey(url)) {
            String taskKey = downloadInfo.getTaskKey();
            if (TextUtils.isEmpty(taskKey) || (nativeModelByTaskKey = ModelManager.getInstance().getNativeModelByTaskKey(taskKey)) == null) {
                return;
            }
            url = nativeModelByTaskKey.getDownloadUrl();
            if (!((HashMap) this.LIZIZ).containsKey(url)) {
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", "success");
            jSONObject.put("appad", ((HashMap) this.LIZLLL).remove(url));
            jSONObject.put("status", "cancel_download");
            this.LIZ.sendJsMsg("app_ad_event", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.br.app10", "ocan3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C19570711ao(Context context, JsDownloadListener jsDownloadListener) {
        this.LJ = context;
        this.LIZ = jsDownloadListener;
        DownloadUtils.LIZIZ().addDownloadCompletedListener(this);
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) throws JSONException {
        NativeDownloadModel nativeModelByTaskKey;
        if (baseException != null && this.LIZ != null) {
            try {
                String url = downloadInfo.getUrl();
                if (!((HashMap) this.LIZLLL).containsKey(url)) {
                    String taskKey = downloadInfo.getTaskKey();
                    if (TextUtils.isEmpty(taskKey) || (nativeModelByTaskKey = ModelManager.getInstance().getNativeModelByTaskKey(taskKey)) == null) {
                        return;
                    }
                    url = nativeModelByTaskKey.getDownloadUrl();
                    if (!((HashMap) this.LIZLLL).containsKey(url)) {
                        return;
                    }
                }
                JSONObject jSONObject = (JSONObject) ((HashMap) this.LIZLLL).get(url);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "download_failed_reason");
                jSONObject2.put("appad", jSONObject);
                jSONObject2.put("error_code", baseException.getErrorCode());
                jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, baseException.getErrorMessage());
                this.LIZ.sendJsMsg("app_ad_event", jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.br.app10", "odowfai", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
