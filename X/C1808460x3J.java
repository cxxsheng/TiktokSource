package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0x3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808460x3J {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Integer LJI;

    public C1808460x3J(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("cid", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cid");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cid", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("mob_ext", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("secret_type", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "secret_type");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "secret_type", "Integer");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("enter_method", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            if (param4 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "enter_method");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "enter_method", "String");
            }
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("enter_from", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            if (param5 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "enter_from");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "enter_from", "String");
            }
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("source_type", Integer.class);
        if (param6 instanceof Integer) {
            this.LJI = (Integer) param6;
            return;
        }
        if (param6 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "source_type");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "source_type", "Integer");
        }
        this.LJI = null;
    }
}
