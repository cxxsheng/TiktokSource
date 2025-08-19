package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795900wj3 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Double LIZJ;
    public final Double LIZLLL;

    public C1795900wj3(ApiInvokeInfo apiInvokeInfo) {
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
        Object param2 = apiInvokeInfo.getParam("latitude", Double.class);
        if (param2 instanceof Double) {
            this.LIZJ = (Double) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "latitude");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "latitude", "Double");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("longitude", Double.class);
        if (param3 instanceof Double) {
            this.LIZLLL = (Double) param3;
            return;
        }
        if (param3 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "longitude");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "longitude", "Double");
        }
        this.LIZLLL = null;
    }
}
