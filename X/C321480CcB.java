package X;

/* renamed from: X.0CcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C321480CcB implements C0CSY {
    public final InterfaceC321340Cbx LIZ;
    public final Integer LIZIZ;

    @Override // X.C0CSY
    public void LIZ(int i) {
        InterfaceC321340Cbx interfaceC321340Cbx = this.LIZ;
        if (interfaceC321340Cbx != null) {
            interfaceC321340Cbx.LJIILLIIL(i, this.LIZIZ);
        }
    }

    @Override // X.C0CSY
    public final void LIZIZ(String str) {
        InterfaceC321930Ccu interfaceC321930CcuLJIILJJIL;
        InterfaceC321340Cbx interfaceC321340Cbx = this.LIZ;
        if (interfaceC321340Cbx != null && (interfaceC321930CcuLJIILJJIL = interfaceC321340Cbx.LJIILJJIL()) != null) {
            interfaceC321930CcuLJIILJJIL.LJJIIZI(C337620D5h.LJIIIZ(str));
        }
    }

    public C321480CcB(InterfaceC321340Cbx interfaceC321340Cbx, Integer num) {
        this.LIZ = interfaceC321340Cbx;
        this.LIZIZ = num;
    }
}
