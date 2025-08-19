package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wrx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801420wrx {
    public final ApiCallbackData LIZ;
    public final Double LIZIZ;
    public final Double LIZJ;
    public final String LIZLLL;

    public C1801420wrx(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("mapId", String.class);
        if (!(param instanceof String)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "mapId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "mapId", "String");
            }
        }
        Object param2 = apiInvokeInfo.getParam("longitude", Double.class);
        if (param2 instanceof Double) {
            this.LIZIZ = (Double) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "longitude");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "longitude", "Double");
            }
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("latitude", Double.class);
        if (param3 instanceof Double) {
            this.LIZJ = (Double) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "latitude");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "latitude", "Double");
            }
            this.LIZJ = null;
        }
        Object param4 = apiInvokeInfo.getParam("destination", String.class);
        if (param4 instanceof String) {
            this.LIZLLL = (String) param4;
            return;
        }
        if (param4 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "destination");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "destination", "String");
        }
        this.LIZLLL = null;
    }
}
