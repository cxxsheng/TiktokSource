package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0J9x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491700J9x {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C491700J9x(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("eventName", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "eventName");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "eventName", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("data", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param2;
        } else {
            this.LIZJ = null;
        }
    }
}
