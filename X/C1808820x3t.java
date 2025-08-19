package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0x3t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808820x3t {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;

    public C1808820x3t(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("mode", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "mode");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "mode", "Integer");
        }
        this.LIZIZ = null;
    }
}
