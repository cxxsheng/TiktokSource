package X;

/* renamed from: X.13Bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20011013Bh {
    public static final boolean LIZ;
    public static C20011513Bm LIZIZ;

    static {
        InterfaceC20011113Bi interfaceC20011113Bi = C20011713Bo.LIZIZ;
        if (interfaceC20011113Bi != null) {
            interfaceC20011113Bi.isTestChannel();
        }
        LIZ = false;
        LIZIZ = null;
    }

    public static C20011513Bm LIZIZ() {
        C20011513Bm c20011513Bm = LIZIZ;
        if (c20011513Bm != null) {
            return c20011513Bm;
        }
        if (C20011713Bo.LIZIZ != null) {
            synchronized (C20011013Bh.class) {
                if (LIZIZ == null) {
                    C20012313Bu logger = C20011713Bo.LIZIZ.getLogger();
                    LIZIZ = logger;
                    if (logger == null) {
                        LIZIZ = C20011613Bn.LIZ;
                    }
                }
            }
            return LIZIZ;
        }
        return C20011613Bn.LIZ;
    }

    public static void LIZ(String str, String str2) {
        LIZIZ().LIZ(str, str2);
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        LIZIZ().LIZJ(str, str2);
    }
}
