package X;

import com.bytedance.sdk.account.api.call.BaseApiResponse;
import org.json.JSONObject;

/* renamed from: X.0VGZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VGZ extends C798910VFm {
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C0VGZ(BaseApiResponse baseApiResponse, String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        super(baseApiResponse.success);
        copyFromBase(baseApiResponse);
        boolean z = baseApiResponse instanceof C798910VFm;
        this.LIZLLL = str;
        this.LIZ = str2;
        JSONObject jSONObject = baseApiResponse.result;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
            this.LIZIZ = jSONObjectOptJSONObject.optInt("multi_account_logout_type");
            this.LIZJ = jSONObjectOptJSONObject.optString("to_sec_uid");
        }
    }
}
