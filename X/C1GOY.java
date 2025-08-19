package X;

/* renamed from: X.1GOY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GOY extends C1GOZ {
    public static volatile C1GOY LIZ;

    public static C1GOY LIZIZ() {
        if (LIZ == null) {
            synchronized (C1GOY.class) {
                if (LIZ == null) {
                    LIZ = new C1GOY();
                }
            }
        }
        return LIZ;
    }
}
