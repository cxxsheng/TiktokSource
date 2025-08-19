package X;

import Y.AObjectS276S0000000_8;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXX, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXX {
    public static final AObjectS276S0000000_8 LIZ = new AObjectS276S0000000_8(3);
    public static final AObjectS276S0000000_8 LIZIZ = new AObjectS276S0000000_8(4);
    public static final AObjectS276S0000000_8 LIZJ = new AObjectS276S0000000_8(5);

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0EXW] */
    public static final C0EXW LIZ(final C0EWV a, final C0EWV b, final Function2 comparator) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        return new C0EWV() { // from class: X.0EXW
            @Override // X.C0EWV
            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                Function2 function2 = comparator;
                C0EWV c0ewv = a;
                C0EWV c0ewv2 = b;
                Intrinsics.checkNotNullParameter(property, "property");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(state, "state");
                Object objLIZ = c0ewv.LIZ(property, context, state);
                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Comparable<*>");
                Object objLIZ2 = c0ewv2.LIZ(property, context, state);
                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Comparable<*>");
                return function2.invoke(objLIZ, objLIZ2);
            }
        };
    }
}
