package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1BxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225801BxH {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C2225801BxH(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("containerId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "containerId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "containerId", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("params", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "params");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "params", "JSONObject");
        }
        this.LIZJ = null;
    }
}
