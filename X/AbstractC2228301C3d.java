package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.1C3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2228301C3d extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract void LIZ(C2228291C3c c2228291C3c, ApiInvokeInfo apiInvokeInfo);

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C2228291C3c c2228291C3c = new C2228291C3c(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c2228291C3c.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            LIZ(c2228291C3c, apiInvokeInfo);
        }
    }

    public AbstractC2228301C3d(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
