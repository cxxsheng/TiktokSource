package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795940wj7 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1795940wj7(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("mapId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "mapId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "mapId", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("id", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "id");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "id", "String");
            }
            this.LIZJ = null;
        }
        boolean z = apiInvokeInfo.getParam("src", String.class) instanceof String;
        boolean z2 = apiInvokeInfo.getParam("bounds", JSONObject.class) instanceof JSONObject;
        boolean z3 = apiInvokeInfo.getParam("visible", Boolean.class) instanceof Boolean;
        boolean z4 = apiInvokeInfo.getParam("zindex", Double.class) instanceof Double;
        boolean z5 = apiInvokeInfo.getParam("opacity", Double.class) instanceof Double;
    }
}
