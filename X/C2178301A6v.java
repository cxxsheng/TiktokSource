package X;

/* renamed from: X.1A6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178301A6v {
    public static final C2178321A6x LIZ = new ThreadLocal<byte[]>() { // from class: X.1A6x
        @Override // java.lang.ThreadLocal
        public final byte[] initialValue() {
            return new byte[512];
        }
    };
    public static long LIZIZ = -1;
    public static final C2178311A6w LIZJ = new C2178311A6w();
    public static final C2178291A6u LIZLLL = new C2178291A6u();
    public static C2178301A6v LJ;

    public static synchronized C2178301A6v LIZ() {
        if (LJ == null) {
            LJ = new C2178301A6v();
        }
        return LJ;
    }
}
