package X;

import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12wT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19959812wT {
    @JvmStatic
    public static C19960012wV LIZIZ(String str) {
        ConcurrentLinkedDeque<C19960012wV> concurrentLinkedDeque = C19960012wV.LJ;
        if ((!concurrentLinkedDeque.isEmpty()) && str != null) {
            C19960012wV first = concurrentLinkedDeque.getFirst();
            if (Intrinsics.areEqual(first.LIZIZ, str)) {
                return first;
            }
            return null;
        }
        return null;
    }

    @JvmStatic
    public static C19960012wV LIZ(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        C19960012wV c19960012wVLIZIZ = LIZIZ(userId);
        if (c19960012wVLIZIZ != null) {
            return c19960012wVLIZIZ;
        }
        C19960012wV c19960012wV = new C19960012wV(userId);
        long jCurrentTimeMillis = System.currentTimeMillis();
        c19960012wV.LJI("create_time_ms", Long.valueOf(jCurrentTimeMillis), false);
        c19960012wV.LJI("update_time_ms", Long.valueOf(jCurrentTimeMillis), false);
        C19960012wV.LJ.addFirst(c19960012wV);
        return c19960012wV;
    }
}
