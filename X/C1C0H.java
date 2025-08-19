package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C0H, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C0H extends AbsSyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract ApiCallbackData LIZ(C1C0G c1c0g, ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1C0G c1c0g = new C1C0G(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1c0g.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return LIZ(c1c0g, apiInvokeInfo);
    }

    public C1C0H(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
