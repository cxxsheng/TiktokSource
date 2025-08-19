package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0wsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1801700wsP extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C1801690wsO c1801690wsO, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackMethodClosed() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "method is deprecated", 20000, 81, "F").build());
    }

    public final void callbackNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not login", 20000, 96, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1801690wsO c1801690wsO = new C1801690wsO(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1801690wsO.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            handleApi(c1801690wsO, apiInvokeInfo);
        }
    }

    public final void callbackInvalidParam(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s is invalid", str), 20000, 99, "D").build());
    }

    public final void callbackServiceError(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("service error:%s", str), 20000, 2, "F").build());
    }

    public final void callbackWriteLogsFailed(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("write logs failed:%s", str), 20000, 1, "F").build());
    }

    public AbstractC1801700wsP(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
