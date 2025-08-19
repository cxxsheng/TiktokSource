package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONObject;

/* renamed from: X.1Eul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300681Eul {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final JSONObject LJI;

    public C2300681Eul(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("caseId", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "caseId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "caseId", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("commandId", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "commandId");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "commandId", "String");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("success", Boolean.class);
        if (param3 instanceof Boolean) {
            this.LIZLLL = (Boolean) param3;
        } else {
            if (param3 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "success");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "success", "Boolean");
            }
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam(BgAudioManagerClient.API_CALLBACK_ERRMSG, String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = "";
        }
        Object param5 = apiInvokeInfo.getParam("screenshot", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            this.LJFF = null;
        }
        Object param6 = apiInvokeInfo.getParam("assertionResult", JSONObject.class);
        if (param6 instanceof JSONObject) {
            this.LJI = (JSONObject) param6;
        } else {
            this.LJI = null;
        }
    }
}
