package X;

import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;

/* renamed from: X.0ozO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498510ozO {
    public static final IContainer LIZ(IBDXBridgeContext iBDXBridgeContext) {
        ContextProviderFactory contextProviderFactory;
        if (iBDXBridgeContext != null && (contextProviderFactory = (ContextProviderFactory) iBDXBridgeContext.getService(ContextProviderFactory.class)) != null) {
            IContainer iContainer = (IContainer) contextProviderFactory.provideInstance(IContainer.class);
            if (iContainer instanceof InterfaceC1535690pxM) {
                return iContainer;
            }
            return null;
        }
        return null;
    }

    public static final IContainer LIZIZ(IBDXBridgeContext iBDXBridgeContext) {
        ContextProviderFactory contextProviderFactory;
        if (iBDXBridgeContext != null && (contextProviderFactory = (ContextProviderFactory) iBDXBridgeContext.getService(ContextProviderFactory.class)) != null) {
            IContainer iContainer = (IContainer) contextProviderFactory.provideInstance(IContainer.class);
            if (iContainer instanceof C1539930q4C) {
                return iContainer;
            }
            return null;
        }
        return null;
    }
}
