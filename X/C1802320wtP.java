package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1802320wtP {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1802320wtP(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("key", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "key");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "key", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("cacheType", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cacheType");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cacheType", "String");
        }
        this.LIZJ = null;
    }
}
