package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YUT, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YUT {
    public static void LIZ(String str, String str2, String str3) {
        LIZIZ("click", str, str2, str3);
    }

    public static void onRawAdHideAppEvent(Context context, AwemeRawAd awemeRawAd, String str) {
        if (context != null && awemeRawAd != null && !TextUtils.isEmpty(str)) {
            C21400218iD.LIZIZ().LJ(str, awemeRawAd, "hide_app", null).LJIIIZ();
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refer", str3);
            jSONObject.put("log_extra", str4);
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            jSONObject.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), C21403418ij.LIZ(str2)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sea.log.sea112", "gseaext1j", "org/json/JSONException", ProfileManager.VERSION);
        }
        iAdLogServiceLIZIZ.LJFF("result_ad", str, str2, jSONObject);
    }
}
