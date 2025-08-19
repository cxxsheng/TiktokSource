package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.extend.DownloadCompletedListener;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11UU, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UU implements DownloadCompletedListener {
    public final InterfaceC1515670pR4 LIZ;
    public final Context LJ;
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

    public final JSONArray LIZIZ(List<DownloadModel> list) {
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
        if (!((HashMap) this.LIZIZ).containsKey(downloadInfo.getUrl())) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", "success");
            jSONObject.put("appad", ((HashMap) this.LIZLLL).remove(downloadInfo.getUrl()));
            jSONObject.put("status", "cancel_download");
            this.LIZ.LIZ(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.do.add3", "ocan3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C11UU(Context context, InterfaceC1515670pR4 interfaceC1515670pR4) {
        this.LJ = context;
        this.LIZ = interfaceC1515670pR4;
        TTDownloader.inst(context).addDownloadCompletedListener(this);
    }

    @Override // com.ss.android.download.api.download.extend.DownloadCompletedListener
    public final void onDownloadFailed(DownloadInfo downloadInfo, BaseException baseException, String str) throws JSONException {
        if (baseException != null && this.LIZ != null) {
            try {
                if (!((HashMap) this.LIZLLL).containsKey(downloadInfo.getUrl())) {
                    return;
                }
                JSONObject jSONObject = (JSONObject) ((HashMap) this.LIZLLL).get(downloadInfo.getUrl());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "download_failed_reason");
                jSONObject2.put("appad", jSONObject);
                jSONObject2.put("error_code", baseException.getErrorCode());
                jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, baseException.getErrorMessage());
                this.LIZ.LIZ(jSONObject2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.do.add3", "odowfai", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZ(Context context, AdDownloadModel adDownloadModel, AdDownloadEventConfig adDownloadEventConfig, JSONObject jSONObject, AbstractC19555311Wa abstractC19555311Wa, String str) throws NumberFormatException {
        String str2;
        HashMap map;
        long j;
        DownloadStatusChangeListener c11q8 = (DownloadStatusChangeListener) ((HashMap) this.LIZJ).get(str);
        if (c11q8 == null) {
            c11q8 = new C11Q8(this, adDownloadModel, jSONObject);
            ((HashMap) this.LIZJ).put(str, c11q8);
        }
        AdWebViewDownloadManager adWebViewDownloadManager = TTDownloader.inst(context).getAdWebViewDownloadManager();
        boolean z = abstractC19555311Wa.LJIJJ;
        C1515360pQZ c1515360pQZ = C1515360pQZ.LIZ;
        String str3 = abstractC19555311Wa.LIZIZ;
        String str4 = abstractC19555311Wa.LJIIL;
        if (TextUtils.isEmpty(abstractC19555311Wa.LJIIIIZZ)) {
            str2 = "";
        } else {
            str2 = abstractC19555311Wa.LJIIIIZZ;
        }
        String str5 = abstractC19555311Wa.LJ;
        String str6 = abstractC19555311Wa.LJIILIIL;
        c1515360pQZ.getClass();
        if (!TextUtils.isEmpty(null)) {
            map = new HashMap();
            map.put("User-Agent", null);
        } else {
            map = null;
        }
        try {
            j = Long.parseLong(str3);
            try {
                Long.parseLong(str4);
                throw null;
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.do.RifleAppDownloadBridgeUtils", "cdowmod", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
                builder.setAdId(j);
                builder.setLogExtra(str2);
                builder.setDownloadUrl(str);
                builder.setAppName(str5);
                builder.setMimeType(null);
                builder.setHeaders(map);
                builder.setExtra(null);
                QuickAppModel.Builder builder2 = new QuickAppModel.Builder();
                builder2.setOpenUrl(str6);
                builder.setQuickAppModel(builder2.build());
                AdDownloadModel adDownloadModelBuild = builder.build();
                Intrinsics.checkExpressionValueIsNotNull(adDownloadModelBuild, "AdDownloadModel.Builder(…d())\n            .build()");
                adWebViewDownloadManager.tryStartDownload(context, null, z, adDownloadModelBuild, adDownloadEventConfig, null, c11q8, this.LJFF);
            }
        } catch (Exception e2) {
            e = e2;
            j = 0;
        }
    }
}
