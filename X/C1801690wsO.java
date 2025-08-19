package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONArray;

/* renamed from: X.0wsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1801690wsO {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final JSONArray LIZLLL;

    public C1801690wsO(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("type", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "type");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "type", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("config") && !this.LIZIZ.equals("send")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "type");
        }
        Object param2 = apiInvokeInfo.getParam("level", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
        } else {
            this.LIZJ = null;
        }
        Integer num = this.LIZJ;
        if (num != null && !num.equals(0) && !this.LIZJ.equals(1)) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "level");
        }
        Object param3 = apiInvokeInfo.getParam("logs", JSONArray.class);
        if (param3 instanceof JSONArray) {
            this.LIZLLL = (JSONArray) param3;
        } else {
            this.LIZLLL = null;
        }
    }
}
