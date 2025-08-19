package X;

/* renamed from: X.13LU, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13LU {
    public static volatile C13LU LIZJ;
    public C20038013Lr LIZ;
    public boolean LIZIZ;

    public static C13LU LIZ() {
        if (LIZJ == null) {
            synchronized (C13LU.class) {
                if (LIZJ == null) {
                    LIZJ = new C13LU();
                }
            }
        }
        return LIZJ;
    }
}
