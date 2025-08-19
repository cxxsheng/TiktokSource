package X;

/* renamed from: X.11fb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19600411fb {
    public static volatile int LIZ;

    public static void LIZ() {
        LIZ++;
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.onDialogVisibilityChange(true);
        }
    }

    public static void LIZIZ() {
        LIZ--;
        if (LIZ < 0) {
            LIZ = 0;
        }
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.onDialogVisibilityChange(false);
        }
    }
}
