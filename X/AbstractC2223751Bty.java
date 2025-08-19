package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2223751Bty extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C2223741Btx c2223741Btx, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackAdDisabled() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "flow ad is disabled", 21100, 5, "F").build());
    }

    public final void callbackRepeatPreload() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "last pre-request was not consumed", 21100, 3, "D").build());
    }

    public final void callbackUnitIdInvalid() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no valid unitId,prohibit preload", 21100, 2, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2223741Btx c2223741Btx = new C2223741Btx(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2223741Btx.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c2223741Btx, apiInvokeInfo);
        }
    }

    public AbstractC2223751Bty(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }

    public final void callbackRequestFail(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("request ad data fail:%s,server code=%s", str, str2), 21100, 1, "F").build());
    }
}
