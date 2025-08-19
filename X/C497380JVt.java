package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;

/* renamed from: X.0JVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497380JVt {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final JSONArray LIZLLL;

    public C497380JVt(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("pageId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("hasMore", Boolean.class);
        if (param2 instanceof Boolean) {
            this.LIZJ = (Boolean) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "hasMore");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "hasMore", "Boolean");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam(MiPushMessage.KEY_CONTENT, JSONArray.class);
        if (param3 instanceof JSONArray) {
            this.LIZLLL = (JSONArray) param3;
            return;
        }
        if (param3 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, MiPushMessage.KEY_CONTENT);
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, MiPushMessage.KEY_CONTENT, "JSONArray");
        }
        this.LIZLLL = null;
    }
}
