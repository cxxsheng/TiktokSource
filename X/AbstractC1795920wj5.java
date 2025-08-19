package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1795920wj5 extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1795930wj6 c1795930wj6, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1795930wj6 c1795930wj6 = new C1795930wj6(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1795930wj6.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1795930wj6, apiInvokeInfo);
        }
    }

    public final void callbackParamsInvalid(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "D").build());
    }

    public AbstractC1795920wj5(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
