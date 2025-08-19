package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1262, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1262 {
    public final Map<String, C129V> LIZ = new LinkedHashMap();

    public final <T extends C129V> void LIZIZ(InterfaceC197421125w runtime, Class<T> clazz, T impl) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(impl, "impl");
        String canonicalName = clazz.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        synchronized (this) {
            this.LIZ.put(canonicalName, impl);
            impl.LIZ(runtime);
        }
    }

    public final <T extends C129V> T LIZ(InterfaceC197421125w interfaceC197421125w, Class<T> cls, boolean z) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "";
        }
        if (!this.LIZ.containsKey(canonicalName)) {
            if (!z) {
                return null;
            }
            synchronized (this) {
                if (!this.LIZ.containsKey(canonicalName)) {
                    T tNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    Intrinsics.checkNotNull(tNewInstance);
                    LIZIZ(interfaceC197421125w, cls, tNewInstance);
                }
            }
        }
        Object obj = ((LinkedHashMap) this.LIZ).get(canonicalName);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.bytedance.gamecp.cloudgame_impl.provider.SingleProvider.getProvider");
        return (T) obj;
    }
}
