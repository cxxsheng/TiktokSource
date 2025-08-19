package X;

import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EW9, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EW9 {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0EWH] */
    public static C0EWH LIZ(final C0EWA c0ewa, final Function4 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new C0EWV() { // from class: X.0EWH
            @Override // X.C0EWV
            public final Object LIZ(C0ET8 value, C0EX9 variables, C0EV2 state) {
                Function4 function4 = block;
                C0EWA c0ewa2 = c0ewa;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(variables, "variables");
                Intrinsics.checkNotNullParameter(state, "state");
                return function4.invoke(c0ewa2.LIZ(value, variables, state), value, variables, state);
            }
        };
    }
}
