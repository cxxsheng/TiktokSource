package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadController;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19571311au {
    public static final /* synthetic */ int LIZ = 0;

    public static AdDownloadController LIZIZ(InterfaceC19571411av adDownloadParams) {
        Intrinsics.checkNotNullParameter(adDownloadParams, "adDownloadParams");
        return LIZ(adDownloadParams.getLinkMode(), adDownloadParams.getDownloadMode(), adDownloadParams.getLogExtra(), adDownloadParams.isAd(), adDownloadParams.isEnableShowComplianceDialog(), true, Intrinsics.areEqual(adDownloadParams.getAdType(), "starmap_link"));
    }

    public static AdDownloadController LIZ(int i, int i2, String str, boolean z, boolean z2, boolean z3, boolean z4) throws JSONException {
        String str2;
        if (z3 && z4) {
            str2 = "1026678786";
        } else {
            str2 = "69289730";
        }
        AdDownloadController.Builder builder = new AdDownloadController.Builder();
        builder.setLinkMode(i);
        builder.setDownloadMode(i2);
        builder.setIsEnableBackDialog(true);
        builder.setEnableShowComplianceDialog(z2);
        builder.setCertId(str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_ad", z);
        try {
            if (str == null) {
                str = "{}";
            }
            jSONObject.put("req_id", new JSONObject(str).optString("req_id"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.fac.DownloadControllerFactory", "getBizReportParams", "java/lang/Exception", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        builder.setBizParamsJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        AdDownloadController adDownloadControllerBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(adDownloadControllerBuild, "build(...)");
        return adDownloadControllerBuild;
    }
}
