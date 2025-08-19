package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1Bxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226141Bxp {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;
    public final Boolean LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public C2226141Bxp(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("container_type", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = "lynx_popup";
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("lynx_popup") && !this.LIZIZ.equals("lynx_card") && !this.LIZIZ.equals("lynx_page")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "container_type");
        }
        Object param2 = apiInvokeInfo.getParam("schema", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "schema");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "schema", "String");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("show_level", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = "page";
        }
        String str2 = this.LIZLLL;
        if (str2 != null && !str2.equals("page") && !this.LIZLLL.equals("app")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "show_level");
        }
        Object param4 = apiInvokeInfo.getParam("webviewId", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("extraInfo", JSONObject.class);
        if (param5 instanceof JSONObject) {
            this.LJFF = (JSONObject) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("delay2LCP", Boolean.class);
        if (param6 instanceof Boolean) {
            this.LJI = (Boolean) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("_from", String.class);
        if (param7 instanceof String) {
            this.LJII = (String) param7;
        } else {
            this.LJII = "tmar";
        }
        Object param8 = apiInvokeInfo.getParam("tag", String.class);
        if (param8 instanceof String) {
            this.LJIIIIZZ = (String) param8;
        } else {
            this.LJIIIIZZ = null;
        }
    }
}
