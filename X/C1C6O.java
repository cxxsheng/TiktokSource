package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C6O, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C6O {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final JSONArray LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;
    public final JSONObject LJIIJ;

    public C1C6O(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("socketTaskId", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "socketTaskId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "socketTaskId", "Integer");
            }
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
        Object param5 = apiInvokeInfo.getParam("operationType", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            if (param5 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
            }
            this.LJFF = null;
        }
        String str = this.LJFF;
        if (str != null && !str.equals("send") && !this.LJFF.equals("close") && !this.LJFF.equals("join_group") && !this.LJFF.equals("exit_group")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
        }
        Object param6 = apiInvokeInfo.getParam("data", String.class);
        if (param6 instanceof String) {
            this.LJI = (String) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
        if (param7 instanceof JSONArray) {
            this.LJII = (JSONArray) param7;
        } else {
            this.LJII = null;
        }
        Object param8 = apiInvokeInfo.getParam("code", Integer.class);
        if (param8 instanceof Integer) {
            this.LJIIIIZZ = (Integer) param8;
        } else {
            this.LJIIIIZZ = 1000;
        }
        Object param9 = apiInvokeInfo.getParam(MiPushCommandMessage.KEY_REASON, String.class);
        if (param9 instanceof String) {
            this.LJIIIZ = (String) param9;
        } else {
            this.LJIIIZ = "normal close";
        }
        Object param10 = apiInvokeInfo.getParam("extensionInfo", JSONObject.class);
        if (param10 instanceof JSONObject) {
            this.LJIIJ = (JSONObject) param10;
        } else {
            this.LJIIJ = null;
        }
    }
}
