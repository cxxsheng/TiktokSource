package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224801Bvf {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Long LIZJ;

    public C2224801Bvf(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("fd", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "fd");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "fd", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("length", Long.class);
        if (param2 instanceof Long) {
            this.LIZJ = (Long) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "length");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "length", "Long");
        }
        this.LIZJ = null;
    }
}
