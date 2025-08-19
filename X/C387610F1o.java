package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0F1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387610F1o extends C0FK7 implements InterfaceC390010FAu {
    public Function1<? super InterfaceC370990EZq, Unit> n;

    @Override // X.InterfaceC390010FAu
    public final /* synthetic */ void LJJI() {
    }

    public C387610F1o(Function1<? super InterfaceC370990EZq, Unit> function1) {
        this.n = function1;
    }

    @Override // X.InterfaceC390010FAu
    public final void LJIIIIZZ(InterfaceC370990EZq interfaceC370990EZq) {
        this.n.invoke(interfaceC370990EZq);
    }
}
