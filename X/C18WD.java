package X;

/* renamed from: X.18WD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WD {
    public static volatile C18WD LIZ;

    public static C18WD LIZ() {
        if (LIZ == null) {
            synchronized (C18WD.class) {
                if (LIZ == null) {
                    LIZ = new C18WD();
                }
            }
        }
        return LIZ;
    }
}
