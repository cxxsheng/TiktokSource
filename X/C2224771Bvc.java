package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224771Bvc {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final Long LJ;

    public C2224771Bvc(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("fd", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "fd");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "fd", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("offset", Long.class);
        if (param2 instanceof Long) {
            this.LIZJ = (Long) param2;
        } else {
            this.LIZJ = 0L;
        }
        Object param3 = apiInvokeInfo.getParam("length", Long.class);
        if (param3 instanceof Long) {
            this.LIZLLL = (Long) param3;
        } else {
            this.LIZLLL = 0L;
        }
        Object param4 = apiInvokeInfo.getParam("position", Long.class);
        if (param4 instanceof Long) {
            this.LJ = (Long) param4;
        } else {
            this.LJ = null;
        }
    }
}
