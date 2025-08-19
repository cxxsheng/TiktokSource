package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wtf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1802480wtf {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C1802480wtf(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("pluginId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "pluginId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "pluginId", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("key", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "key");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "key", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "key");
        }
        Object param3 = apiInvokeInfo.getParam("data", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "data");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "data", "String");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("dataType", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
            return;
        }
        if (param4 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "dataType");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "dataType", "String");
        }
        this.LJ = null;
    }
}
