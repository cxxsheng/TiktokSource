package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.116V, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116V {
    public static C2241291ChA LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C2241301ChB c2241301ChB = new C2241301ChB();
        block.invoke(c2241301ChB);
        return new C2241291ChA(c2241301ChB);
    }
}
