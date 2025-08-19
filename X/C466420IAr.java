package X;

/* renamed from: X.0IAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466420IAr {
    public static volatile C466420IAr LJ;
    public final C0IA1 LIZ = new C0IA1();
    public final C0IA4 LIZIZ = new C0IA4();
    public final C0ICA LIZJ = new C0ICA();
    public final C0IAY LIZLLL = new C0IAY();

    public static C466420IAr LIZ() {
        if (LJ == null) {
            synchronized (C466420IAr.class) {
                if (LJ == null) {
                    LJ = new C466420IAr();
                }
            }
        }
        return LJ;
    }
}
