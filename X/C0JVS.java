package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0JVS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JVS {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;
    public final JSONArray LIZJ;

    public C0JVS(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("quality", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            this.LIZIZ = 80;
        }
        Object param2 = apiInvokeInfo.getParam("src", JSONArray.class);
        if (param2 instanceof JSONArray) {
            this.LIZJ = (JSONArray) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "src");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "src", "JSONArray");
        }
        this.LIZJ = null;
    }
}
