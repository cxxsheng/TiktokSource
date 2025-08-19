package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793910wfq {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public C1793910wfq(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("operationType", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("play") && !this.LIZIZ.equals("pause") && !this.LIZIZ.equals("stop") && !this.LIZIZ.equals("seek")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
        }
        Object param2 = apiInvokeInfo.getParam("currentTime", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
        } else {
            this.LIZJ = null;
        }
    }
}
