package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793870wfm {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Object LJ;

    public C1793870wfm(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("webViewId", Integer.class);
        if (!(param instanceof Integer)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "webViewId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "webViewId", "Integer");
            }
        }
        Object param2 = apiInvokeInfo.getParam("livePlayerId", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "livePlayerId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "livePlayerId", "String");
            }
            this.LIZIZ = null;
        }
        Object param3 = apiInvokeInfo.getParam("type", String.class);
        if (param3 instanceof String) {
            this.LIZJ = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("play") && !this.LIZJ.equals("pause") && !this.LIZJ.equals("resume") && !this.LIZJ.equals("stop") && !this.LIZJ.equals("mute") && !this.LIZJ.equals("unmute") && !this.LIZJ.equals("requestFullScreen") && !this.LIZJ.equals("exitFullScreen")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
        }
        Object param4 = apiInvokeInfo.getParam("direction", Integer.class);
        if (param4 instanceof Integer) {
            this.LIZLLL = (Integer) param4;
        } else {
            this.LIZLLL = null;
        }
        Object param5 = apiInvokeInfo.getParam("data", Object.class);
        if (param5 instanceof Object) {
            this.LJ = param5;
        } else {
            this.LJ = null;
        }
    }
}
