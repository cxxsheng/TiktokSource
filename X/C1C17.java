package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1C17, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C17 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final String LJ;

    public C1C17(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("url", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "url");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "url", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("method", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = "GET";
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("OPTIONS") && !this.LIZJ.equals("GET") && !this.LIZJ.equals("HEAD") && !this.LIZJ.equals("POST") && !this.LIZJ.equals("PUT") && !this.LIZJ.equals("DELETE") && !this.LIZJ.equals("TRACE") && !this.LIZJ.equals("CONNECT")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "method");
        }
        Object param3 = apiInvokeInfo.getParam("data", JSONObject.class);
        if (param3 instanceof JSONObject) {
            this.LIZLLL = (JSONObject) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("header", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
    }
}
