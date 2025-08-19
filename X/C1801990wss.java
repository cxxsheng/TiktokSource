package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801990wss {
    public final ApiCallbackData LIZ;

    public C1801990wss(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        boolean z = apiInvokeInfo.getParam("type", String.class) instanceof String;
        boolean z2 = apiInvokeInfo.getParam("schema", String.class) instanceof String;
        Object param = apiInvokeInfo.getParam("data", JSONObject.class);
        if (!(param instanceof JSONObject)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "data");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "data", "JSONObject");
            }
        }
    }
}
