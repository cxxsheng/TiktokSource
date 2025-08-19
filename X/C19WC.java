package X;

import Y.ACallableS415S0100000_28;
import Y.AContinuationS271S0000000_40;
import bolts.Task;

/* renamed from: X.19WC, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19WC {
    public static volatile C19WC LIZLLL;
    public String LIZ = "";
    public int LIZIZ = -1;
    public boolean LIZJ;

    public static C19WC LIZ() {
        if (LIZLLL == null) {
            synchronized (C19WC.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C19WC();
                }
            }
        }
        return LIZLLL;
    }

    public static void LIZIZ() {
        if (C19WB.LIZIZ == null) {
            synchronized (C19WB.class) {
                if (C19WB.LIZIZ == null) {
                    C19WB.LIZIZ = new C19WB();
                }
            }
        }
        C19WB c19wb = C19WB.LIZIZ;
        c19wb.getClass();
        C19WB.LIZJ = true;
        Task.callInBackground(new ACallableS415S0100000_28(c19wb, 14)).continueWith(new AContinuationS271S0000000_40(4));
    }
}
