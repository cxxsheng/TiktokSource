package X;

import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;

/* renamed from: X.0n1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423050n1g extends BaseStatefulMethod<C1423060n1h, Object> {
    public IShareInfoProvider a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.a = null;
    }

    public C1423050n1g(IShareInfoProvider iShareInfoProvider) {
        this.a = iShareInfoProvider;
    }

    public C1423050n1g(ContextProviderFactory contextProviderFactory) {
        JSBridgeManager jSBridgeManager = (JSBridgeManager) contextProviderFactory.provideInstance(JSBridgeManager.class);
        if (jSBridgeManager != null) {
            this.a = jSBridgeManager.LJIJI;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1423060n1h c1423060n1h, CallContext callContext) {
        C1423060n1h c1423060n1h2 = c1423060n1h;
        this.a.injectShareInfo(new ShareInfo(c1423060n1h2.LIZ, c1423060n1h2.LIZIZ, c1423060n1h2.LIZJ, c1423060n1h2.LIZLLL));
        finishWithSuccess();
    }
}
