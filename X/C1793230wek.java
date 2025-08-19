package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793230wek {
    public final ApiCallbackData LIZ;
    public final Object LIZIZ;

    public C1793230wek(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("webViewId", Integer.class);
        if (!(param instanceof Integer)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "webViewId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "webViewId", "Integer");
            }
        }
        Object param2 = apiInvokeInfo.getParam("cameraId", Object.class);
        if (param2 instanceof Object) {
            this.LIZIZ = param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cameraId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cameraId", "Object");
        }
        this.LIZIZ = null;
    }
}
