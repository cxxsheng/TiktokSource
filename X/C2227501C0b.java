package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227501C0b {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;

    public C2227501C0b(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("inputId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("textAreaId", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("cursor", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cursor");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cursor", "Integer");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("value", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
            return;
        }
        if (param4 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "value");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "value", "String");
        }
        this.LJ = null;
    }
}
