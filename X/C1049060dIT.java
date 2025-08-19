package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dIT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049060dIT extends StateViewModel<C1049040dIR> {
    public AbstractC1049720dJX g;

    public final AbstractC1049720dJX ml1() {
        AbstractC1049720dJX abstractC1049720dJXYi0;
        if (this.g == null) {
            InterfaceC1049070dIU interfaceC1049070dIU = (InterfaceC1049070dIU) al1(InterfaceC1049070dIU.class);
            if (interfaceC1049070dIU != null) {
                abstractC1049720dJXYi0 = interfaceC1049070dIU.Yi0();
            } else {
                abstractC1049720dJXYi0 = null;
            }
            this.g = abstractC1049720dJXYi0;
        }
        return this.g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1049060dIT(C1049040dIR initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
    }

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1049760dJb) {
            ll1(new ALambdaS908S0100000_24((AbstractC1049740dJZ) event, 498));
        }
    }
}
