package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONArray;

/* renamed from: X.1C6Y, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C6Y {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final JSONArray LJ;
    public final Integer LJFF;
    public final String LJI;

    public C1C6Y(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("socketTaskId", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "socketTaskId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "socketTaskId", "Integer");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("operationType", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "operationType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "operationType", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("send") && !this.LIZJ.equals("close")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "operationType");
        }
        Object param3 = apiInvokeInfo.getParam("data", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("__nativeBuffers__", JSONArray.class);
        if (param4 instanceof JSONArray) {
            this.LJ = (JSONArray) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("code", Integer.class);
        if (param5 instanceof Integer) {
            this.LJFF = (Integer) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam(MiPushCommandMessage.KEY_REASON, String.class);
        if (param6 instanceof String) {
            this.LJI = (String) param6;
        } else {
            this.LJI = null;
        }
    }
}
