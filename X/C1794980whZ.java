package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0whZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794980whZ {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;

    public C1794980whZ(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("audioId", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "audioId");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "audioId", "Integer");
        }
        this.LIZIZ = null;
    }
}
