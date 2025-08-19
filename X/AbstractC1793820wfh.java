package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wfh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1793820wfh extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1793810wfg c1793810wfg, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackApiPermissionDenied() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "API permission denied", 21100, 1, "I").build());
    }

    public final void callbackCanceledByNewTask() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "cancel", 21101, 2, "D").build());
    }

    public final void callbackInvalidMpId() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid mp id", 21104, 5, "D").build());
    }

    public final void callbackInvalidSourceType() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "invalid source type", 21105, 6, "D").build());
    }

    public final void callbackNonNewComponent() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "it is not a new component", 21103, 4, "F").build());
    }

    public final void callbackPoolPerformance() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "pool performance", 21107, 8, "F").build());
    }

    public final void callbackUnsupportedRenderType() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "unsupported render type", 21102, 3, "I").build());
    }

    public final void callbackWaitingTimeout() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "timeout waiting for the current video to start playing", 21106, 7, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new C1793810wfg(this, apiInvokeInfo), apiInvokeInfo);
    }

    public AbstractC1793820wfh(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
