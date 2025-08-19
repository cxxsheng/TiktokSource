package X;

import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12wU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19959912wU {
    @JvmStatic
    public static C19960112wW LIZ() {
        if (C19960112wW.LJ) {
            ConcurrentLinkedDeque<C19960112wW> concurrentLinkedDeque = C19960112wW.LIZJ;
            if (!concurrentLinkedDeque.isEmpty()) {
                C19960112wW first = concurrentLinkedDeque.getFirst();
                Intrinsics.checkNotNullExpressionValue(first, "getFirst(...)");
                return first;
            }
        }
        C19960112wW.LJ = true;
        C19960112wW c19960112wW = new C19960112wW();
        c19960112wW.LJI("create_time_ms", Long.valueOf(System.currentTimeMillis()), false);
        C19960112wW.LIZJ.addFirst(c19960112wW);
        return c19960112wW;
    }
}
