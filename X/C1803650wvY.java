package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803650wvY {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final JSONObject LJ;
    public final Boolean LJFF;
    public final Double LJI;
    public final Double LJII;

    public C1803650wvY(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("mapId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "mapId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "mapId", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("id", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "id");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "id", "String");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("src", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "src");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "src", "String");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("bounds", JSONObject.class);
        if (param4 instanceof JSONObject) {
            this.LJ = (JSONObject) param4;
        } else {
            if (param4 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "bounds");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "bounds", "JSONObject");
            }
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("visible", Boolean.class);
        if (param5 instanceof Boolean) {
            this.LJFF = (Boolean) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("zindex", Double.class);
        if (param6 instanceof Double) {
            this.LJI = (Double) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("opacity", Double.class);
        if (param7 instanceof Double) {
            this.LJII = (Double) param7;
        } else {
            this.LJII = null;
        }
    }
}
