package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1803640wvX extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1803650wvY c1803650wvY, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackNoOverlay() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no ground overlay", 21101, 2, "D").build());
    }

    public final void callbackSrcInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "src is invalid", 21100, 1, "F").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1803650wvY c1803650wvY = new C1803650wvY(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1803650wvY.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1803650wvY, apiInvokeInfo);
        }
    }

    public final void callbackParamsInvalid(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "D").build());
    }

    public AbstractC1803640wvX(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
