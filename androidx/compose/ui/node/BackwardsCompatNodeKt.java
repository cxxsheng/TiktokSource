package androidx.compose.ui.node;

import X.C0FK2;
import X.C392320FJr;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BackwardsCompatNodeKt {
    public static final Function1<BackwardsCompatNode, Unit> LIZ;
    public static final Function1<BackwardsCompatNode, Unit> LIZIZ;

    static {
        new Object() { // from class: X.0FKh
        };
        LIZ = AFLambdaS360S0000000_8.get$arr$(65);
        LIZIZ = AFLambdaS360S0000000_8.get$arr$(66);
    }

    public static final boolean LIZ(BackwardsCompatNode backwardsCompatNode) {
        C392320FJr c392320FJr = C0FK2.LJ(backwardsCompatNode).x.LIZLLL;
        Intrinsics.checkNotNull(c392320FJr, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode");
        return c392320FJr.n;
    }
}
