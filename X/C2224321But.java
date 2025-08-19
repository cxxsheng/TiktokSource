package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1But, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224321But {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C2224321But(ApiInvokeInfo apiInvokeInfo) {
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
        String str = this.LIZIZ;
        if (str != null && str.equals("")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "filePath");
        }
        Object param2 = apiInvokeInfo.getParam("digestAlgorithm", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            this.LIZJ = "md5";
        }
    }
}
