package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oa7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482840oa7 {
    public static final ConcurrentHashMap<String, C1482710oZu> LIZ = new ConcurrentHashMap<>();

    public static C1482710oZu LIZ(String bizKey) {
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        ConcurrentHashMap<String, C1482710oZu> concurrentHashMap = LIZ;
        C1482710oZu c1482710oZu = concurrentHashMap.get(bizKey);
        if (c1482710oZu == null) {
            C1482710oZu c1482710oZu2 = concurrentHashMap.get("host");
            Intrinsics.checkNotNull(c1482710oZu2);
            return c1482710oZu2;
        }
        return c1482710oZu;
    }
}
