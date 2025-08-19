package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.ad.download.utils.DownloadUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555630qTW {
    public final void LIZ(Context context, String url, AwemeRawAd awemeRawAd, C1548480qHz adParamsBundle) throws JSONException {
        Object objCreateFailure;
        String string;
        int stock_type;
        long jLongValue;
        boolean z;
        long jLongValue2;
        Long groupId;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(adParamsBundle, "adParamsBundle");
        try {
            objCreateFailure = Uri.parse(url);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.lan6.ado2", "tropmar3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        String str = "";
        if (awemeRawAd == null || (groupId = awemeRawAd.getGroupId()) == null || (string = groupId.toString()) == null) {
            string = "";
        }
        StringParam stringParam = adParamsBundle.LJJII;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webUrl");
        }
        String value = stringParam.getValue();
        int iIntValue = 0;
        if (value == null || value.length() <= 0) {
            if (awemeRawAd != null) {
                value = awemeRawAd.getWebUrl();
            } else {
                value = null;
            }
        }
        String strLJIILJJIL = adParamsBundle.LJIILJJIL();
        if (strLJIILJJIL.length() <= 0) {
            if (awemeRawAd != null) {
                strLJIILJJIL = awemeRawAd.getOpenUrl();
            } else {
                strLJIILJJIL = null;
            }
        }
        StringParam stringParam2 = adParamsBundle.LJJIIJ;
        if (stringParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webTitle");
        }
        String value2 = stringParam2.getValue();
        if (value2 == null || value2.length() <= 0) {
            if (awemeRawAd != null) {
                value2 = awemeRawAd.getWebTitle();
            } else {
                value2 = null;
            }
        }
        String value3 = adParamsBundle.LJII().getValue();
        if (value3 != null) {
            str = value3;
        }
        String strLJIILIIL = adParamsBundle.LJIILIIL();
        String strLJIIIIZZ = adParamsBundle.LJIIIIZZ();
        String strLJIILL = adParamsBundle.LJIILL();
        JSONObject jSONObject = new JSONObject();
        if (awemeRawAd != null) {
            stock_type = awemeRawAd.getStock_type();
        } else {
            stock_type = 0;
        }
        jSONObject.put("stock_type", stock_type);
        jSONObject.put("label", "browser");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("pageUrl", url);
        Long value4 = adParamsBundle.LJ().getValue();
        long jLongValue3 = 0;
        if (value4 != null) {
            jLongValue = value4.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject2.put("ad_id", jLongValue);
        if (strLJIILIIL.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jSONObject2.put("log_extra", strLJIILIIL);
        }
        jSONObject.put("ext_json", jSONObject2);
        C19571511aw c19571511aw = C19571511aw.LIZ;
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
        if (longOrNull != null) {
            jLongValue2 = longOrNull.longValue();
        } else {
            jLongValue2 = 0;
        }
        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(string);
        if (longOrNull2 != null) {
            jLongValue3 = longOrNull2.longValue();
        }
        jSONObject.putOpt("ext_value", Long.valueOf(jLongValue3));
        String string2 = null;
        AdDownloadModel downloadModel = C19571511aw.LIZIZ(c19571511aw, jLongValue2, 0L, false, strLJIILIIL, url, strLJIILL, new DeepLink(strLJIILJJIL, value, value2), null, strLJIIIIZZ, null, null, false, 0, null, null, null, jSONObject, 0L, null, null, false, 2031238);
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
        Pair pairLIZ = C19572911bA.LIZ(null, downloadModel, 1);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("from", "lp_market");
        IntegerParam integerParam = adParamsBundle.LJIILLIIL;
        if (integerParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("appAdFrom");
        }
        Integer value5 = integerParam.getValue();
        if (value5 != null) {
            iIntValue = value5.intValue();
        }
        jSONObject3.put("biz_tag", C19572911bA.LIZJ(null, iIntValue));
        Long value6 = adParamsBundle.LJ().getValue();
        if (value6 != null) {
            string2 = value6.toString();
        }
        jSONObject3.put("ad_id", string2);
        jSONObject3.put("call_scene", downloadModel.getCallScene());
        jSONObject3.put("download_scene", 1);
        jSONObject3.put("log_extra", adParamsBundle.LJIIL());
        jSONObject3.put("web_url_check", ((Number) pairLIZ.getFirst()).intValue());
        jSONObject3.put("web_url_can_fix", ((Boolean) pairLIZ.getSecond()).booleanValue() ? 1 : 0);
        jSONObject3.put("compliance_data_from", downloadModel.isComplianceDataFromLogExtra() ? 1 : 0);
        jSONObject3.put("compliance_data", downloadModel.getComplianceData());
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Json("ad_download_check", jSONObject3);
        }
        DownloadUtils.LJ().tryOpenMarket(context, uri, downloadModel);
    }
}
