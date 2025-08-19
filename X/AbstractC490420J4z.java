package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.0J4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC490420J4z extends AbsAsyncApiHandler {
    public BdpAppContext mContext;

    public BdpAppContext getContext() {
        return this.mContext;
    }

    public final void callbackNoPackageExist() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "no game app package exist", 20000, 10, "D").build());
    }

    public AbstractC490420J4z(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.mContext = iApiRuntime.getAppContext();
    }
}
