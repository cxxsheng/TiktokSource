package X;

/* renamed from: X.0jl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297470jl8 implements InterfaceC1297440jl5 {
    public final /* synthetic */ C1297460jl7 LIZ;

    public C1297470jl8(C1297460jl7 c1297460jl7) {
        this.LIZ = c1297460jl7;
    }

    @Override // X.InterfaceC1297440jl5
    public final void LIZ(float f) {
        C1297460jl7 c1297460jl7 = this.LIZ;
        if (c1297460jl7.LJ == 0.0f && f != 0.0f && !c1297460jl7.LJFF) {
            c1297460jl7.LJFF = true;
            c1297460jl7.LIZ(true);
            InterfaceC1297480jl9 interfaceC1297480jl9 = c1297460jl7.LIZJ;
            if (interfaceC1297480jl9 != null) {
                interfaceC1297480jl9.onStartPull();
            }
        }
        InterfaceC1297480jl9 interfaceC1297480jl92 = this.LIZ.LIZJ;
        if (interfaceC1297480jl92 != null) {
            interfaceC1297480jl92.LIZ();
        }
        C1297460jl7 c1297460jl72 = this.LIZ;
        if (c1297460jl72.LJ != 0.0f && f == 0.0f && c1297460jl72.LJFF) {
            c1297460jl72.LJFF = false;
            InterfaceC1297480jl9 interfaceC1297480jl93 = c1297460jl72.LIZJ;
            if (interfaceC1297480jl93 != null) {
                interfaceC1297480jl93.onStopPull();
            }
            c1297460jl72.LIZ(false);
        }
        this.LIZ.LJ = f;
    }
}
