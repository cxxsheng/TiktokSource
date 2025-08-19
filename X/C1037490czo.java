package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037490czo extends C1038350d1C<C1035300cwH> {
    public InterfaceC1037510czq g;

    @Override // com.ss.android.ugc.aweme.arch.logic.StateViewModel
    public final InterfaceC1037470czm hl1() {
        return new InterfaceC1037510czq() { // from class: X.0czp
            @Override // X.InterfaceC1037510czq
            public final void updateState() {
                InterfaceC1037510czq interfaceC1037510czq = this.a.g;
                if (interfaceC1037510czq != null) {
                    interfaceC1037510czq.updateState();
                }
            }

            @Override // X.InterfaceC1037510czq
            public final void d31(int i) {
                InterfaceC1037510czq interfaceC1037510czq = this.a.g;
                if (interfaceC1037510czq != null) {
                    interfaceC1037510czq.d31(i);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037490czo(C1035300cwH s) {
        super(s);
        Intrinsics.checkNotNullParameter(s, "s");
    }
}
