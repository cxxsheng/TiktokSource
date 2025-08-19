package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227661C0r {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public C2227661C0r(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("points", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "points");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "points", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("is_collect", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
        } else {
            this.LIZJ = 0;
        }
        Integer num = this.LIZJ;
        if (num != null && !num.equals(0) && !this.LIZJ.equals(1)) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "is_collect");
        }
    }
}
