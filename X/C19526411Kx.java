package X;

/* renamed from: X.11Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19526411Kx extends AbstractC1275190jBC {
    public InterfaceC19526511Ky a;

    @Override // X.AbstractC1275190jBC
    public final void dispatchBegin(String str) {
        super.dispatchBegin(str);
        InterfaceC19526511Ky interfaceC19526511Ky = this.a;
        if (interfaceC19526511Ky != null) {
            interfaceC19526511Ky.LIZIZ();
        }
    }

    @Override // X.AbstractC1275190jBC
    public final void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
        super.dispatchEnd(j, j2, j3, j4, z);
        InterfaceC19526511Ky interfaceC19526511Ky = this.a;
        if (interfaceC19526511Ky != null) {
            interfaceC19526511Ky.LIZJ();
        }
    }
}
