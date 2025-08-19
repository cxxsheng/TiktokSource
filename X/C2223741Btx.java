package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Btx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223741Btx {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C2223741Btx(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("unitId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "unitId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "unitId", "String");
        }
        this.LIZIZ = null;
    }
}
