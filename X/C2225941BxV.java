package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1BxV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225941BxV {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public C2225941BxV(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("schema", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "schema");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "schema", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "schema");
        }
        Object param2 = apiInvokeInfo.getParam("isShow", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZJ = (Boolean) param2;
        } else {
            this.LIZJ = null;
        }
    }
}
