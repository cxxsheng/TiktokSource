package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226061Bxh {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;

    public C2226061Bxh(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("url", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "url");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "url", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("referer", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "referer");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "referer", "String");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("x", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
        } else {
            this.LIZLLL = 0;
        }
        Object param4 = apiInvokeInfo.getParam("y", Integer.class);
        if (param4 instanceof Integer) {
            this.LJ = (Integer) param4;
        } else {
            this.LJ = 0;
        }
        Object param5 = apiInvokeInfo.getParam("width", Integer.class);
        if (param5 instanceof Integer) {
            this.LJFF = (Integer) param5;
        } else {
            this.LJFF = 0;
        }
        Object param6 = apiInvokeInfo.getParam("height", Integer.class);
        if (param6 instanceof Integer) {
            this.LJI = (Integer) param6;
        } else {
            this.LJI = 0;
        }
    }
}
