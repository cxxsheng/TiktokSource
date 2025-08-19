package X;

/* renamed from: X.0gwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189380gwn extends AbstractC1275190jBC {
    public InterfaceC1189390gwo a;

    @Override // X.AbstractC1275190jBC
    public final void dispatchBegin(String str) {
        super.dispatchBegin(str);
        InterfaceC1189390gwo interfaceC1189390gwo = this.a;
        if (interfaceC1189390gwo != null) {
            interfaceC1189390gwo.LIZIZ();
        }
    }

    @Override // X.AbstractC1275190jBC
    public final void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
        super.dispatchEnd(j, j2, j3, j4, z);
        InterfaceC1189390gwo interfaceC1189390gwo = this.a;
        if (interfaceC1189390gwo != null) {
            interfaceC1189390gwo.LIZJ();
        }
    }
}
