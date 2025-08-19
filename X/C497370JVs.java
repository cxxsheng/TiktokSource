package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONArray;

/* renamed from: X.0JVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C497370JVs {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public final JSONArray LJI;

    public C497370JVs(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam(MiPushMessage.KEY_TITLE, String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("cancelText", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("confirmText", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("type", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("hasMore", Boolean.class);
        if (param5 instanceof Boolean) {
            this.LJFF = (Boolean) param5;
        } else {
            if (param5 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "hasMore");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "hasMore", "Boolean");
            }
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam(MiPushMessage.KEY_CONTENT, JSONArray.class);
        if (param6 instanceof JSONArray) {
            this.LJI = (JSONArray) param6;
            return;
        }
        if (param6 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, MiPushMessage.KEY_CONTENT);
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, MiPushMessage.KEY_CONTENT, "JSONArray");
        }
        this.LJI = null;
    }
}
