package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Euw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2300791Euw extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C2300801Eux c2300801Eux, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackMethodClosed() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "method is deprecated", 20000, 81, "F").build());
    }

    public final void callbackNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not login", 20000, 96, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new C2300801Eux(apiInvokeInfo), apiInvokeInfo);
    }

    public final void callbackEmptyOpenId(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("empty openID:%s", str), 20000, 1, "F").build());
    }

    public final void callbackInvalidParam(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "D").build());
    }

    public final void callbackServiceError(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("service error:%s", str), 20000, 2, "F").build());
    }

    public AbstractC2300791Euw(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
