package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Ev7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2300901Ev7 extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public abstract void handleApi(C2300941EvB c2300941EvB, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackHostPermissionControl() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "host does not have permission", 21100).build());
    }

    public final void callbackInvalidParams() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "params scene is required", 20001).build());
    }

    public final void callbackInvalidType() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "type is invalid", 20001).build());
    }

    public final void callbackNetworkError() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "network error", 21102).build());
    }

    public final void callbackNoPermission() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no permission", 21101).build());
    }

    public final void callbackNotLogin() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "not login", 10601).build());
    }

    public final void callbackNotSupport() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "feature is not supported in app", 10301).build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        handleApi(new C2300941EvB(apiInvokeInfo), apiInvokeInfo);
    }

    public final void callbackServiceError(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("service error:%s", str), 21103).build());
    }

    public AbstractC2300901Ev7(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
