package X;

/* renamed from: X.0Hsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459250Hsu {
    public static volatile C459250Hsu LIZ;

    public static C459250Hsu LIZ() {
        if (LIZ == null) {
            synchronized (C459250Hsu.class) {
                if (LIZ == null) {
                    LIZ = new C459250Hsu();
                }
            }
        }
        return LIZ;
    }
}
