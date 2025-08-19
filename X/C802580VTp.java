package X;

/* renamed from: X.0VTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802580VTp {
    public static volatile C802580VTp LIZIZ;
    public final C802570VTo LIZ = new C0VSM<InterfaceC802560VTn>() { // from class: X.0VTo
        @Override // X.C0VSM
        public final InterfaceC802560VTn LIZIZ() {
            return C802550VTm.LIZ();
        }
    };

    public static C802580VTp LIZ() {
        if (LIZIZ == null) {
            synchronized (C802580VTp.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C802580VTp();
                }
            }
        }
        return LIZIZ;
    }
}
