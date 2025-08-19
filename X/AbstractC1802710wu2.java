package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1802710wu2 extends AbsTwinApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C1802720wu3 c1802720wu3, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final ApiCallbackData buildExceedItemLimit() {
        return ApiCallbackData.Builder.createFail(getApiName(), "exceed storage item max length", 21101, 1, "D").build();
    }

    public final ApiCallbackData buildSetStorageFail() {
        return ApiCallbackData.Builder.createFail(getApiName(), "set storage fail", 21103, 3, "F").build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1802720wu3 c1802720wu3 = new C1802720wu3(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1802720wu3.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c1802720wu3, apiInvokeInfo);
    }

    public final ApiCallbackData buildExceedWholeLimit(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("exceed storage max size %sMb", str), 21102, 2, "D").build();
    }

    public final ApiCallbackData buildInvalidParam(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("cacheType is invalid,cacheType=%s", str), 21101, 2, "F").build();
    }

    public final ApiCallbackData buildMissingParam(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "F").build();
    }

    public AbstractC1802710wu2(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
