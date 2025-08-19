package X;

import java.util.Map;

/* renamed from: X.0qMI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551150qMI {
    public static InterfaceC19828512bI LIZ;
    public static InterfaceC280720Asd LIZIZ;
    public static C1095400eVD LIZJ;
    public static final C1551260qMT LIZLLL = new C1551260qMT();

    public static InterfaceC19828512bI LIZ() {
        InterfaceC19828512bI interfaceC19828512bI;
        synchronized (C1551150qMI.class) {
            interfaceC19828512bI = LIZ;
        }
        return interfaceC19828512bI;
    }

    public static void LIZJ(InterfaceC280720Asd interfaceC280720Asd) {
        synchronized (C1551150qMI.class) {
            LIZIZ = interfaceC280720Asd;
        }
    }

    public static void LIZLLL(InterfaceC19828512bI interfaceC19828512bI) {
        synchronized (C1551150qMI.class) {
            LIZ = interfaceC19828512bI;
        }
    }

    public static void LIZIZ(String str, Map<String, String> map) {
        synchronized (C1551150qMI.class) {
            InterfaceC280720Asd interfaceC280720Asd = LIZIZ;
            if (interfaceC280720Asd == null) {
                return;
            }
            interfaceC280720Asd.LIZ(str, map);
        }
    }
}
