package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1793210wei extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1793220wej c1793220wej, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackCameraIdInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "cameraId not found", 21100, 9, "F").build());
    }

    public final void callbackIsRecording() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "is recording", 21101, 10, "D").build());
    }

    public final void callbackNotAllowInScan() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not allow to invoke at 'scanCode' mode", 21102, 14, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1793220wej c1793220wej = new C1793220wej(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1793220wej.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1793220wej, apiInvokeInfo);
        }
    }

    public AbstractC1793210wei(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
