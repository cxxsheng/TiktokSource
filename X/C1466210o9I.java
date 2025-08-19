package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o9I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466210o9I implements InterfaceC21085017Wj {
    public final C1464280o6B LIZ;

    @Override // X.InterfaceC21085017Wj
    public final long getGameId() {
        return this.LIZ.LJIILL();
    }

    @Override // X.InterfaceC21085017Wj
    public final String getGameName() {
        return this.LIZ.LJIILLIIL();
    }

    public C1466210o9I(C1464280o6B original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
