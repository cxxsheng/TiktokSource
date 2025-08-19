package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037520czr extends C1038350d1C<C1035300cwH> {
    public InterfaceC1037540czt g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        return new InterfaceC1037540czt() { // from class: X.0czs
            @Override // X.InterfaceC1037540czt
            public final void updateState() {
                InterfaceC1037540czt interfaceC1037540czt = this.a.g;
                if (interfaceC1037540czt != null) {
                    interfaceC1037540czt.updateState();
                }
            }

            @Override // X.InterfaceC1037540czt
            public final void MA(int i, long j) {
                InterfaceC1037540czt interfaceC1037540czt = this.a.g;
                if (interfaceC1037540czt != null) {
                    interfaceC1037540czt.MA(i, j);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037520czr(C1035300cwH s) {
        super(s);
        Intrinsics.checkNotNullParameter(s, "s");
    }
}
