package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057370dVs extends C1038350d1C<C1048410dHQ> {
    public C1057090dVQ g;

    public final C1057090dVQ ml1() {
        C1057070dVO c1057070dVOH20;
        if (this.g == null) {
            InterfaceC1057470dW2 interfaceC1057470dW2 = (InterfaceC1057470dW2) al1(InterfaceC1057470dW2.class);
            if (interfaceC1057470dW2 != null) {
                c1057070dVOH20 = interfaceC1057470dW2.h20();
            } else {
                c1057070dVOH20 = null;
            }
            this.g = c1057070dVOH20;
        }
        return this.g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1057370dVs(C1048410dHQ initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
    }

    @Override // X.C1038350d1C, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1056960dVD) {
            kl1(event);
            return;
        }
        if (event instanceof C1057040dVL) {
            kl1(event);
        } else if (event instanceof C1056840dV1) {
            kl1(event);
        } else {
            if (!(event instanceof C1056850dV2)) {
                return;
            }
            kl1(event);
        }
    }
}
