package X;

/* renamed from: X.1Cux, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249841Cux implements InterfaceC2249861Cuz {
    public static final C2249841Cux a = new C2249841Cux();
    public static boolean b;
    public static boolean c;

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterForeground() {
        b = true;
    }

    @Override // X.InterfaceC2249861Cuz
    public final void onAppEnterBackground() {
        C02JK.LIZIZ("app enter background in back switch manager", new String[]{"a_log"});
        b = false;
        c = true;
    }
}
