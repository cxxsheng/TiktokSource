package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1Bxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2226201Bxv {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final JSONObject LJFF;
    public final String LJI;

    public C2226201Bxv(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("container_type", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = "lynx_card";
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("lynx_popup") && !this.LIZIZ.equals("lynx_card") && !this.LIZIZ.equals("lynx_page")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "container_type");
        }
        Object param2 = apiInvokeInfo.getParam("inMainProcess", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZJ = (Boolean) param2;
        } else {
            this.LIZJ = Boolean.FALSE;
        }
        Object param3 = apiInvokeInfo.getParam("schema", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "schema");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "schema", "String");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("initialData", JSONObject.class);
        if (param4 instanceof JSONObject) {
            this.LJ = (JSONObject) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("globalProps", JSONObject.class);
        if (param5 instanceof JSONObject) {
            this.LJFF = (JSONObject) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("tag", String.class);
        if (param6 instanceof String) {
            this.LJI = (String) param6;
        } else {
            this.LJI = null;
        }
    }
}
