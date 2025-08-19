package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800550wqY {
    public final ApiCallbackData LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public C1800550wqY(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("scopes", JSONObject.class);
        if (param instanceof JSONObject) {
            this.LIZIZ = (JSONObject) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "scopes");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "scopes", "JSONObject");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("commentId", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("notSkipConfirm", Boolean.class);
        if (param3 instanceof Boolean) {
            this.LIZLLL = (Boolean) param3;
        } else {
            this.LIZLLL = Boolean.FALSE;
        }
    }
}
