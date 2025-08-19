package X;

/* renamed from: X.0Hmd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455360Hmd {
    public static boolean LIZ = true;
    public static boolean LIZIZ = true;
    public static boolean LIZJ = true;

    public static boolean LIZ() {
        boolean zIsTeenMode;
        boolean z;
        InterfaceC455380Hmf interfaceC455380Hmf = (InterfaceC455380Hmf) C455610Hn2.LIZ(InterfaceC455380Hmf.class);
        if (interfaceC455380Hmf != null) {
            zIsTeenMode = interfaceC455380Hmf.isTeenMode();
        } else {
            zIsTeenMode = false;
        }
        if (zIsTeenMode) {
            z = LIZIZ;
        } else {
            InterfaceC455380Hmf interfaceC455380Hmf2 = (InterfaceC455380Hmf) C455610Hn2.LIZ(InterfaceC455380Hmf.class);
            if (interfaceC455380Hmf2 == null || !interfaceC455380Hmf2.isBasicMode()) {
                return true;
            }
            z = LIZJ;
        }
        return !z;
    }

    public static boolean LIZIZ() {
        boolean zIsTeenMode;
        boolean z;
        if (LIZ && C455370Hme.LIZ()) {
            return false;
        }
        InterfaceC455380Hmf interfaceC455380Hmf = (InterfaceC455380Hmf) C455610Hn2.LIZ(InterfaceC455380Hmf.class);
        if (interfaceC455380Hmf != null) {
            zIsTeenMode = interfaceC455380Hmf.isTeenMode();
        } else {
            zIsTeenMode = false;
        }
        if (zIsTeenMode) {
            z = LIZIZ;
        } else {
            InterfaceC455380Hmf interfaceC455380Hmf2 = (InterfaceC455380Hmf) C455610Hn2.LIZ(InterfaceC455380Hmf.class);
            if (interfaceC455380Hmf2 == null || !interfaceC455380Hmf2.isBasicMode()) {
                return true;
            }
            z = LIZJ;
        }
        return !z;
    }
}
