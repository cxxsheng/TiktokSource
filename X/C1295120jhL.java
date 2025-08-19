package X;

/* renamed from: X.0jhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295120jhL implements C1G91 {
    public static volatile C1295120jhL a;

    @Override // X.C1G91
    public final void LJLI() {
        C14OE.a.init();
    }

    public final void delayInit() {
        C14OE.a.delayInit();
    }

    public static C1G91 LIZIZ() {
        if (a == null) {
            synchronized (C939470aRi.class) {
                if (a == null) {
                    a = new C1295120jhL();
                }
            }
        }
        return a;
    }
}
