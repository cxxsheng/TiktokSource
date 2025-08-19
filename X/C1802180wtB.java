package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wtB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1802180wtB {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C1802180wtB(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("key", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "key");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "key", "String");
        }
        this.LIZIZ = null;
    }
}
