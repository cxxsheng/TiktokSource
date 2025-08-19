package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0J3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490000J3j {
    public final ApiCallbackData LIZ;
    public final Boolean LIZIZ;

    public C490000J3j(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("enableDebug", Boolean.class);
        if (param instanceof Boolean) {
            this.LIZIZ = (Boolean) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "enableDebug");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "enableDebug", "Boolean");
        }
        this.LIZIZ = null;
    }
}
