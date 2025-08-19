package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1C3q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228431C3q {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public final Boolean LJI;
    public final Boolean LJII;

    public C2228431C3q(ApiInvokeInfo apiInvokeInfo) {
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
        Object param2 = apiInvokeInfo.getParam("header", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("method", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = "GET";
        }
        String str = this.LIZLLL;
        if (str != null && !str.equals("GET") && !this.LIZLLL.equals("POST")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "method");
        }
        Object param4 = apiInvokeInfo.getParam("data", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("isInner", Boolean.class);
        if (param5 instanceof Boolean) {
            this.LJFF = (Boolean) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("appendHostCookie", Boolean.class);
        if (param6 instanceof Boolean) {
            this.LJI = (Boolean) param6;
        } else {
            this.LJI = Boolean.TRUE;
        }
        Object param7 = apiInvokeInfo.getParam("useTTNetWithHostParams", Boolean.class);
        if (param7 instanceof Boolean) {
            this.LJII = (Boolean) param7;
        } else {
            this.LJII = Boolean.FALSE;
        }
    }
}
