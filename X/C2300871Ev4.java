package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import org.json.JSONObject;

/* renamed from: X.1Ev4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300871Ev4 {
    public final ApiCallbackData LIZ;
    public final JSONObject LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C2300871Ev4(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("sdk_info", JSONObject.class);
        if (param instanceof JSONObject) {
            this.LIZIZ = (JSONObject) param;
        } else {
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("service", Integer.class);
        if (param2 instanceof Integer) {
            this.LIZJ = (Integer) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "service");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "service", "Integer");
            }
            this.LIZJ = null;
        }
        Object param3 = apiInvokeInfo.getParam("subway", String.class);
        if (param3 instanceof String) {
            this.LIZLLL = (String) param3;
        } else {
            this.LIZLLL = null;
        }
        Object param4 = apiInvokeInfo.getParam("ext", String.class);
        if (param4 instanceof String) {
            this.LJ = (String) param4;
        } else {
            this.LJ = null;
        }
        Object param5 = apiInvokeInfo.getParam("referer", String.class);
        if (param5 instanceof String) {
            this.LJFF = (String) param5;
        } else {
            this.LJFF = null;
        }
    }
}
