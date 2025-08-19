package X;

/* renamed from: X.18nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21434418nj {
    public int LIZ;
    public InterfaceC21434518nk LIZIZ;
    public boolean LIZJ;

    public final synchronized void LIZ() {
        this.LIZIZ = null;
        this.LIZ = 0;
    }

    public final synchronized void LIZIZ(int i, boolean z) {
        if (i > this.LIZ) {
            this.LIZJ = z;
            this.LIZ = i;
            InterfaceC21434518nk interfaceC21434518nk = this.LIZIZ;
            if (interfaceC21434518nk != null) {
                interfaceC21434518nk.LIZ(i);
            }
        }
    }
}
