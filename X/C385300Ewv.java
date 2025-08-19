package X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.0Ewv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385300Ewv implements InterfaceC2386311IMw {
    public final Function1<C385320Ewx, InterfaceC385310Eww> a;
    public InterfaceC385310Eww b;

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        InterfaceC385310Eww interfaceC385310Eww = this.b;
        if (interfaceC385310Eww != null) {
            interfaceC385310Eww.dispose();
        }
        this.b = null;
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
        this.b = this.a.invoke(C385290Ewu.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C385300Ewv(Function1<? super C385320Ewx, ? extends InterfaceC385310Eww> function1) {
        this.a = function1;
    }
}
