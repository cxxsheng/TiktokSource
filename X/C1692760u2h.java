package X;

/* renamed from: X.0u2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692760u2h {
    public static volatile C1692760u2h LIZ;

    public final synchronized void LIZIZ() {
    }

    public static C1692760u2h LIZ() {
        if (LIZ == null) {
            synchronized (C1692760u2h.class) {
                if (LIZ == null) {
                    LIZ = new C1692760u2h();
                }
            }
        }
        return LIZ;
    }
}
