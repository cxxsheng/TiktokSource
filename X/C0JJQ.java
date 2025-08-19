package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;

/* renamed from: X.0JJQ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JJQ extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void callbackLoginFailed() {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), "user login failed", 21101, 1, "U").build());
    }

    public C0JJQ(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
