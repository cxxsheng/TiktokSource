package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224921Bvr {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C2224921Bvr(ApiInvokeInfo apiInvokeInfo) {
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
        Object param2 = apiInvokeInfo.getParam("compressionAlgorithm", String.class);
        if (param2 instanceof String) {
            this.LIZJ = (String) param2;
        } else {
            if (param2 == null) {
                this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "compressionAlgorithm");
            } else {
                this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "compressionAlgorithm", "String");
            }
            this.LIZJ = null;
        }
        String str = this.LIZJ;
        if (str != null && !str.equals("br")) {
            this.LIZ = AbsApiHandler.Companion.buildParamInvalid(apiName, "compressionAlgorithm");
        }
    }
}
