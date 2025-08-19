package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2228701C4r {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final JSONObject LJII;
    public final String LJIIIIZZ;
    public final JSONArray LJIIIZ;
    public final Boolean LJIIJ;
    public final Boolean LJIIJJI;
    public final Boolean LJIIL;
    public final Boolean LJIILIIL;
    public final Boolean LJIILJJIL;
    public final Boolean LJIILL;
    public final Boolean LJIILLIIL;
    public final Boolean LJIIZILJ;
    public final String LJIJ;
    public final Long LJIJI;
    public final Boolean LJIJJ;

    public C2228701C4r(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("id", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "id");
        }
        Object param2 = apiInvokeInfo.getParam("isPrefetchRequest", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZJ = (Boolean) param2;
        } else {
            this.LIZJ = Boolean.FALSE;
        }
        Object param3 = apiInvokeInfo.getParam("url", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "url");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "url", "String");
            }
            this.LIZLLL = null;
        }
        String str2 = this.LIZLLL;
        if (str2 != null && str2.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "url");
        }
        Object param4 = apiInvokeInfo.getParam("method", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = "GET";
        }
        String str3 = this.LJ;
        if (str3 != null && !str3.equals("OPTIONS") && !this.LJ.equals("GET") && !this.LJ.equals("HEAD") && !this.LJ.equals("POST") && !this.LJ.equals("PUT") && !this.LJ.equals("DELETE") && !this.LJ.equals("TRACE") && !this.LJ.equals("CONNECT") && !this.LJ.equals("PATCH")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "method");
        }
        Object param5 = apiInvokeInfo.getParam("priority", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("data", String.class);
        if (param6 instanceof String) {
            this.LJI = (String) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("header", JSONObject.class);
        if (param7 instanceof JSONObject) {
            this.LJII = (JSONObject) param7;
        } else {
            this.LJII = null;
        }
        Object param8 = apiInvokeInfo.getParam("responseType", String.class);
        if (param8 instanceof String) {
            this.LJIIIIZZ = (String) param8;
        } else {
            this.LJIIIIZZ = "text";
        }
        Object param9 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
        if (param9 instanceof JSONArray) {
            this.LJIIIZ = (JSONArray) param9;
        } else {
            this.LJIIIZ = null;
        }
        Object param10 = apiInvokeInfo.getParam("usePrefetchCache", Boolean.class);
        if (param10 instanceof Boolean) {
            this.LJIIJ = (Boolean) param10;
        } else {
            this.LJIIJ = Boolean.FALSE;
        }
        Object param11 = apiInvokeInfo.getParam("useCloud", Boolean.class);
        if (param11 instanceof Boolean) {
            this.LJIIJJI = (Boolean) param11;
        } else {
            this.LJIIJJI = Boolean.FALSE;
        }
        Object param12 = apiInvokeInfo.getParam("withCommonParams", Boolean.class);
        if (param12 instanceof Boolean) {
            this.LJIIL = (Boolean) param12;
        } else {
            this.LJIIL = Boolean.FALSE;
        }
        Object param13 = apiInvokeInfo.getParam("appendHostCookie", Boolean.class);
        if (param13 instanceof Boolean) {
            this.LJIILIIL = (Boolean) param13;
        } else {
            this.LJIILIIL = Boolean.TRUE;
        }
        Object param14 = apiInvokeInfo.getParam("skipAddHostDomainCookie", Boolean.class);
        if (param14 instanceof Boolean) {
            this.LJIILJJIL = (Boolean) param14;
        } else {
            this.LJIILJJIL = Boolean.FALSE;
        }
        Object param15 = apiInvokeInfo.getParam("skipAddHostLoginCookie", Boolean.class);
        if (param15 instanceof Boolean) {
            this.LJIILL = (Boolean) param15;
        } else {
            this.LJIILL = Boolean.FALSE;
        }
        Object param16 = apiInvokeInfo.getParam("useTTNetWithHostParams", Boolean.class);
        if (param16 instanceof Boolean) {
            this.LJIILLIIL = (Boolean) param16;
        } else {
            this.LJIILLIIL = Boolean.FALSE;
        }
        Object param17 = apiInvokeInfo.getParam("withRequestEncrypt", Boolean.class);
        if (param17 instanceof Boolean) {
            this.LJIIZILJ = (Boolean) param17;
        } else {
            this.LJIIZILJ = Boolean.FALSE;
        }
        Object param18 = apiInvokeInfo.getParam("pluginId", String.class);
        if (param18 instanceof String) {
            this.LJIJ = (String) param18;
        } else {
            this.LJIJ = null;
        }
        Object param19 = apiInvokeInfo.getParam("timeout", Long.class);
        if (param19 instanceof Long) {
            this.LJIJI = (Long) param19;
        } else {
            this.LJIJI = 0L;
        }
        Object param20 = apiInvokeInfo.getParam("enableCache", Boolean.class);
        if (param20 instanceof Boolean) {
            this.LJIJJ = (Boolean) param20;
        } else {
            this.LJIJJ = Boolean.FALSE;
        }
    }
}
