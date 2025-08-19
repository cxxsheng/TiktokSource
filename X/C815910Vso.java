package X;

/* renamed from: X.0Vso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815910Vso {
    public static C815910Vso LIZJ;
    public int LIZ;
    public int LIZIZ;

    public static C815910Vso LIZ() {
        if (LIZJ == null) {
            synchronized (C815910Vso.class) {
                if (LIZJ == null) {
                    LIZJ = new C815910Vso();
                }
            }
        }
        return LIZJ;
    }
}
