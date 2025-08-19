package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508710pFq {
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0pFo] */
    public static void LIZ(ConcurrentHashMap concurrentHashMap, String key, String domain, String containerId, final WeakReference wrBridgeContext) {
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        ConcurrentHashMap concurrentHashMap4;
        C1508740pFt c1508740pFt;
        AtomicInteger atomicIntegerLJ;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Intrinsics.checkNotNullParameter(wrBridgeContext, "wrBridgeContext");
        if (concurrentHashMap != null && (concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(domain)) != null && (concurrentHashMap3 = (ConcurrentHashMap) concurrentHashMap2.get(key)) != null && concurrentHashMap3.containsKey(containerId)) {
            ConcurrentHashMap concurrentHashMap5 = (ConcurrentHashMap) concurrentHashMap.get(domain);
            if (concurrentHashMap5 != null && (concurrentHashMap4 = (ConcurrentHashMap) concurrentHashMap5.get(key)) != null && (c1508740pFt = (C1508740pFt) concurrentHashMap4.get(containerId)) != null && (atomicIntegerLJ = c1508740pFt.LJ()) != null) {
                atomicIntegerLJ.getAndIncrement();
                return;
            }
            return;
        }
        C1508740pFt c1508740pFt2 = new C1508740pFt(new InterfaceC1508950pGE() { // from class: X.0pFo
            @Override // X.InterfaceC1508950pGE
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
        c1508740pFt2.LJ().incrementAndGet();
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
        concurrentHashMap7.put(containerId, c1508740pFt2);
    }
}
