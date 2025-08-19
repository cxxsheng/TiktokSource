package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C58, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C58 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public final JSONObject LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Long LJIIIZ;
    public final JSONArray LJIIJ;

    public C1C58(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("id", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "String");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("envID", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "envID");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "envID", "String");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("serviceID", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            if (param4 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "serviceID");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "serviceID", "String");
            }
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("usePrefetchCache", Boolean.class);
        if (param5 instanceof Boolean) {
            this.LJFF = (Boolean) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("header", JSONObject.class);
        if (param6 instanceof JSONObject) {
            this.LJI = (JSONObject) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("method", String.class);
        if (param7 instanceof String) {
            this.LJII = (String) param7;
        } else {
            this.LJII = "GET";
        }
        String str = this.LJII;
        if (str != null && !str.equals("OPTIONS") && !this.LJII.equals("GET") && !this.LJII.equals("POST") && !this.LJII.equals("PUT") && !this.LJII.equals("DELETE") && !this.LJII.equals("TRACE") && !this.LJII.equals("PATCH")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "method");
        }
        Object param8 = apiInvokeInfo.getParam("body", String.class);
        if (param8 instanceof String) {
            this.LJIIIIZZ = (String) param8;
        } else {
            this.LJIIIIZZ = null;
        }
        Object param9 = apiInvokeInfo.getParam("timeout", Long.class);
        if (param9 instanceof Long) {
            this.LJIIIZ = (Long) param9;
        } else {
            this.LJIIIZ = 60000L;
        }
        Object param10 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
        if (param10 instanceof JSONArray) {
            this.LJIIJ = (JSONArray) param10;
        } else {
            this.LJIIJ = null;
        }
    }
}
