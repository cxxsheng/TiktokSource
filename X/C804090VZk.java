package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.account.group_onekey.BaseAccountGroupAuthActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804090VZk extends AbsApiCall<CommonRequestResponse> {
    public final /* synthetic */ BaseAccountGroupAuthActivity c;
    public final /* synthetic */ long d;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    public final void onResponse(BaseApiResponse baseApiResponse) throws JSONException {
        Boolean boolValueOf;
        Integer numValueOf;
        String str;
        int i;
        String str2;
        JSONObject jSONObject;
        CommonRequestResponse commonRequestResponse = (CommonRequestResponse) baseApiResponse;
        String str3 = this.c.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRequestGetTokenCallback(), onResponse, success=");
        if (commonRequestResponse != null) {
            boolValueOf = Boolean.valueOf(commonRequestResponse.success);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", ");
        sb.append("error=");
        if (commonRequestResponse != null) {
            numValueOf = Integer.valueOf(commonRequestResponse.error);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", errorMsg=");
        if (commonRequestResponse != null) {
            str = commonRequestResponse.errorMsg;
        } else {
            str = null;
        }
        sb.append(str);
        C0VYC.LIZLLL(str3, StringBuilderCache.release(sb));
        this.c.q = System.currentTimeMillis();
        this.c.l = SystemClock.elapsedRealtime() - this.d;
        this.c.LIZJ();
        if (commonRequestResponse != null && commonRequestResponse.success && (jSONObject = commonRequestResponse.data) != null) {
            String strOptString = jSONObject.optString("token");
            if (strOptString == null) {
                strOptString = "";
            }
            if (strOptString.length() > 0) {
                this.c.LIZ(0, strOptString, null, "default");
                return;
            } else {
                this.c.LIZ(-3, "", "authToken is null", "default");
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("server error:");
        if (commonRequestResponse != null) {
            i = commonRequestResponse.error;
        } else {
            i = -1;
        }
        sb2.append(i);
        sb2.append(',');
        if (commonRequestResponse == null || (str2 = commonRequestResponse.errorMsg) == null) {
            str2 = "unknown";
        }
        sb2.append(str2);
        this.c.LIZ(-3, "", StringBuilderCache.release(sb2), "default");
    }

    public C804090VZk(BaseAccountGroupAuthActivity baseAccountGroupAuthActivity, long j) {
        this.c = baseAccountGroupAuthActivity;
        this.d = j;
    }
}
