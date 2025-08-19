package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497640JWt {
    public final ApiCallbackData LIZ;
    public final Double LIZIZ;
    public final Double LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;

    public C497640JWt(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("longitude", Double.class);
        if (param instanceof Double) {
            this.LIZIZ = (Double) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "longitude");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "longitude", "Double");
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
        Object param3 = apiInvokeInfo.getParam("name", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("address", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("scale", Integer.class);
        if (param5 instanceof Integer) {
            this.LJFF = (Integer) param5;
        } else {
            this.LJFF = 18;
        }
    }
}
