package X;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169H, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C169H implements C169Y {
    public final View a;
    public final C168U b;
    public final C169S c;

    @Override // X.AnonymousClass1689
    public final void reset() {
        this.c.LIZ();
    }

    @Override // X.AnonymousClass1689
    public final void LIZIZ(AnonymousClass1688 anonymousClass1688) {
        C16A5 state = (C16A5) anonymousClass1688;
        Intrinsics.checkNotNullParameter(state, "state");
        this.c.LIZIZ(state.LIZIZ);
    }

    public C169H(View origin, C168W anchor, C207711169q vm, C168U et) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        this.a = origin;
        this.b = et;
        this.c = new C169S(this, anchor, vm, et);
        origin.getContext();
        C16A5 c16a5 = C16A5.LJFF;
        C16AU.LIZ();
    }
}
