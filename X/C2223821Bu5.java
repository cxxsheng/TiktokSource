package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1Bu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223821Bu5 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;

    public C2223821Bu5(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, MiPushMessage.KEY_TITLE);
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, MiPushMessage.KEY_TITLE, "String");
        }
        this.LIZIZ = null;
    }
}
