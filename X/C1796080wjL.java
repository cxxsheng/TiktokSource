package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796080wjL {
    public final ApiCallbackData LIZ;

    public C1796080wjL(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("tag", String.class);
        if (!(param instanceof String)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "tag");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "tag", "String");
            }
        }
        Object param2 = apiInvokeInfo.getParam("label", String.class);
        if (!(param2 instanceof String)) {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "label");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "label", "String");
            }
        }
        boolean z = apiInvokeInfo.getParam("has_ad_info", Boolean.class) instanceof Boolean;
        boolean z2 = apiInvokeInfo.getParam("creative_id", String.class) instanceof String;
        boolean z3 = apiInvokeInfo.getParam("log_extra", String.class) instanceof String;
        boolean z4 = apiInvokeInfo.getParam("group_id", String.class) instanceof String;
        boolean z5 = apiInvokeInfo.getParam("extParam", JSONObject.class) instanceof JSONObject;
    }
}
