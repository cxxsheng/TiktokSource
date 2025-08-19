package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0trU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685810trU extends C13YX<Runnable> {
    public final Runnable d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return "CleanPlayerReleaseCallback";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685810trU(RunnableC1354820lFd callback) {
        super(callback, true);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = callback;
    }
}
