package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsTwinApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1Bvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2224911Bvq extends AbsTwinApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C2224921Bvr c2224921Bvr, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final ApiCallbackData buildDecompressFail() {
        return ApiCallbackData.Builder.createFail(getApiName(), "brotli decompress fail", 21103, 4, "D").build();
    }

    public final ApiCallbackData buildIsDirectory() {
        return ApiCallbackData.Builder.createFail(getApiName(), "Is a directory", 21102, 3, "D").build();
    }

    public final ApiCallbackData buildPermissionDenied() {
        return ApiCallbackData.Builder.createFail(getApiName(), "Path permission denied", 21101, 2, "D").build();
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2224921Bvr c2224921Bvr = new C2224921Bvr(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2224921Bvr.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c2224921Bvr, apiInvokeInfo);
    }

    public final ApiCallbackData buildNoSuchFile(String str) {
        return ApiCallbackData.Builder.createFail(getApiName(), String.format("no such file or directory %s", str), 21100, 1, "D").build();
    }

    public AbstractC2224911Bvq(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
