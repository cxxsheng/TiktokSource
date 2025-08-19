package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C0O, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C0O extends AbsSyncApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C1C0N c1c0n, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1C0N c1c0n = new C1C0N(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1c0n.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c1c0n, apiInvokeInfo);
    }

    public C1C0O(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
