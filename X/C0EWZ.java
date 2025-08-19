package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final /* synthetic */ class C0EWZ implements C0EWV {
    public final /* synthetic */ C0EWV LIZ;
    public final /* synthetic */ C0EWV LIZIZ;

    public /* synthetic */ C0EWZ(C0EWV c0ewv, C0EWV c0ewv2) {
        this.LIZ = c0ewv;
        this.LIZIZ = c0ewv2;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        C0EWV c0ewv = this.LIZ;
        C0EWV c0ewv2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        return C370200EWp.LIZ(c0ewv.LIZ(property, context, state), c0ewv2.LIZ(property, context, state));
    }
}
