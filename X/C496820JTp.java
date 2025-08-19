package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0JTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C496820JTp {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;

    public C496820JTp(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("webviewId", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "webviewId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "webviewId", "Integer");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("awemeId", String.class);
        if (!(param2 instanceof String)) {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "awemeId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "awemeId", "String");
            }
        }
        boolean z = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class) instanceof String;
        boolean z2 = apiInvokeInfo.getParam("showDefaultFollowBtn", Boolean.class) instanceof Boolean;
    }
}
