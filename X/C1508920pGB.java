package X;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pGB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508920pGB {
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, WeakReference<Object>>> LIZ = new ConcurrentHashMap<>();
    public final C1508930pGC LIZIZ = new C1508930pGC();

    public final Object LIZ(String key, String domain) {
        WeakReference<Object> weakReference;
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        ConcurrentHashMap<String, WeakReference<Object>> concurrentHashMap = this.LIZ.get(domain);
        if (concurrentHashMap == null || (weakReference = concurrentHashMap.get(key)) == null || (obj = weakReference.get()) == null) {
            return null;
        }
        return obj;
    }
}
