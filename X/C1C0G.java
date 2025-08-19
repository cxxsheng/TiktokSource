package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1C0G, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C0G {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C1C0G(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("taskId", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "taskId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "taskId", "Integer");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("windowType", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "windowType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "windowType", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("credit_scene_exit")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "windowType");
        }
        Object param3 = apiInvokeInfo.getParam("imageUrl", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "imageUrl");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "imageUrl", "String");
            }
            this.LIZLLL = null;
        }
        String str2 = this.LIZLLL;
        if (str2 != null && str2.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "imageUrl");
        }
        Object param4 = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            if (param4 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, MiPushMessage.KEY_TITLE);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, MiPushMessage.KEY_TITLE, "String");
            }
            this.LJ = null;
        }
        String str3 = this.LJ;
        if (str3 != null && str3.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, MiPushMessage.KEY_TITLE);
        }
        Object param5 = apiInvokeInfo.getParam("subTitle", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            if (param5 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "subTitle");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "subTitle", "String");
            }
            this.LJFF = null;
        }
        String str4 = this.LJFF;
        if (str4 != null && str4.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "subTitle");
        }
    }
}
