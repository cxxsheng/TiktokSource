package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0trX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685840trX extends C13YX<C1685830trW> {
    public final C1685830trW d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return "CaptureSnapshot";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685840trX(C1685830trW listener) {
        super(listener, true);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }
}
