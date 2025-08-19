package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0weh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1793200weh extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1793230wek c1793230wek, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackCameraIdInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "cameraId not found", 21100, 9, "F").build());
    }

    public final void callbackIsNotRecording() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "is not recording", 21101, 10, "D").build());
    }

    public final void callbackNotAllowInScan() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not allow to invoke at 'scanCode' mode", 21102, 14, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1793230wek c1793230wek = new C1793230wek(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1793230wek.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1793230wek, apiInvokeInfo);
        }
    }

    public AbstractC1793200weh(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
