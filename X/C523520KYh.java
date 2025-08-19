package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C523520KYh {
    public static final ConcurrentHashMap<String, C523510KYg> LIZ = new ConcurrentHashMap<>();

    public static C523510KYg LIZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ConcurrentHashMap<String, C523510KYg> concurrentHashMap = LIZ;
        if (concurrentHashMap.size() > 10) {
            C1530300pof.LIZJ("Session 可能存在泄漏");
        }
        C523510KYg c523510KYg = concurrentHashMap.get(sessionId);
        if (c523510KYg == null) {
            c523510KYg = new C523510KYg();
        }
        concurrentHashMap.put(sessionId, c523510KYg);
        return c523510KYg;
    }
}
