package X;

/* renamed from: X.1A3O, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A3O {
    public static volatile C1A3O LJ;
    public InterfaceC445080HQp LIZ;
    public C445050HQm LIZIZ;
    public C1A3G LIZJ;
    public boolean LIZLLL;

    public static C1A3O LIZ() {
        if (LJ == null) {
            synchronized (C1A3O.class) {
                if (LJ == null) {
                    LJ = new C1A3O();
                }
            }
        }
        return LJ;
    }
}
