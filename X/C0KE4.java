package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KE4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KE4 {
    public static C0KE5 LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, C0KE5> concurrentHashMap = C0KE5.LJ;
        C0KE5 c0ke5 = concurrentHashMap.get(id);
        if (c0ke5 == null) {
            C0KE5 c0ke52 = new C0KE5(id);
            concurrentHashMap.put(id, c0ke52);
            return c0ke52;
        }
        return c0ke5;
    }
}
