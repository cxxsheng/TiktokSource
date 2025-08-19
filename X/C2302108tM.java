package X;

/* renamed from: X.08tM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2302108tM {
    public static void LIZ(InterfaceC2302008tL interfaceC2302008tL) {
        InterfaceC2302308tO proxy = interfaceC2302008tL.getProxy();
        if (proxy != null) {
            proxy.onHide();
        }
    }

    public static void LIZIZ(InterfaceC2302008tL interfaceC2302008tL) {
        C2302208tN<?> fragment = interfaceC2302008tL.getFragment();
        if (fragment != null) {
            fragment.uV();
        }
        InterfaceC2302308tO proxy = interfaceC2302008tL.getProxy();
        if (proxy != null) {
            proxy.onHide();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [P extends X.08tO, X.08tO] */
    public static void LIZJ(InterfaceC2302008tL interfaceC2302008tL) {
        ?? proxy = interfaceC2302008tL.getProxy();
        if (proxy != 0) {
            C2302208tN<?> fragment = interfaceC2302008tL.getFragment();
            if ((fragment instanceof C2302208tN) && fragment != null) {
                fragment.c = proxy;
            }
        }
        InterfaceC2302308tO proxy2 = interfaceC2302008tL.getProxy();
        if (proxy2 != null) {
            proxy2.onShow();
        }
        C2302208tN<?> fragment2 = interfaceC2302008tL.getFragment();
        if (fragment2 != null) {
            fragment2.onPanelShow();
        }
    }
}
