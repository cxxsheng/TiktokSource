package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796690wkK {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public C1796690wkK(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("webviewId", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "webviewId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "webviewId", "Integer");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("livePreviewId", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "livePreviewId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "livePreviewId", "Integer");
        }
        this.LIZJ = null;
    }
}
