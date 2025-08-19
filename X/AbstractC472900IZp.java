package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;

/* renamed from: X.0IZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC472900IZp extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public abstract void LIZIZ(C472940IZt c472940IZt, ApiInvokeInfo apiInvokeInfo);

    public final void LIZ() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "module not found", 20000, 99, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C472940IZt c472940IZt = new C472940IZt(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c472940IZt.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
        } else {
            LIZIZ(c472940IZt, apiInvokeInfo);
        }
    }

    public AbstractC472900IZp(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
