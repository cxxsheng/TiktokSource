package X;

import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947440aeZ {
    public static final void LIZ(Object task) {
        C2333971GHo c2333971GHo = C950050aim.LIZ.get();
        Intrinsics.checkNotNull(task, "null cannot be cast to non-null type com.bytedance.rts.foundation.Task");
        c2333971GHo.getClass();
        Intrinsics.checkNotNullParameter(task, "task");
        ((LinkedList) c2333971GHo.LIZ).remove(task);
    }

    public static final C2333981GHp LIZIZ(int i, Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        C2333971GHo c2333971GHo = C950050aim.LIZ.get();
        Intrinsics.checkNotNullExpressionValue(c2333971GHo, "ThreadLocalLooper.looper.get()");
        return c2333971GHo.LIZ(i, false, action);
    }
}
