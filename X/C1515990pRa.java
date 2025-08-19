package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515990pRa implements DownloadCompletedListener {
    public final InterfaceC1515760pRD LIZ;
    public final Context LJFF;
    public final List<C11QA> LIZLLL = new CopyOnWriteArrayList();
    public final Map<String, AdDownloadModel> LIZIZ = new HashMap();
    public final Map<String, DownloadStatusChangeListener> LIZJ = new HashMap();
    public final Map<String, JSONObject> LJ = new HashMap();
    public final int LJI = hashCode();

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFinished(DownloadInfo downloadInfo, String str) {
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig) {
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onInstalled(DownloadInfo downloadInfo, String str) {
    }

    public final void LIZIZ() {
        for (AdDownloadModel adDownloadModel : ((HashMap) this.LIZIZ).values()) {
            if (adDownloadModel != null) {
                TTDownloader.inst(this.LJFF).unbind(adDownloadModel.getDownloadUrl(), this.LJI);
            }
        }
    }

    public final JSONArray LIZ(List<DownloadModel> list) {
        if (list != null && this.LJ != null) {
            JSONArray jSONArray = new JSONArray();
            for (DownloadModel downloadModel : list) {
                if (downloadModel != null) {
                    if (((HashMap) this.LJ).containsKey(downloadModel.getDownloadUrl())) {
                        jSONArray.put(((HashMap) this.LJ).get(downloadModel.getDownloadUrl()));
                    }
                }
            }
            return jSONArray;
        }
        return null;
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onCanceled(DownloadInfo downloadInfo) throws JSONException {
        if (!((HashMap) this.LIZIZ).containsKey(downloadInfo.getUrl())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", "success");
            jSONObject.put("appad", ((HashMap) this.LJ).remove(downloadInfo.getUrl()));
            jSONObject.put("status", "cancel_download");
            ((C1515770pRE) this.LIZ).LIZ(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.add3", "ocan3", "org/json/JSONException", ProfileManager.VERSION);
            e.getMessage();
        }
    }

    public C1515990pRa(Context context, InterfaceC1515760pRD interfaceC1515760pRD) {
        this.LJFF = context;
        this.LIZ = interfaceC1515760pRD;
        TTDownloader.inst(context).addDownloadCompletedListener(this);
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) throws JSONException {
        if (baseException != null && this.LIZ != null) {
            try {
                if (!((HashMap) this.LJ).containsKey(downloadInfo.getUrl())) {
                    return;
                }
                Object obj = ((HashMap) this.LJ).get(downloadInfo.getUrl());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("message", "success");
                jSONObject.put("status", "download_failed_reason");
                jSONObject.put("appad", obj);
                jSONObject.put("error_code", baseException.getErrorCode());
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, baseException.getErrorMessage());
                ((C1515770pRE) this.LIZ).LIZ(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.add3", "odowfai", "org/json/JSONException", ProfileManager.VERSION);
                e.getMessage();
            }
        }
    }
}
