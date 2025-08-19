package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vwh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765920vwh {
    @JvmStatic
    public static C1765910vwg LIZ(String pageKey) {
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        ConcurrentHashMap<String, C1765910vwg> concurrentHashMap = C1765910vwg.LIZIZ;
        if (!concurrentHashMap.containsKey(pageKey)) {
            concurrentHashMap.put(pageKey, new C1765910vwg(pageKey));
        }
        return concurrentHashMap.get(pageKey);
    }
}
