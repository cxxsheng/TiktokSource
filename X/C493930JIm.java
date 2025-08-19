package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.scene.Scene;

/* renamed from: X.0JIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C493930JIm {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C493930JIm(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("ticket", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "ticket");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "ticket", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam(Scene.SCENE_SERVICE, String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, Scene.SCENE_SERVICE);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, Scene.SCENE_SERVICE, "String");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("certAppId", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
            return;
        }
        if (param3 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "certAppId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "certAppId", "String");
        }
        this.LIZLLL = null;
    }
}
