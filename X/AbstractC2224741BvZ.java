package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1BvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2224741BvZ extends AbsTwinApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C2224481Bv9 c2224481Bv9, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final ApiCallbackData buildBadFileDescriptor() {
        return ApiCallbackData.Builder.createFail(getApiName(), "bad file descriptor", 21100, 1, "D").build();
    }

    public final ApiCallbackData buildIllegalOperationOnDir() {
        return ApiCallbackData.Builder.createFail(getApiName(), "illegal operation on a directory", 21105, 6, "D").build();
    }

    public final ApiCallbackData buildInvalidFileDescriptor() {
        return ApiCallbackData.Builder.createFail(getApiName(), "invalid fd", 21108, 9, "D").build();
    }

    public final ApiCallbackData buildOverSize() {
        return ApiCallbackData.Builder.createFail(getApiName(), "the maximum size of the file storage limit is exceeded", 21102, 3, "D").build();
    }

    public final ApiCallbackData buildSystemError() {
        return ApiCallbackData.Builder.createFail(getApiName(), "system error", 21101, 2, "F").build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2224481Bv9 c2224481Bv9 = new C2224481Bv9(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2224481Bv9.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c2224481Bv9, apiInvokeInfo);
    }

    public final ApiCallbackData buildEncodeError(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("%s encode error", str), 21103, 4, "D").build();
    }

    public final ApiCallbackData buildInvalidLength(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("value of %s is out of range", str), 21107, 8, "D").build();
    }

    public final ApiCallbackData buildInvalidOffset(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("value of %s is out of range", str), 21106, 7, "D").build();
    }

    public AbstractC2224741BvZ(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
