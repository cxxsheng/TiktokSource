package X;

/* renamed from: X.19iK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21655719iK {
    public static volatile InterfaceC21656119iO LIZ;

    public static boolean LJ() {
        if (LIZ != null) {
            return true;
        }
        return false;
    }

    public static void LIZJ(String str) {
        LIZLLL(str);
    }

    public static void LIZ(String str) {
        InterfaceC21656119iO interfaceC21656119iO = LIZ;
        if (interfaceC21656119iO != null) {
            interfaceC21656119iO.d(str);
        }
    }

    public static void LIZLLL(String str) {
        InterfaceC21656119iO interfaceC21656119iO = LIZ;
        if (interfaceC21656119iO != null) {
            interfaceC21656119iO.i(str);
        }
    }

    public static void LIZIZ(String str, Throwable th) {
        InterfaceC21656119iO interfaceC21656119iO = LIZ;
        if (interfaceC21656119iO != null) {
            interfaceC21656119iO.e(str, th);
        }
    }
}
