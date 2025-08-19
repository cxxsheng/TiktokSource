package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0wkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796900wkf {
    public final ApiCallbackData LIZ;
    public final JSONArray LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;

    public C1796900wkf(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("names", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZIZ = (JSONArray) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "names");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "names", "JSONArray");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("fields", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("from", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = "sdk";
        }
        String str = this.LIZLLL;
        if (str != null && !str.equals("sdk") && !this.LIZLLL.equals("host")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "from");
        }
    }
}
