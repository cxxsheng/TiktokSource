package X;

/* renamed from: X.172v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210082172v {
    public static final /* synthetic */ int LIZIZ = 0;
    public final InterfaceC20901816k1 LIZ;

    public final boolean LIZ() {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20902916kC c20902916kCN;
        if (!AnonymousClass1701.LIZ.LIZLLL().getEnable() || (interfaceC20901816k1 = this.LIZ) == null || (c20902916kCN = interfaceC20901816k1.n()) == null || !c20902916kCN.LIZLLL()) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        if (LIZ() && AnonymousClass1701.LIZ.LIZLLL().getEnableRecOpt()) {
            return true;
        }
        return false;
    }

    public C210082172v(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }
}
