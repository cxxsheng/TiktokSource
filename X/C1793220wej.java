package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793220wej {
    public final ApiCallbackData LIZ;
    public final Object LIZIZ;
    public final Integer LIZJ;

    public C1793220wej(ApiInvokeInfo apiInvokeInfo) {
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
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cameraId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cameraId", "Object");
            }
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("timeoutCallbackId", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZJ = (Integer) param3;
            return;
        }
        if (param3 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "timeoutCallbackId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "timeoutCallbackId", "Integer");
        }
        this.LIZJ = null;
    }
}
