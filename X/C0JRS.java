package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JRS, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JRS {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C0JRS(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("webViewId", Integer.class);
        if (!(param instanceof Integer)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "webViewId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "webViewId", "Integer");
            }
        }
        Object param2 = apiInvokeInfo.getParam("htmlId", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "htmlId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "htmlId", "String");
        }
        this.LIZIZ = null;
    }
}
