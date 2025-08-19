package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237731CbQ implements InterfaceC2237761CbT {
    public final Runnable LIZ;

    @Override // X.InterfaceC2237761CbT
    public final void LIZ() {
        this.LIZ.run();
    }

    public C2237731CbQ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LIZ = runnable;
    }
}
