package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1CDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231121CDz {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C2231121CDz(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("videoId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "videoId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "videoId", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("type", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
        }
        this.LIZJ = null;
    }
}
