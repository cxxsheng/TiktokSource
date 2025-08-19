package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2224891Bvo extends AbsTwinApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C2224901Bvp c2224901Bvp, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final ApiCallbackData buildBadFileDescriptor() {
        return ApiCallbackData.Builder.createFail(getApiName(), "bad file descriptor", 21100, 1, "D").build();
    }

    public final ApiCallbackData buildInvalidFileDescriptor() {
        return ApiCallbackData.Builder.createFail(getApiName(), "invalid fd", 21102, 3, "D").build();
    }

    public final ApiCallbackData buildSystemError() {
        return ApiCallbackData.Builder.createFail(getApiName(), "", 21101, 2, "F").build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2224901Bvp c2224901Bvp = new C2224901Bvp(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2224901Bvp.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c2224901Bvp, apiInvokeInfo);
    }

    public AbstractC2224891Bvo(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
