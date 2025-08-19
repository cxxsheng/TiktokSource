package X;

/* renamed from: X.0FGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391450FGi implements C0F0V {
    public final int LIZ;
    public final long LIZIZ;
    public InterfaceC391460FGj LIZJ;
    public boolean LIZLLL;

    @Override // X.C0F0V
    public final void cancel() {
        if (!this.LIZLLL) {
            this.LIZLLL = true;
            InterfaceC391460FGj interfaceC391460FGj = this.LIZJ;
            if (interfaceC391460FGj != null) {
                interfaceC391460FGj.dispose();
            }
            this.LIZJ = null;
        }
    }

    public C391450FGi(long j, int i) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
