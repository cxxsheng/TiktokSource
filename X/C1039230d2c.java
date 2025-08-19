package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039230d2c extends C1038620d1d<C1037380czd> {
    public InterfaceC1039160d2V g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        return new InterfaceC1039160d2V() { // from class: X.0d2d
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1039230d2c(C1037380czd initialState) {
        super(initialState);
        Intrinsics.checkNotNullParameter(initialState, "initialState");
    }
}
