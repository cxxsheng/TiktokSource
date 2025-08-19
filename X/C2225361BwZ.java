package X;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1BwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225361BwZ {
    public final ApiCallbackData LIZ;
    public final Integer LIZIZ;

    public C2225361BwZ(ApiInvokeInfo apiInvokeInfo) {
        String apiName = apiInvokeInfo.getApiName();
        Object param = apiInvokeInfo.getParam("index", Integer.class);
        if (param instanceof Integer) {
            this.LIZIZ = (Integer) param;
            return;
        }
        if (param == null) {
            this.LIZ = AbsApiHandler.Companion.buildParamsIsRequired(apiName, "index");
        } else {
            this.LIZ = AbsApiHandler.Companion.buildParamTypeInvalid(apiName, "index", "Integer");
        }
        this.LIZIZ = null;
    }
}
