package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370130EWi implements C0EWV {
    public final C0EWV LIZ;
    public C0EWV LIZIZ;
    public C0EWV LIZJ;

    public C370130EWi() {
        this(null, 7);
    }

    public C370130EWi(C0EWV condition, int i) {
        condition = (i & 1) != 0 ? C0EWS.LIZ(Boolean.TRUE) : condition;
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.LIZ = condition;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        C0EWV c0ewv;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        Object objLIZ = this.LIZ.LIZ(property, context, state);
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objLIZ).booleanValue()) {
            c0ewv = this.LIZIZ;
        } else {
            c0ewv = this.LIZJ;
        }
        if (c0ewv != null) {
            c0ewv.LIZ(property, context, state);
        }
        return C370390EXi.LIZ;
    }
}
