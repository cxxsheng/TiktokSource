package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Eug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300631Eug {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;

    public C2300631Eug(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("packageName", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "packageName");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "packageName", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("withMetaData", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZJ = (Boolean) param2;
        } else {
            this.LIZJ = Boolean.FALSE;
        }
    }
}
