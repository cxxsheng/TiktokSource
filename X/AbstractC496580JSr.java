package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0JSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC496580JSr extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C496590JSs c496590JSs, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackCannotSetDeviceOrientationDirectPlay() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "can't set device orientation in direct play", 21102, 3, "D").build());
    }

    public final void callbackCannotSetDeviceOrientationInCurrentDeviceModel() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "can't set device orientation in current device model", 21103, 4, "D").build());
    }

    public final void callbackCannotSetDeviceOrientationInLive() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "can't set device orientation in live", 21100, 1, "D").build());
    }

    public final void callbackCannotSetDeviceOrientationXScreen() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "can't set device orientation in x screen", 21101, 2, "D").build());
    }

    public final void callbackSetDeviceOrientationFail() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "setDeviceOrientation fail", 10401, 91, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C496590JSs c496590JSs = new C496590JSs(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c496590JSs.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c496590JSs, apiInvokeInfo);
        }
    }

    public AbstractC496580JSr(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
