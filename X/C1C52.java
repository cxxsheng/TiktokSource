package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1C52, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C52 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final Long LJI;
    public final String LJII;

    public C1C52(ApiInvokeInfo apiInvokeInfo) {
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
        Object param3 = apiInvokeInfo.getParam("filePath", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("useCloud", Boolean.class);
        if (param4 instanceof Boolean) {
            this.LJ = (Boolean) param4;
        } else {
            this.LJ = Boolean.FALSE;
        }
        Object param5 = apiInvokeInfo.getParam("appendHostCookie", Boolean.class);
        if (param5 instanceof Boolean) {
            this.LJFF = (Boolean) param5;
        } else {
            this.LJFF = Boolean.TRUE;
        }
        Object param6 = apiInvokeInfo.getParam("timeout", Long.class);
        if (param6 instanceof Long) {
            this.LJI = (Long) param6;
        } else {
            this.LJI = 0L;
        }
        Object param7 = apiInvokeInfo.getParam("pluginId", String.class);
        if (param7 instanceof String) {
            this.LJII = (String) param7;
        } else {
            this.LJII = null;
        }
    }
}
