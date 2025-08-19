package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C53, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C53 extends AbsSyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract ApiCallbackData LIZ(C1C52 c1c52, ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1C52 c1c52 = new C1C52(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1c52.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return LIZ(c1c52, apiInvokeInfo);
    }

    public C1C53(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
