package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.1C0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227691C0u {
    public final ApiCallbackData LIZ;
    public final JSONArray LIZIZ;
    public final String LIZJ;

    public C2227691C0u(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("points", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZIZ = (JSONArray) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "points");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "points", "JSONArray");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("routeId", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "routeId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "routeId", "String");
        }
        this.LIZJ = null;
    }
}
