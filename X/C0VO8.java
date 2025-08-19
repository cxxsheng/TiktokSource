package X;

/* renamed from: X.0VO8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VO8 {
    public static volatile C0VO8 LIZIZ;
    public static final Object LIZJ = new Object();
    public C0VOA LIZ;

    public static C0VO8 LIZ() {
        if (LIZIZ == null) {
            synchronized (C0VO8.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0VO8();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(C0VO4 c0vo4) {
        synchronized (LIZJ) {
            C0VOA c0voa = this.LIZ;
            if (c0voa != null) {
                c0voa.LIZ(c0vo4);
                this.LIZ = null;
            }
        }
    }
}
