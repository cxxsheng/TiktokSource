package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wjy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1796470wjy {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;

    public C1796470wjy(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("buttonId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "buttonId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "buttonId", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("type", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("show") && !this.LIZJ.equals("update") && !this.LIZJ.equals("hide") && !this.LIZJ.equals("destroy")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
        }
        Object param3 = apiInvokeInfo.getParam("text", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("image", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("style", JSONObject.class);
        if (param5 instanceof JSONObject) {
            this.LJFF = (JSONObject) param5;
        } else {
            this.LJFF = null;
        }
    }
}
