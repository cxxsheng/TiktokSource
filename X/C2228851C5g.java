package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228851C5g {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Integer LJFF;

    public C2228851C5g(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("envID", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "envID");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "envID", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("cloudPath", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "cloudPath");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "cloudPath", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "cloudPath");
        }
        Object param3 = apiInvokeInfo.getParam("filePath", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "filePath");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "filePath", "String");
            }
            this.LIZLLL = null;
        }
        String str2 = this.LIZLLL;
        if (str2 != null && str2.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "filePath");
        }
        Object param4 = apiInvokeInfo.getParam("timeout", Long.class);
        if (param4 instanceof Long) {
            this.LJ = (Long) param4;
        } else {
            this.LJ = 60000L;
        }
        Object param5 = apiInvokeInfo.getParam("uploadTaskId", Integer.class);
        if (param5 instanceof Integer) {
            this.LJFF = (Integer) param5;
        } else {
            this.LJFF = null;
        }
    }
}
