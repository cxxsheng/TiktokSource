package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cT2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017170cT2 {
    public static final ConcurrentHashMap<String, Function1<Boolean, Unit>> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ConcurrentHashMap<String, Function1<Boolean, Unit>> concurrentHashMap = LIZ;
        if (concurrentHashMap.contains(id)) {
            Function1<Boolean, Unit> function1 = concurrentHashMap.get(id);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            concurrentHashMap.remove(id);
        }
    }
}
