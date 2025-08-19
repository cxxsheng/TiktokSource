package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXP, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EXP implements C0EWV {
    public final C0EWV LIZ;
    public final C0EWV LIZIZ;

    public C0EXP(C0EWV variable, C0EWV index) {
        Intrinsics.checkNotNullParameter(variable, "variable");
        Intrinsics.checkNotNullParameter(index, "index");
        this.LIZ = variable;
        this.LIZIZ = index;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        Object objLIZ = this.LIZ.LIZ(property, context, state);
        Object objLIZ2 = this.LIZIZ.LIZ(property, context, state);
        Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Number");
        Object objLIZIZ = C0EXO.LIZIZ(((Number) objLIZ2).intValue(), objLIZ);
        if (objLIZIZ == null) {
            return C370390EXi.LIZ;
        }
        return objLIZIZ;
    }
}
