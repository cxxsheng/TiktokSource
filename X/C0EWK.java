package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* renamed from: X.0EWK, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EWK implements C0EWV {
    public static final C0EWK LIZ = new C0EWK();

    @Override // X.C0EWV
    public final Object LIZ(C0ET8<? extends Object> property, C0EX9 context, C0EV2 state) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        return Float.valueOf(Duration.m3359getInWholeMillisecondsimpl(state.LIZLLL()) / 1000.0f);
    }
}
