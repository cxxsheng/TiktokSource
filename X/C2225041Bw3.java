package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225041Bw3 {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C2225041Bw3(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("filePath", String.class);
        if (param instanceof String) {
            this.LIZIZ = (String) param;
        } else {
            if (param == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "filePath");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "filePath", "String");
            }
            this.LIZIZ = null;
        }
        Object param2 = apiInvokeInfo.getParam("flag", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = "r";
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("a") && !this.LIZJ.equals("ax") && !this.LIZJ.equals("a+") && !this.LIZJ.equals("ax+") && !this.LIZJ.equals("as") && !this.LIZJ.equals("as+") && !this.LIZJ.equals("r") && !this.LIZJ.equals("r+") && !this.LIZJ.equals("w") && !this.LIZJ.equals("wx") && !this.LIZJ.equals("w+") && !this.LIZJ.equals("wx+")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "flag");
        }
    }
}
