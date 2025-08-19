package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1BtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223481BtX {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Object LJ;
    public final Object LJFF;

    public C2223481BtX(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("livePlayerId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "livePlayerId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "livePlayerId", "String");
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
        if (str != null && !str.equals("play") && !this.LIZJ.equals("pause") && !this.LIZJ.equals("resume") && !this.LIZJ.equals("seek") && !this.LIZJ.equals("stop") && !this.LIZJ.equals("searchCastingDevice") && !this.LIZJ.equals("disconnectCastingDevice") && !this.LIZJ.equals("updateCastingUrl")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
        }
        Object param3 = apiInvokeInfo.getParam("src", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("currentTime", Object.class);
        if (param4 instanceof Object) {
            this.LJ = param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("duration", Object.class);
        if (param5 instanceof Object) {
            this.LJFF = param5;
        } else {
            this.LJFF = null;
        }
    }
}
