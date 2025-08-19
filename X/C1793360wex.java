package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793360wex {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C1793360wex(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("backgroundColor", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "backgroundColor");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "backgroundColor", "String");
        }
        this.LIZIZ = null;
    }
}
