package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524630Kb4 {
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
}
