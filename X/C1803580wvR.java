package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.0wvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803580wvR {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final JSONObject LIZLLL;
    public final Boolean LJ;
    public final Float LJFF;
    public final Boolean LJI;
    public final Integer LJII;
    public final Double LJIIIIZZ;

    public C1803580wvR(ApiInvokeInfo apiInvokeInfo) {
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
        Object param2 = apiInvokeInfo.getParam("markerId", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("destination", JSONObject.class);
        if (param3 instanceof JSONObject) {
            this.LIZLLL = (JSONObject) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "destination");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "destination", "JSONObject");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("autoRotate", Boolean.class);
        if (param4 instanceof Boolean) {
            this.LJ = (Boolean) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("rotate", Float.class);
        if (param5 instanceof Float) {
            this.LJFF = (Float) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("moveWithRotate", Boolean.class);
        if (param6 instanceof Boolean) {
            this.LJI = (Boolean) param6;
        } else {
            this.LJI = null;
        }
        Object param7 = apiInvokeInfo.getParam("duration", Integer.class);
        if (param7 instanceof Integer) {
            this.LJII = (Integer) param7;
        } else {
            this.LJII = 1000;
        }
        Object param8 = apiInvokeInfo.getParam("animationCallbackId", Double.class);
        if (param8 instanceof Double) {
            this.LJIIIIZZ = (Double) param8;
            return;
        }
        if (param8 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "animationCallbackId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "animationCallbackId", "Double");
        }
        this.LJIIIIZZ = null;
    }
}
