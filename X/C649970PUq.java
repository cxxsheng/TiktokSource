package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649970PUq implements C0PV3 {
    public final InterfaceC649980PUr a;

    @Override // X.C0PV3
    public final void LIZ(AbstractC650060PUz state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public C649970PUq(InterfaceC649980PUr lc) {
        Intrinsics.checkNotNullParameter(lc, "lc");
        this.a = lc;
    }

    @Override // X.C0PV3
    public void onEvent(C0PUI e, AbstractC650060PUz state) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(state, "state");
        if (e instanceof C315120CGt) {
            this.a.Oe0();
            return;
        }
        if (e instanceof C0PUO) {
            this.a.sU0();
            return;
        }
        if (e instanceof C0PUQ) {
            this.a.gp0();
        } else if (e instanceof C0PUP) {
            this.a.Q70();
        } else {
            if (e instanceof C0PUR) {
                this.a.O10();
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
