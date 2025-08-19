package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.scene.Scene;

/* renamed from: X.0JSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496620JSv {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C496620JSv(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(Scene.SCENE_SERVICE, String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, Scene.SCENE_SERVICE);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, Scene.SCENE_SERVICE, "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("pay")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, Scene.SCENE_SERVICE);
        }
        Object param2 = apiInvokeInfo.getParam("crypto", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("key", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
    }
}
