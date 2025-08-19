package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.1Byx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226841Byx {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONArray LIZJ;

    public C2226841Byx(ApiInvokeInfo apiInvokeInfo) {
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
        Object param2 = apiInvokeInfo.getParam("events", JSONArray.class);
        if (param2 instanceof JSONArray) {
            this.LIZJ = (JSONArray) param2;
        } else {
            this.LIZJ = null;
        }
    }
}
