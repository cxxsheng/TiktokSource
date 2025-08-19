package X;

/* renamed from: X.1HtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376241HtL {
    public static final C2376301HtR LIZLLL = new ThreadLocal<C2376241HtL>() { // from class: X.1HtR
        @Override // java.lang.ThreadLocal
        public final C2376241HtL initialValue() {
            return new C2376241HtL();
        }
    };
    public static final C2376331HtU LJ = new Object() { // from class: X.1HtU
        public final String toString() {
            return "FRAME_CALLBACK_TOKEN";
        }
    };
    public C2376291HtQ LIZ;
    public long LIZJ = Long.MIN_VALUE;
    public final C2376311HtS[] LIZIZ = new C2376311HtS[3];

    public C2376241HtL() {
        int i = 0;
        do {
            this.LIZIZ[i] = new C2376311HtS(this);
            i++;
        } while (i <= 2);
    }

    public final void LIZ(long j) {
        C2376291HtQ c2376291HtQ;
        this.LIZJ = j;
        long j2 = j / 1000000;
        C2376311HtS c2376311HtS = this.LIZIZ[2];
        C2376291HtQ c2376291HtQ2 = c2376311HtS.LIZ;
        if (c2376291HtQ2 != null) {
            C2376291HtQ c2376291HtQ3 = c2376291HtQ2.LIZ;
            C2376291HtQ c2376291HtQ4 = c2376291HtQ2;
            while (true) {
                if (c2376291HtQ3 == null) {
                    break;
                }
                if (c2376291HtQ3.LIZIZ > j2) {
                    c2376291HtQ4.LIZ = null;
                    break;
                } else {
                    c2376291HtQ4 = c2376291HtQ3;
                    c2376291HtQ3 = c2376291HtQ3.LIZ;
                }
            }
            c2376311HtS.LIZ = c2376291HtQ3;
            C2376291HtQ c2376291HtQ5 = c2376291HtQ2;
            do {
                try {
                    if (c2376291HtQ5.LIZLLL == LJ) {
                        ((InterfaceC2376321HtT) c2376291HtQ5.LIZJ).doFrame();
                    } else {
                        ((Runnable) c2376291HtQ5.LIZJ).run();
                    }
                    c2376291HtQ5 = c2376291HtQ5.LIZ;
                } finally {
                    while (true) {
                        c2376291HtQ = c2376291HtQ2.LIZ;
                        c2376291HtQ2.LIZJ = null;
                        c2376291HtQ2.LIZLLL = null;
                        c2376291HtQ2.LIZ = this.LIZ;
                        this.LIZ = c2376291HtQ2;
                        if (c2376291HtQ != null) {
                            c2376291HtQ2 = c2376291HtQ;
                        }
                    }
                }
            } while (c2376291HtQ5 != null);
            while (true) {
                if (c2376291HtQ == null) {
                    return;
                }
            }
        }
    }
}
