package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C7D, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C7D extends AbsSyncApiHandler {
    public BdpAppContext mContext;

    public abstract ApiCallbackData handleApi(C1C7C c1c7c, ApiInvokeInfo apiInvokeInfo);

    public BdpAppContext getContext() {
        return this.mContext;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1C7C c1c7c = new C1C7C(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1c7c.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return handleApi(c1c7c, apiInvokeInfo);
    }

    public C1C7D(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
