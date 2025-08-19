package X;

/* renamed from: X.0Anu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277790Anu {
    public static boolean LIZLLL = true;
    public static C277790Anu LJ;
    public InterfaceC281700AuD LIZ;
    public InterfaceC277780Ant LIZIZ;
    public InterfaceC276940AmX LIZJ;

    public final int LIZ() {
        InterfaceC277780Ant interfaceC277780Ant = this.LIZIZ;
        if (interfaceC277780Ant == null) {
            return -1;
        }
        return interfaceC277780Ant.getNetQuality();
    }

    public static synchronized C277790Anu LIZIZ() {
        if (LJ == null) {
            LJ = new C277790Anu();
        }
        return LJ;
    }
}
