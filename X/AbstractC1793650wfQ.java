package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1793650wfQ extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1793620wfN c1793620wfN, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackCreateFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "rtcRoom creation failed", 21301, 1, "F").build());
    }

    public final void callbackRenderIsNull() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "render is null", 21300, 91, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new C1793620wfN(this, apiInvokeInfo), apiInvokeInfo);
    }

    public AbstractC1793650wfQ(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
