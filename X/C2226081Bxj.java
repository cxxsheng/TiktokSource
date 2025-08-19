package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1Bxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226081Bxj {
    public final ApiCallbackData LIZ;
    public final JSONObject LIZIZ;

    public C2226081Bxj(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("words", JSONObject.class);
        if (param instanceof JSONObject) {
            this.LIZIZ = (JSONObject) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "words");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "words", "JSONObject");
        }
        this.LIZIZ = null;
    }
}
