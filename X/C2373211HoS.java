package X;

/* renamed from: X.1HoS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373211HoS implements InterfaceC2373261HoX {
    public final C2373721HpH LIZ;
    public final int[] LIZIZ;
    public final C2373201HoR LIZJ;

    public C2373211HoS(C2373721HpH c2373721HpH, int[] iArr, C2373201HoR c2373201HoR) {
        if (c2373721HpH != null) {
            if (iArr != null) {
                if (c2373201HoR != null) {
                    this.LIZ = c2373721HpH;
                    this.LIZIZ = iArr;
                    this.LIZJ = c2373201HoR;
                    return;
                }
                throw new NullPointerException("addresses == null");
            }
            throw new NullPointerException("order == null");
        }
        throw new NullPointerException("method == null");
    }
}
