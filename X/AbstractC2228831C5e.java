package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2228831C5e extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract void LIZ(C2228851C5g c2228851C5g, ApiInvokeInfo apiInvokeInfo);

    public final void callbackRequestTimeout() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "request time out", 21101, 2, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2228851C5g c2228851C5g = new C2228851C5g(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2228851C5g.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            LIZ(c2228851C5g, apiInvokeInfo);
        }
    }

    public final void callbackCloudPathPermissionDenied(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("cloud path permission denied, write \"%s\"", str), 21103, 4, "D").build());
    }

    public final void callbackFilePathPermissionDenied(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("file path permission denied, read \"%s\"", str), 21104, 5, "D").build());
    }

    public AbstractC2228831C5e(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }

    public final void callbackNetworkError(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("network error:%s, code=%s", str, str2), 21100, 1, "U").build());
    }

    public final void callbackRequestFail(String str, String str2) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("request fail:%s, code=%s", str, str2), 21102, 3, "F").build());
    }
}
