package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793890wfo {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Boolean LJ;
    public final Object LJFF;

    public C1793890wfo(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("webViewId", Integer.class);
        if (!(param instanceof Integer)) {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "webViewId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "webViewId", "Integer");
            }
        }
        Object param2 = apiInvokeInfo.getParam("videoId", String.class);
        if (param2 instanceof String) {
            this.LIZIZ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "videoId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "videoId", "String");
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
        if (str != null && !str.equals("play") && !this.LIZJ.equals("pause") && !this.LIZJ.equals("seek") && !this.LIZJ.equals("stop") && !this.LIZJ.equals("requestFullScreen") && !this.LIZJ.equals("exitFullScreen") && !this.LIZJ.equals("playbackRate")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
        }
        Object param4 = apiInvokeInfo.getParam("direction", Integer.class);
        if (param4 instanceof Integer) {
            this.LIZLLL = (Integer) param4;
        } else {
            this.LIZLLL = null;
        }
        Object param5 = apiInvokeInfo.getParam("keepFullScreen", Boolean.class);
        if (param5 instanceof Boolean) {
            this.LJ = (Boolean) param5;
        } else {
            this.LJ = null;
        }
        Object param6 = apiInvokeInfo.getParam("data", Object.class);
        if (param6 instanceof Object) {
            this.LJFF = param6;
        } else {
            this.LJFF = null;
        }
    }
}
