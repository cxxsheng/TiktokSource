package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0wuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1802930wuO {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;

    public C1802930wuO(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, MiPushMessage.KEY_TITLE);
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, MiPushMessage.KEY_TITLE, "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("startTime", Long.class);
        if (param2 instanceof Long) {
            this.LIZJ = (Long) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "startTime");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "startTime", "Long");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("endTime", Long.class);
        if (param3 instanceof Long) {
            this.LIZLLL = (Long) param3;
            return;
        }
        if (param3 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "endTime");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "endTime", "Long");
        }
        this.LIZLLL = null;
    }
}
