package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1803560wvP extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1803570wvQ c1803570wvQ, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackIconPathInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "iconPath is invalid", 21100, 1, "D").build());
    }

    public final void callbackShowLocationFalse() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "show-location is false", 21101, 2, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1803570wvQ c1803570wvQ = new C1803570wvQ(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1803570wvQ.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1803570wvQ, apiInvokeInfo);
        }
    }

    public AbstractC1803560wvP(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
