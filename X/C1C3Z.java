package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C3Z, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C3Z {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public C1C3Z(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("requestTaskId", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "requestTaskId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "requestTaskId", "Integer");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("operationType", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("abort")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
        }
    }
}
