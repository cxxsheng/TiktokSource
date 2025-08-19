package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0JHI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JHI {
    public final ApiCallbackData LIZ;
    public final JSONObject LIZIZ;

    public C0JHI(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("data", JSONObject.class);
        if (param instanceof JSONObject) {
            this.LIZIZ = (JSONObject) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "data");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "data", "JSONObject");
        }
        this.LIZIZ = null;
    }
}
