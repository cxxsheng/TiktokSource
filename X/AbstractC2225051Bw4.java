package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2225051Bw4 extends AbsTwinApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C2225041Bw3 c2225041Bw3, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final ApiCallbackData buildExccedMaxFd() {
        return ApiCallbackData.Builder.createFail(getApiName(), "excced max concurrent fd limit", 21106, 7, "D").build();
    }

    public final ApiCallbackData buildIllegalOperationOnDir() {
        return ApiCallbackData.Builder.createFail(getApiName(), "illegal operation on a directory", 21103, 4, "D").build();
    }

    public final ApiCallbackData buildIllegalOperationOnPkg() {
        return ApiCallbackData.Builder.createFail(getApiName(), "illegal operation on a package directory", 21104, 5, "D").build();
    }

    public final ApiCallbackData buildInvalidFlag() {
        return ApiCallbackData.Builder.createFail(getApiName(), "invalid flag", 21107, 8, "D").build();
    }

    public final ApiCallbackData buildPathPermissionDenied() {
        return ApiCallbackData.Builder.createFail(getApiName(), "Path permission denied", 21101, 2, "D").build();
    }

    public final ApiCallbackData buildSystemError() {
        return ApiCallbackData.Builder.createFail(getApiName(), "system error", 21102, 3, "F").build();
    }

    public final ApiCallbackData buildUseFlagOpenFailed() {
        return ApiCallbackData.Builder.createFail(getApiName(), "permission denied when open using flag", 21108, 9, "D").build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2225041Bw3 c2225041Bw3 = new C2225041Bw3(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2225041Bw3.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c2225041Bw3, apiInvokeInfo);
    }

    public final ApiCallbackData buildFileAlreadyExist(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("file already exists %s", str), 21105, 6, "D").build();
    }

    public final ApiCallbackData buildNoSuchFileOrDirectory(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory %s", str), 21100, 1, "D").build();
    }

    public AbstractC2225051Bw4(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
