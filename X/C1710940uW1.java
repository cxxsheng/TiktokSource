package X;

import com.ss.android.ugc.im.fps.ActionType;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710940uW1 {
    public static C1710930uW0 LIZ(ActionType name, Function0 function0) {
        C1710930uW0 c1710930uW0Poll;
        Intrinsics.checkNotNullParameter(name, "name");
        ConcurrentLinkedDeque<C1710930uW0> concurrentLinkedDeque = C1710930uW0.LJ;
        synchronized (concurrentLinkedDeque) {
            c1710930uW0Poll = concurrentLinkedDeque.poll();
            if (c1710930uW0Poll == null) {
                c1710930uW0Poll = new C1710930uW0();
            }
        }
        c1710930uW0Poll.LIZ = name;
        c1710930uW0Poll.LIZLLL = function0;
        return c1710930uW0Poll;
    }
}
