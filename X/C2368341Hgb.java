package X;

/* renamed from: X.1Hgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368341Hgb {
    public static InterfaceC2368601Hh1 LIZ;
    public static C14TM LIZIZ;
    public static InterfaceC2368441Hgl LIZJ;
    public static InterfaceC19912612or LIZLLL;

    public static void LIZ(Exception exc, String str) {
        InterfaceC2368601Hh1 interfaceC2368601Hh1 = LIZ;
        if (interfaceC2368601Hh1 != null) {
            interfaceC2368601Hh1.onEvent(exc, str);
        }
        if (!C2368421Hgj.LIZ) {
        } else {
            throw new RuntimeException(str, exc);
        }
    }
}
