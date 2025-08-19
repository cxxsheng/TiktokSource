package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19557811Wz {
    public final int LIZ = 15;

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("show_auth", 0);
            jSONObject.putOpt("download_permit", 0);
            jSONObject.putOpt("appstore_permit", 0);
            jSONObject.putOpt("market_online_status", Integer.valueOf(this.LIZ));
            jSONObject.putOpt("hijack_permit", 0);
            jSONObject.putOpt("hijack_url", null);
            jSONObject.putOpt("request_duration", 0L);
            jSONObject.putOpt("back_web_url", null);
            if (!TextUtils.isEmpty(null)) {
                jSONObject.putOpt("hw_app_id", null);
            }
            if (!TextUtils.isEmpty(null)) {
                jSONObject.putOpt("deep_link", null);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.ComplianceResult", "generateComplianceResultReport", "org/json/JSONException", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, e, "generateComplianceResultReport");
        }
        return jSONObject;
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("show_auth", 0);
            jSONObject.putOpt("download_permit", 0);
            jSONObject.putOpt("appstore_permit", 0);
            jSONObject.putOpt("market_online_status", Integer.valueOf(this.LIZ));
            jSONObject.putOpt("hijack_permit", 0);
            jSONObject.putOpt(Constants.PACKAGE_NAME, null);
            jSONObject.putOpt("hijack_url", null);
            jSONObject.putOpt("code", 0);
            jSONObject.putOpt("message", null);
            jSONObject.putOpt("request_duration", 0L);
            jSONObject.putOpt("auth_info", new JSONObject());
            jSONObject.putOpt("status", new JSONObject());
            jSONObject.putOpt("back_web_url", null);
            jSONObject.putOpt("hw_app_id", null);
            jSONObject.putOpt("deep_link", null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.com6.ComplianceResult", "tj", "org/json/JSONException", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, e, "ComplianceResult toJson");
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }
}
