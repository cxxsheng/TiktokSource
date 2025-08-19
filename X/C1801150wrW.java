package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801150wrW {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C1801150wrW(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("phoneNumber", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "phoneNumber");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "phoneNumber", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "phoneNumber");
        }
    }
}
