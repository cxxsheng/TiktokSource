package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796860wkb {
    public final ApiCallbackData LIZ;
    public final JSONObject LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C1796860wkb(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("sdkInfo", JSONObject.class);
        if (param instanceof JSONObject) {
            this.LIZIZ = (JSONObject) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "sdkInfo");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "sdkInfo", "JSONObject");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("invokeType", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "invokeType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "invokeType", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "invokeType");
        }
        Object param3 = apiInvokeInfo.getParam("invokeSource", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "invokeSource");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "invokeSource", "String");
            }
            this.LIZLLL = null;
        }
        String str2 = this.LIZLLL;
        if (str2 != null && str2.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "invokeSource");
        }
    }
}
