package X;

/* renamed from: X.0VYU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VYU {
    public static volatile C0VYU LIZ;

    public static C0VYU LIZ() {
        if (LIZ == null) {
            synchronized (C0VYU.class) {
                if (LIZ == null) {
                    LIZ = new C0VYU();
                }
            }
        }
        return LIZ;
    }
}
