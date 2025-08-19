package X;

/* renamed from: X.075U, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C075U {
    public static volatile C075U LIZIZ;
    public final C651402Zh<Object, String> LIZ = new C651402Zh<>(50);

    public static C075U LIZ() {
        if (LIZIZ == null) {
            synchronized (C075U.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C075U();
                }
            }
        }
        return LIZIZ;
    }
}
