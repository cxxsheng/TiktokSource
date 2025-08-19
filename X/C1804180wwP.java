package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804180wwP {
    public final ApiCallbackData LIZ;
    public final Float LIZIZ;

    public C1804180wwP(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("value", Float.class);
        if (param instanceof Float) {
            this.LIZIZ = (Float) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "value");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "value", "Float");
        }
        this.LIZIZ = null;
    }
}
