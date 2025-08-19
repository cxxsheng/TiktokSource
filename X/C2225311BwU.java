package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.1BwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225311BwU {
    public final ApiCallbackData LIZ;
    public final JSONArray LIZIZ;

    public C2225311BwU(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("urls", JSONArray.class);
        if (param instanceof JSONArray) {
            this.LIZIZ = (JSONArray) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "urls");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "urls", "JSONArray");
        }
        this.LIZIZ = null;
    }
}
