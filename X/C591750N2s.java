package X;

/* renamed from: X.0N2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591750N2s {
    public static final C591750N2s LIZ = new C591750N2s();
    public static Object LIZIZ;

    public static void LIZ(C0NFD c0nfd) {
        Object obj = LIZIZ;
        if (obj != null) {
            C591760N2t.LIZIZ.removeLiveFloatManagerListener(obj);
            LIZIZ = null;
        }
        if (c0nfd != null) {
            LIZIZ = C591760N2t.LIZIZ.addLiveFloatManagerListener(c0nfd);
        }
    }
}
