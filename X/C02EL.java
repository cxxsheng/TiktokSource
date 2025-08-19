package X;

/* renamed from: X.02EL, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C02EL {
    public static final Object LIZ = new Object();
    public static volatile C02EL LIZIZ;

    public abstract void LIZ();

    public abstract boolean LIZIZ(String str, boolean z, boolean z2);

    public abstract Object LIZJ(String str, Object obj, boolean z, Class cls, boolean z2, boolean z3, Object obj2);

    public abstract double LIZLLL(String str, double d, boolean z);

    public abstract float LJ(String str, float f, boolean z);

    public abstract int LJI(String str, int i, boolean z);

    public abstract long LJII(String str, long j, boolean z);

    public abstract Object LJIIIIZZ(Class cls, Object obj, String str, boolean z, boolean z2);

    public abstract C610302Jm LJIIIZ();

    public abstract C02EK LJIIJ();

    public abstract String[] LJIIJJI(String str, boolean z);

    public abstract String LJIIL(String str, String str2, boolean z);

    public abstract Object LJIILIIL(String str, boolean z, boolean z2, Class cls);

    public abstract void LJIILJJIL(C02EK c02ek, InterfaceC610202Jl interfaceC610202Jl);

    public abstract boolean LJIILL(String str);

    public abstract void LJIILLIIL();

    public abstract void LJIIZILJ(Object obj, String str, boolean z);

    public abstract void LJIJ(String str);

    public static C02EL LJFF() {
        if (LIZIZ == null) {
            synchronized (C02EL.class) {
                if (LIZIZ == null) {
                    if (C02F1.LIZ()) {
                        LIZIZ = new C02JV();
                    } else {
                        LIZIZ = new C02JW();
                    }
                }
            }
        }
        return LIZIZ;
    }
}
