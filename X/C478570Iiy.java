package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.coremedia.iso.boxes.MetaBox;
import org.json.JSONObject;

/* renamed from: X.0Iiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C478570Iiy {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public C478570Iiy(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("mockType", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "mockType");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "mockType", "String");
            }
            this.LIZIZ = null;
        }
        String str = this.LIZIZ;
        if (str != null && !str.equals("settings") && !this.LIZIZ.equals(MetaBox.TYPE) && !this.LIZIZ.equals("suffix_meta")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "mockType");
        }
        Object param2 = apiInvokeInfo.getParam("mockParam", JSONObject.class);
        if (param2 instanceof JSONObject) {
            this.LIZJ = (JSONObject) param2;
            return;
        }
        if (param2 == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "mockParam");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "mockParam", "JSONObject");
        }
        this.LIZJ = null;
    }
}
