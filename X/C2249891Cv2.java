package X;

/* renamed from: X.1Cv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249891Cv2 implements InterfaceC2249871Cv0, InterfaceC2249881Cv1, InterfaceC2249861Cuz {
    public static final C2249891Cv2 a = new C2249891Cv2();
    public static boolean b;
    public static boolean c;
    public static boolean d;

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterForeground() {
    }

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterBackground() {
        c = d;
        d = false;
    }

    @Override // X.InterfaceC2249881Cv1
    public final void LIZIZ(C21337318Vk c21337318Vk) {
        if (c21337318Vk != null && c21337318Vk.LIZ) {
            c = false;
            d = true;
        }
    }

    @Override // X.InterfaceC2249871Cv0
    public final void LIZ(C21337418Vl c21337418Vl) {
        if (c21337418Vl != null && c21337418Vl.LIZ) {
            C02JK.LIZIZ("splash will show", new String[]{"a_log"});
            b = true;
        } else {
            if (!b) {
                return;
            }
            C02JK.LIZIZ("splash gone", new String[]{"a_log"});
            b = false;
        }
    }
}
