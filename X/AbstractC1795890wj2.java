package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wj2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1795890wj2 extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1795900wj3 c1795900wj3, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackParamsError(SandboxJsonObject sandboxJsonObject) {
        ApiCallbackData.Builder builderCreateFail = ApiCallbackData.Builder.createFail(getApiName(), "invalid params", 20000, 99, "D");
        builderCreateFail.responseData(sandboxJsonObject);
        callbackData(builderCreateFail.build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1795900wj3 c1795900wj3 = new C1795900wj3(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1795900wj3.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1795900wj3, apiInvokeInfo);
        }
    }

    public AbstractC1795890wj2(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
