package X;

/* renamed from: X.13M0, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13M0 {
    public static volatile C13M0 LJII;
    public volatile boolean LIZ;
    public float LIZJ;
    public long LIZLLL;
    public float LJFF;
    public long LJI;
    public boolean LIZIZ = true;
    public boolean LJ = true;

    public static C13M0 LIZ() {
        if (LJII == null) {
            synchronized (C13M0.class) {
                if (LJII == null) {
                    LJII = new C13M0();
                }
            }
        }
        return LJII;
    }
}
