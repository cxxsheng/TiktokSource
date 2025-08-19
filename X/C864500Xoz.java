package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864500Xoz<S, T> implements InterfaceC864540Xp3<S, T> {
    public final InterfaceC864560Xp5<S, T> LIZ;
    public final C864590Xp8<S> LIZIZ;

    @Override // X.InterfaceC864530Xp2
    public final C864590Xp8<S> LIZIZ(S s) {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC864560Xp5
    public final T LIZ(S s) {
        return this.LIZ.LIZ(s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C864500Xoz(InterfaceC864560Xp5<S, ? extends T> transformer, C864590Xp8<S> c864590Xp8) {
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        this.LIZ = transformer;
        this.LIZIZ = c864590Xp8;
    }
}
