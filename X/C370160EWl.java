package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EWl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final /* synthetic */ class C370160EWl implements C0EWV {
    public final /* synthetic */ C0EWV LIZ;
    public final /* synthetic */ C0EWV LIZIZ;

    public /* synthetic */ C370160EWl(C0EWV c0ewv, C0EWV c0ewv2) {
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
        return C382440EsJ.LIZ(c0ewv.LIZ(property, context, state), c0ewv2.LIZ(property, context, state));
    }
}
