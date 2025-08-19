package X;

/* renamed from: X.17hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21143817hx {
    public static final C21143617hv LIZ;
    public static final C21143617hv LIZIZ;
    public static final C21143617hv LIZJ;
    public static final C21143617hv LIZLLL;
    public static final C21143617hv LJ;
    public static final C21143617hv LJFF;
    public static final C21143617hv LJI;
    public static final C21143617hv LJII;
    public static final C21143617hv LJIIIIZZ;
    public static final C21143617hv LJIIIZ;

    static {
        C1239450iFY c1239450iFY = new C1239450iFY("panelLaunch");
        LIZ = LIZ(c1239450iFY, "rechargePanelCreate");
        LIZIZ = LIZ(c1239450iFY, "rechargePanelShow");
        LIZJ = LIZ(c1239450iFY, "rechargePanelContentLoad");
        C1239450iFY c1239450iFY2 = new C1239450iFY("order");
        LIZLLL = LIZ(c1239450iFY2, "rechargeOrderCreate");
        LJ = LIZ(c1239450iFY2, "rechargeOrderSucceed");
        LJFF = LIZ(c1239450iFY2, "rechargeOrderFail");
        LJI = LIZ(c1239450iFY2, "rechargeOrderCancel");
        C1239450iFY c1239450iFY3 = new C1239450iFY("userInteraction");
        LJII = LIZ(c1239450iFY3, "clickRechargeButton");
        LJIIIIZZ = LIZ(c1239450iFY3, "clickCustomRecharge");
        LJIIIZ = LIZ(new C1239450iFY("cashier"), "cashierShow");
    }

    public static C21143617hv LIZ(C1239450iFY c1239450iFY, String str) {
        return new C21143617hv(c1239450iFY.LIZ, str);
    }
}
