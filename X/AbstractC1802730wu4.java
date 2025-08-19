package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1802730wu4 extends AbsTwinApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C1802740wu5 c1802740wu5, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1802740wu5 c1802740wu5 = new C1802740wu5(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1802740wu5.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c1802740wu5, apiInvokeInfo);
    }

    public final ApiCallbackData buildDataNotFound(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("data not found,key=%s", str), 21101, 1, "I").build();
    }

    public final ApiCallbackData buildInvalidParam(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("cacheType is invalid,cacheType=%s", str), 21102, 2, "F").build();
    }

    public final ApiCallbackData buildMissingParam(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "F").build();
    }

    public AbstractC1802730wu4(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
