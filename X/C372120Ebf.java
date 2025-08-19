package X;

import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Ebf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372120Ebf extends C0FK7 implements InterfaceC372170Ebk, C0FLH {
    public InterfaceC372150Ebi n;
    public boolean o;

    @Override // X.C0FK7
    public final void LJZI() {
        InterfaceC372150Ebi interfaceC372150Ebi = this.n;
        if (interfaceC372150Ebi != null) {
            interfaceC372150Ebi.release();
        }
        this.n = null;
    }

    @Override // X.C0FLH
    public final void LJLLI() {
        C387240F0d c387240F0dLIZJ;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0FKC.LIZ(this, new ALambdaS533S0200000_8(objectRef, (Ref.ObjectRef<InterfaceC372130Ebg>) this, (C372120Ebf) 1));
        InterfaceC372130Ebg interfaceC372130Ebg = (InterfaceC372130Ebg) objectRef.element;
        if (this.o) {
            InterfaceC372150Ebi interfaceC372150Ebi = this.n;
            if (interfaceC372150Ebi != null) {
                interfaceC372150Ebi.release();
            }
            if (interfaceC372130Ebg != null) {
                c387240F0dLIZJ = interfaceC372130Ebg.LIZJ();
            } else {
                c387240F0dLIZJ = null;
            }
            this.n = c387240F0dLIZJ;
        }
    }
}
