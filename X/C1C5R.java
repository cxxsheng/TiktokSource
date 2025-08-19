package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1C5R, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C5R {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;
    public final JSONObject LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;
    public final Long LJIIIZ;
    public final String LJIIJ;

    public C1C5R(ApiInvokeInfo apiInvokeInfo) {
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
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "url");
        }
        Object param2 = apiInvokeInfo.getParam("method", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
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
        Object param4 = apiInvokeInfo.getParam("name", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            if (param4 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "name");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "name", "String");
            }
            this.LJ = null;
        }
        String str3 = this.LJ;
        if (str3 != null && str3.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "name");
        }
        Object param5 = apiInvokeInfo.getParam("header", JSONObject.class);
        if (param5 instanceof JSONObject) {
            this.LJFF = (JSONObject) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("formData", JSONObject.class);
        if (param6 instanceof JSONObject) {
            this.LJI = (JSONObject) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("useCloud", Boolean.class);
        if (param7 instanceof Boolean) {
            this.LJII = (Boolean) param7;
        } else {
            this.LJII = Boolean.FALSE;
        }
        Object param8 = apiInvokeInfo.getParam("appendHostCookie", Boolean.class);
        if (param8 instanceof Boolean) {
            this.LJIIIIZZ = (Boolean) param8;
        } else {
            this.LJIIIIZZ = Boolean.TRUE;
        }
        Object param9 = apiInvokeInfo.getParam("timeout", Long.class);
        if (param9 instanceof Long) {
            this.LJIIIZ = (Long) param9;
        } else {
            this.LJIIIZ = 0L;
        }
        Object param10 = apiInvokeInfo.getParam("pluginId", String.class);
        if (param10 instanceof String) {
            this.LJIIJ = (String) param10;
        } else {
            this.LJIIJ = null;
        }
    }
}
