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
import com.ss.android.download.api.model.DeepLink;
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

/* renamed from: X.11UT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UT implements DownloadCompletedListener {
    public static final String LJI = C11UT.class.getSimpleName();
    public final InterfaceC1515860pRN LIZ;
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

    public final void LIZJ() {
        for (AdDownloadModel adDownloadModel : ((HashMap) this.LIZIZ).values()) {
            if (adDownloadModel != null) {
                TTDownloader.inst(this.LJ).unbind(adDownloadModel.getDownloadUrl(), this.LJFF);
            }
        }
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
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.add3", "ocan3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C11UT(Context context, InterfaceC1515860pRN interfaceC1515860pRN) {
        this.LJ = context;
        this.LIZ = interfaceC1515860pRN;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.add3", "odowfai", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZ(Context context, AdDownloadModel adDownloadModel, AdDownloadEventConfig adDownloadEventConfig, JSONObject jSONObject, C19555711We c19555711We, String str) throws JSONException, NumberFormatException {
        HashMap map;
        long j;
        DownloadStatusChangeListener c11q7 = (DownloadStatusChangeListener) ((HashMap) this.LIZJ).get(str);
        if (c11q7 == null) {
            c11q7 = new C11Q7(this, adDownloadModel, jSONObject);
            ((HashMap) this.LIZJ).put(str, c11q7);
        }
        AdWebViewDownloadManager adWebViewDownloadManager = TTDownloader.inst(context).getAdWebViewDownloadManager();
        boolean z = c19555711We.LJJIFFI;
        C1515850pRM c1515850pRM = C1515850pRM.LIZ;
        String str2 = c19555711We.LIZIZ;
        String str3 = c19555711We.LJIIZILJ;
        String strLJ = c19555711We.LJ();
        String str4 = c19555711We.LJ;
        String str5 = c19555711We.LJI;
        String str6 = c19555711We.LJJIIJ;
        String str7 = c19555711We.LJIJJ;
        c1515850pRM.getClass();
        JSONObject jSONObject2 = new JSONObject();
        if (!TextUtils.isEmpty(null)) {
            map = new HashMap();
            map.put("User-Agent", null);
        } else {
            map = null;
        }
        long j2 = 0;
        if (str2 != null) {
            try {
                j = Long.parseLong(str2);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.RifleAppDownloadBridgeUtils", "cdowmod", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                j = j2;
                AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
                builder.setAdId(j);
                builder.setComplianceData(null);
                builder.setLogExtra(strLJ);
                builder.setDownloadUrl(str);
                builder.setAppName(str4);
                builder.setMimeType(null);
                builder.setHeaders(map);
                builder.setExtra(jSONObject2);
                builder.setDeepLink(new DeepLink(str7, str6, null));
                QuickAppModel.Builder builder2 = new QuickAppModel.Builder();
                builder2.setOpenUrl(str5);
                builder.setQuickAppModel(builder2.build());
                AdDownloadModel adDownloadModelBuild = builder.build();
                Intrinsics.checkExpressionValueIsNotNull(adDownloadModelBuild, "AdDownloadModel.Builder(…\n                .build()");
                adWebViewDownloadManager.tryStartDownload(context, null, z, adDownloadModelBuild, adDownloadEventConfig, null, c11q7, this.LJFF);
            }
        } else {
            j = 0;
        }
        if (str3 != null) {
            try {
                j2 = Long.parseLong(str3);
            } catch (Exception e2) {
                e = e2;
                j2 = j;
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.do.ha.RifleAppDownloadBridgeUtils", "cdowmod", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                j = j2;
                AdDownloadModel.Builder builder3 = new AdDownloadModel.Builder();
                builder3.setAdId(j);
                builder3.setComplianceData(null);
                builder3.setLogExtra(strLJ);
                builder3.setDownloadUrl(str);
                builder3.setAppName(str4);
                builder3.setMimeType(null);
                builder3.setHeaders(map);
                builder3.setExtra(jSONObject2);
                builder3.setDeepLink(new DeepLink(str7, str6, null));
                QuickAppModel.Builder builder22 = new QuickAppModel.Builder();
                builder22.setOpenUrl(str5);
                builder3.setQuickAppModel(builder22.build());
                AdDownloadModel adDownloadModelBuild2 = builder3.build();
                Intrinsics.checkExpressionValueIsNotNull(adDownloadModelBuild2, "AdDownloadModel.Builder(…\n                .build()");
                adWebViewDownloadManager.tryStartDownload(context, null, z, adDownloadModelBuild2, adDownloadEventConfig, null, c11q7, this.LJFF);
            }
        }
        jSONObject2.putOpt("ext_value", Long.valueOf(j2));
        AdDownloadModel.Builder builder32 = new AdDownloadModel.Builder();
        builder32.setAdId(j);
        builder32.setComplianceData(null);
        builder32.setLogExtra(strLJ);
        builder32.setDownloadUrl(str);
        builder32.setAppName(str4);
        builder32.setMimeType(null);
        builder32.setHeaders(map);
        builder32.setExtra(jSONObject2);
        builder32.setDeepLink(new DeepLink(str7, str6, null));
        QuickAppModel.Builder builder222 = new QuickAppModel.Builder();
        builder222.setOpenUrl(str5);
        builder32.setQuickAppModel(builder222.build());
        AdDownloadModel adDownloadModelBuild22 = builder32.build();
        Intrinsics.checkExpressionValueIsNotNull(adDownloadModelBuild22, "AdDownloadModel.Builder(…\n                .build()");
        adWebViewDownloadManager.tryStartDownload(context, null, z, adDownloadModelBuild22, adDownloadEventConfig, null, c11q7, this.LJFF);
    }
}
