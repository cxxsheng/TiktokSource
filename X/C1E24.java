package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E24, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E24 extends AbstractC2278851E1o {
    public final Function0<InterfaceC2278951E1y> LIZLLL;

    @Override // X.AbstractC2278851E1o
    public final void LJII() {
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZLLL.invoke();
        if (interfaceC2278951E1yInvoke != null) {
            interfaceC2278951E1yInvoke.LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1E24(Function0<? extends InterfaceC2278951E1y> viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        this.LIZLLL = viewProvider;
    }
}
