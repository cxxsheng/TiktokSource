package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495530JOq {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public C495530JOq(ApiInvokeInfo apiInvokeInfo) {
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
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "key");
        }
        Object param2 = apiInvokeInfo.getParam("needDecrypt", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZJ = (Boolean) param2;
        } else {
            this.LIZJ = null;
        }
    }
}
