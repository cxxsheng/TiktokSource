package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EW0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EW0 extends C0EWE {
    public final C0EWV LIZ;

    public C0EW0(C0EWV c0ewv) {
        this.LIZ = c0ewv;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        C0EWV c0ewv = this.LIZ;
        if (c0ewv != null) {
            Object objLIZ = c0ewv.LIZ(property, context, state);
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type io.github.alexzhirkevich.compottie.internal.animation.RawProperty<*>");
            return objLIZ;
        }
        return property;
    }
}
