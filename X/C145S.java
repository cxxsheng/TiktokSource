package X;

/* renamed from: X.145S, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C145S {
    public static final C145S LIZ = new C145S();
    public static C145Q LIZIZ;

    public static C145Q LIZ() {
        if (LIZIZ == null) {
            synchronized (C145S.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C145Q();
                }
            }
        }
        C145Q c145q = LIZIZ;
        if (c145q == null) {
            return new C145Q();
        }
        return c145q;
    }
}
