package X;

/* renamed from: X.19lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21676419lf implements InterfaceC21655319iG {
    public static final C21676419lf LIZ = new C21676419lf();
    public static volatile boolean LIZIZ;

    @Override // X.InterfaceC21655319iG
    public final void description() {
    }

    @Override // X.InterfaceC21655319iG
    public final boolean LIZ(int i) {
        if (i != 2 && i != 1) {
            return false;
        }
        if (((C01CX.LIZ() & 4) <= 0 || i != 2) && !LIZIZ) {
            return true;
        }
        return false;
    }
}
