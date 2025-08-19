package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508720pFr {
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0pFp] */
    public static void LIZ(ConcurrentHashMap concurrentHashMap, String key, String domain, String containerId, final WeakReference wrBridgeContext) {
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        ConcurrentHashMap concurrentHashMap4;
        C1508730pFs c1508730pFs;
        AtomicInteger atomicInteger;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(wrBridgeContext, "wrBridgeContext");
        if (concurrentHashMap != null && (concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(domain)) != null && (concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap2.get(key)) != null && concurrentHashMap3.containsKey(containerId)) {
            ConcurrentHashMap concurrentHashMap5 = (ConcurrentHashMap) concurrentHashMap.get(domain);
            if (concurrentHashMap5 != null && (concurrentHashMap4 = (ConcurrentHashMap) concurrentHashMap5.get(key)) != null && (c1508730pFs = (C1508730pFs) concurrentHashMap4.get(containerId)) != null && (atomicInteger = c1508730pFs.LIZJ) != null) {
                atomicInteger.getAndIncrement();
                return;
            }
            return;
        }
        C1508730pFs c1508730pFs2 = new C1508730pFs(new InterfaceC1509010pGK() { // from class: X.0pFp
            @Override // X.InterfaceC1509010pGK
            public final void LIZ(String domain2, Object obj, String key2, Object obj2) {
                Intrinsics.checkNotNullParameter(domain2, "domain");
                Intrinsics.checkNotNullParameter(key2, "key");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("domain", domain2);
                linkedHashMap.put("key", key2);
                linkedHashMap.put("value", obj);
                linkedHashMap.put("pre_value", obj2);
                IBDXBridgeContext iBDXBridgeContext = wrBridgeContext.get();
                if (iBDXBridgeContext != null) {
                    iBDXBridgeContext.sendEvent("life_storage_value_update", linkedHashMap);
                }
            }
        }, (IBDXBridgeContext) wrBridgeContext.get());
        c1508730pFs2.LIZJ.incrementAndGet();
        c1508730pFs2.LJFF = domain;
        c1508730pFs2.LJI = key;
        if (concurrentHashMap == null) {
            return;
        }
        if (!concurrentHashMap.containsKey(domain)) {
            concurrentHashMap.put(domain, new ConcurrentHashMap());
        }
        ConcurrentHashMap concurrentHashMap6 = (ConcurrentHashMap) concurrentHashMap.get(domain);
        if (concurrentHashMap6 == null) {
            return;
        }
        if (!concurrentHashMap6.containsKey(key)) {
            concurrentHashMap6.put(key, new ConcurrentHashMap());
        }
        ConcurrentHashMap concurrentHashMap7 = (ConcurrentHashMap) concurrentHashMap6.get(key);
        if (concurrentHashMap7 == null) {
            return;
        }
        concurrentHashMap7.put(containerId, c1508730pFs2);
    }
}
