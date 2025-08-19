package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0trW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685830trW extends C13YX<InterfaceC1685930trg> {
    public final InterfaceC1685930trg d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return "HardwareBufferSnapshotListener";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685830trW(C024J listener) {
        super(listener, true);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }
}
