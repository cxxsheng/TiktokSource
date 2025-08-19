package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206191BGc implements InterfaceC2206261BGj {
    public final C1BGL LIZ;
    public final InterfaceC2206221BGf LIZIZ;

    @Override // X.InterfaceC2206261BGj
    public final void LIZ(boolean z) {
        this.LIZIZ.LIZ(z, this.LIZ.LJ.LJIJJLI);
    }

    public C2206191BGc(C1BGL manager, InterfaceC2206221BGf listener) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = manager;
        this.LIZIZ = listener;
    }
}
