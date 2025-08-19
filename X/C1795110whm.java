package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0whm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795110whm {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public C1795110whm(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("audioId", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "audioId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "audioId", "Integer");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("operationType", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("play") && !this.LIZJ.equals("pause") && !this.LIZJ.equals("stop") && !this.LIZJ.equals("seek")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
        }
        Object param3 = apiInvokeInfo.getParam("currentTime", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
        } else {
            this.LIZLLL = null;
        }
    }
}
