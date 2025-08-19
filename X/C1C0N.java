package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C0N, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C0N {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C1C0N(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("pageUrl", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "pageUrl");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "pageUrl", "String");
        }
        this.LIZIZ = null;
    }
}
