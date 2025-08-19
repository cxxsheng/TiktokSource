package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1C6D, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C6D {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final JSONArray LIZLLL;
    public final Boolean LJ;
    public final String LJFF;

    public C1C6D(ApiInvokeInfo apiInvokeInfo) {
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
        Object param2 = apiInvokeInfo.getParam("header", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("protocols", JSONArray.class);
        if (param3 instanceof JSONArray) {
            this.LIZLLL = (JSONArray) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("useDouyinCloud", Boolean.class);
        if (param4 instanceof Boolean) {
            this.LJ = (Boolean) param4;
        } else {
            this.LJ = Boolean.FALSE;
        }
        Object param5 = apiInvokeInfo.getParam("socketType", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            this.LJFF = "tradition";
        }
        String str2 = this.LJFF;
        if (str2 != null && !str2.equals("tradition") && !this.LJFF.equals("ttnet")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "socketType");
        }
    }
}
