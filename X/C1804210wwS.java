package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804210wwS {
    public final ApiCallbackData LIZ;
    public final Object LIZIZ;

    public C1804210wwS(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("data", Object.class);
        if (param instanceof Object) {
            this.LIZIZ = param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "data");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "data", "Object");
        }
        this.LIZIZ = null;
    }
}
