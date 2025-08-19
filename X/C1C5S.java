package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C5S, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C5S extends AbsSyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract ApiCallbackData LIZ(C1C5R c1c5r, ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public final ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1C5R c1c5r = new C1C5R(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1c5r.LIZ;
        if (apiCallbackData != null) {
            return apiCallbackData;
        }
        return LIZ(c1c5r, apiInvokeInfo);
    }

    public C1C5S(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
