package X;

/* renamed from: X.19EK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19EK {
    public static C19EJ LIZ;

    public static C19EJ LIZ() {
        C19EJ c19ej;
        synchronized (C19EK.class) {
            c19ej = LIZ;
            if (c19ej != null) {
                LIZ = null;
            } else {
                c19ej = null;
            }
        }
        if (c19ej == null) {
            return new C19EJ();
        }
        c19ej.LIZ = null;
        c19ej.LIZIZ = null;
        c19ej.LIZJ = null;
        c19ej.LIZLLL = null;
        c19ej.LJI = null;
        c19ej.LJ.LIZ = null;
        return c19ej;
    }
}
