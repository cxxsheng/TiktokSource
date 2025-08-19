package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0whE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794770whE {
    public final ApiCallbackData LIZ;
    public final JSONArray LIZIZ;
    public final String LIZJ;

    public C1794770whE(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("fields", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZIZ = (JSONArray) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "fields");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "fields", "JSONArray");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("priority", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = "sdk";
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("sdk") && !this.LIZJ.equals("host")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "priority");
        }
    }
}
