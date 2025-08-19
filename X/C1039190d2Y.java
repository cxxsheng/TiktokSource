package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039190d2Y extends C1038620d1d<C1037380czd> {
    public InterfaceC1039160d2V g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        return new InterfaceC1039160d2V() { // from class: X.0d2a
            @Override // X.InterfaceC1039160d2V
            public final RecyclerView getRecyclerView() {
                InterfaceC1039160d2V interfaceC1039160d2V = this.a.g;
                if (interfaceC1039160d2V != null) {
                    return interfaceC1039160d2V.getRecyclerView();
                }
                return null;
            }
        };
    }

    @Override // X.C1038620d1d, com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final void cl1(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1047950dGg) {
            kl1(event);
        } else {
            if (!(event instanceof C1047940dGf)) {
                return;
            }
            kl1(event);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1039190d2Y(C1047690dGG cmtContext, C1037380czd initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(initialState, "initialState");
    }
}
