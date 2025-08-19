package X;

/* renamed from: X.0VYH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VYH {
    public static volatile C0VYH LIZIZ;
    public final C0VYE LIZ = new C0VSM<InterfaceC803320VWl>() { // from class: X.0VYE
        @Override // X.C0VSM
        public final InterfaceC803320VWl LIZIZ() {
            return C803310VWk.LIZ();
        }
    };

    public static C0VYH LIZ() {
        if (LIZIZ == null) {
            synchronized (C0VYH.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0VYH();
                }
            }
        }
        return LIZIZ;
    }
}
