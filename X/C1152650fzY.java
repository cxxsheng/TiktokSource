package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152650fzY {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final <T> T LIZ(XContextProviderFactory xContextProviderFactory, Class<T> service) {
        T t2;
        Intrinsics.checkNotNullParameter(service, "service");
        if (xContextProviderFactory != null) {
            ContextProviderFactory contextProviderFactory = (ContextProviderFactory) xContextProviderFactory.provideInstance(ContextProviderFactory.class);
            if (contextProviderFactory != null && (t2 = (T) contextProviderFactory.provideInstance(service)) != null) {
                return t2;
            }
            if (xContextProviderFactory != null) {
                return (T) xContextProviderFactory.provideInstance(service);
            }
        }
        return null;
    }

    @JvmStatic
    public static final <T> T LIZIZ(IBDXBridgeContext iBDXBridgeContext, Class<T> service) {
        T t2;
        Intrinsics.checkNotNullParameter(service, "service");
        if (iBDXBridgeContext != null) {
            ContextProviderFactory contextProviderFactory = (ContextProviderFactory) iBDXBridgeContext.getService(ContextProviderFactory.class);
            if (contextProviderFactory != null && (t2 = (T) contextProviderFactory.provideInstance(service)) != null) {
                return t2;
            }
            if (iBDXBridgeContext != null) {
                return (T) iBDXBridgeContext.getService(service);
            }
        }
        return null;
    }
}
