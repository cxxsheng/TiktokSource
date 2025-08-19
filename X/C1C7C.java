package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.1C7C, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C7C {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final JSONArray LJI;
    public final Long LJII;
    public final Long LJIIIIZZ;
    public final Boolean LJIIIZ;

    public C1C7C(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("operateType", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operateType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operateType", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("create") && !this.LIZIZ.equals("bind") && !this.LIZIZ.equals("close") && !this.LIZIZ.equals("connect") && !this.LIZIZ.equals("send") && !this.LIZIZ.equals("write")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "operateType");
        }
        Object param2 = apiInvokeInfo.getParam("socketId", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("port", Integer.class);
        if (param3 instanceof Integer) {
            this.LIZLLL = (Integer) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("address", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("message", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
        if (param6 instanceof JSONArray) {
            this.LJI = (JSONArray) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("offset", Long.class);
        if (param7 instanceof Long) {
            this.LJII = (Long) param7;
        } else {
            this.LJII = null;
        }
        Object param8 = apiInvokeInfo.getParam("length", Long.class);
        if (param8 instanceof Long) {
            this.LJIIIIZZ = (Long) param8;
        } else {
            this.LJIIIIZZ = null;
        }
        Object param9 = apiInvokeInfo.getParam("setBroadcast", Boolean.class);
        if (param9 instanceof Boolean) {
            this.LJIIIZ = (Boolean) param9;
        } else {
            this.LJIIIZ = Boolean.FALSE;
        }
    }
}
