package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720860S9h extends AbstractC720850S9g {
    public static final C720860S9h LIZIZ = new C720860S9h();

    public C720860S9h() {
        super("music_mob_preload_state_preloading");
    }

    @Override // X.AbstractC720850S9g
    public final AbstractC720850S9g LIZ(AbstractC720850S9g nextState) {
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        if (!Intrinsics.areEqual(nextState, C720880S9j.LIZIZ)) {
            return this;
        }
        return nextState;
    }
}
