package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1C13, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C13 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C1C13(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(Constants.APP_ID, String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, Constants.APP_ID);
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, Constants.APP_ID, "String");
        }
        this.LIZIZ = null;
    }
}
