package X;

import android.content.Context;

/* renamed from: X.0iyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267280iyR {
    public static volatile C1267280iyR LIZIZ;
    public static InterfaceC1267330iyW LIZJ;
    public static Context LIZLLL;
    public static final C626402Pr<Object> LJ = new C626402Pr<>("init", new Class[]{Context.class});
    public static final C626402Pr<InterfaceC1267110iyA> LJFF = new C626402Pr<>("getInstance", new Class[0]);
    public static final C626402Pr<Void> LJI;
    public static final C626402Pr<Void> LJII;
    public final InterfaceC1267110iyA LIZ;

    public C1267280iyR() {
        InterfaceC1267330iyW interfaceC1267330iyW = LIZJ;
        if (interfaceC1267330iyW != null) {
            interfaceC1267330iyW.LIZ(new Exception());
        }
    }

    public static C1267280iyR LIZ() {
        Context context;
        if (LIZIZ == null && (context = LIZLLL) != null) {
            LIZIZ(context);
        }
        if (LIZIZ == null) {
            LIZIZ = new C1267280iyR();
        }
        return LIZIZ;
    }

    static {
        Class cls = Integer.TYPE;
        LJI = new C626402Pr<>("config", new Class[]{cls, cls, InterfaceC1267330iyW.class});
        LJII = new C626402Pr<>("start", new Class[0]);
    }

    public static void LIZIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (C1267280iyR.class) {
                if (LIZIZ == null) {
                    Context context2 = LIZLLL;
                    if (context2 != null) {
                        context = context2;
                    }
                    LIZIZ = new C1267280iyR(context);
                }
            }
        }
    }

    public C1267280iyR(Context context) {
        InterfaceC1267330iyW interfaceC1267330iyW;
        if (!C1267340iyX.LIZ) {
            synchronized (C1267340iyX.class) {
                C443860HLx.LJIIIIZZ(context);
                C1267340iyX.LIZ = true;
            }
        }
        LJ.LIZ(null, new Object[]{context});
        InterfaceC1267110iyA interfaceC1267110iyA = (InterfaceC1267110iyA) LJFF.LIZ(null, new Object[0]);
        this.LIZ = interfaceC1267110iyA;
        if (interfaceC1267110iyA == null && (interfaceC1267330iyW = LIZJ) != null) {
            interfaceC1267330iyW.LIZ(null);
        }
    }
}
