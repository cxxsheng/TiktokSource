package X;

import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519210pWm {
    public static final ConcurrentHashMap<Class<?>, InterfaceC1519200pWl> LIZ = new ConcurrentHashMap<>();

    public static InterfaceC1519200pWl LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1519200pWl interfaceC1519200pWl = LIZ.get(clazz);
        if (!(interfaceC1519200pWl instanceof InterfaceC1519200pWl)) {
            interfaceC1519200pWl = null;
        }
        return interfaceC1519200pWl;
    }

    public static void LIZIZ(Class clazz, InterfaceC1519200pWl service) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(service, "service");
        if (LIZ.put(clazz, service) != null) {
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerService: register service");
            sb.append(service.getClass());
            sb.append(" duplicated");
            LokiLogger.LIZIZ("ServiceCenter", StringBuilderCache.release(sb), null);
        }
    }
}
