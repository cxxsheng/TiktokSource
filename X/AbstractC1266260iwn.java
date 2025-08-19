package X;

/* renamed from: X.0iwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1266260iwn<A> {
    public abstract void LIZIZ(char[] cArr, int i, int i2, int i3, Object obj);

    public abstract int LIZJ(A a);

    public final void LIZ(C1266250iwm c1266250iwm, A a) {
        int i;
        int iLIZJ = LIZJ(a);
        char[] cArr = c1266250iwm.LIZIZ;
        int i2 = c1266250iwm.LIZJ;
        int i3 = 0;
        while (true) {
            i = iLIZJ + i2;
            if (i < cArr.length) {
                break;
            }
            int length = cArr.length - i2;
            LIZIZ(cArr, i3, i2, length, a);
            InterfaceC1266420ix3 interfaceC1266420ix3 = c1266250iwm.LIZ;
            char[] cArr2 = c1266250iwm.LIZIZ;
            interfaceC1266420ix3.LIZJ(cArr2, cArr2.length);
            if (i2 != 0) {
                c1266250iwm.LIZJ = 0;
                i2 = 0;
            }
            i3 += length;
            iLIZJ -= length;
        }
        if (iLIZJ > 0) {
            LIZIZ(cArr, i3, i2, iLIZJ, a);
            c1266250iwm.LIZJ = i;
        }
    }
}
