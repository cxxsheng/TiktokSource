package X;

/* renamed from: X.0sf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1639630sf0<E> {
    public final Object[] LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public final InterfaceC1639800sfH LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        int i = 1;
        int i2 = 2;
        while (true) {
            int i3 = this.LIZJ;
            if (i2 <= i3) {
                int i4 = i2 + 1;
                if (i4 <= i3) {
                    InterfaceC1639800sfH interfaceC1639800sfH = this.LIZLLL;
                    Object[] objArr = this.LIZ;
                    if (interfaceC1639800sfH.compare(objArr[i4], objArr[i2])) {
                        i2 = i4;
                    }
                }
                InterfaceC1639800sfH interfaceC1639800sfH2 = this.LIZLLL;
                Object[] objArr2 = this.LIZ;
                if (interfaceC1639800sfH2.compare(objArr2[i2], objArr2[i])) {
                    Object[] objArr3 = this.LIZ;
                    Object obj = objArr3[i];
                    objArr3[i] = objArr3[i2];
                    objArr3[i2] = obj;
                    i = i2;
                    i2 *= 2;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public C1639630sf0(int i, C1639690sf6 c1639690sf6) {
        this.LIZIZ = i;
        this.LIZ = new Object[i + 1];
        this.LIZLLL = c1639690sf6;
    }
}
