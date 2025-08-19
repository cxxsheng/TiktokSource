package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0x3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808790x3q {
    public final ApiCallbackData LIZ;
    public final Boolean LIZIZ;

    public C1808790x3q(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("enable", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZIZ = (Boolean) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "enable");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "enable", "Boolean");
        }
        this.LIZIZ = null;
    }
}
