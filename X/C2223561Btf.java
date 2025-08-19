package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Btf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223561Btf {
    public final ApiCallbackData LIZ;
    public final String LIZIZ;
    public final Long LIZJ;

    public C2223561Btf(ApiInvokeInfo apiInvokeInfo) {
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
        Object param2 = apiInvokeInfo.getParam("length", Long.class);
        if (param2 instanceof Long) {
            this.LIZJ = (Long) param2;
        } else {
            this.LIZJ = 0L;
        }
    }
}
