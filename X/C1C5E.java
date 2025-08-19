package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C5E, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C5E {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Long LJI;
    public final JSONArray LJII;

    public C1C5E(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("envID", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "envID");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "envID", "String");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("header", JSONObject.class);
        if (param3 instanceof JSONObject) {
            this.LIZLLL = (JSONObject) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("method", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = "GET";
        }
        String str = this.LJ;
        if (str != null && !str.equals("OPTIONS") && !this.LJ.equals("GET") && !this.LJ.equals("POST") && !this.LJ.equals("PUT") && !this.LJ.equals("DELETE") && !this.LJ.equals("TRACE") && !this.LJ.equals("PATCH")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "method");
        }
        Object param5 = apiInvokeInfo.getParam("body", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("timeout", Long.class);
        if (param6 instanceof Long) {
            this.LJI = (Long) param6;
        } else {
            this.LJI = 60000L;
        }
        Object param7 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
        if (param7 instanceof JSONArray) {
            this.LJII = (JSONArray) param7;
        } else {
            this.LJII = null;
        }
    }
}
