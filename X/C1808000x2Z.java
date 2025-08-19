package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.0x2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808000x2Z {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C1808000x2Z(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("from", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "from");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "from", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam(MiPushMessage.KEY_EXTRA, JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param2;
        } else {
            this.LIZJ = null;
        }
    }
}
