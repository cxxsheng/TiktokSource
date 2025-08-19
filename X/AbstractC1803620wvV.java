package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1803620wvV extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1803630wvW c1803630wvW, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackAlreadyExist() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "already have ground overlay", 21101, 2, "D").build());
    }

    public final void callbackSrcInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "src is invalid", 21100, 1, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1803630wvW c1803630wvW = new C1803630wvW(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1803630wvW.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1803630wvW, apiInvokeInfo);
        }
    }

    public final void callbackParamsInvalid(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "D").build());
    }

    public AbstractC1803620wvV(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
