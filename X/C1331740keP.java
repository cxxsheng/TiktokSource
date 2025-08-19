package X;

/* renamed from: X.0keP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331740keP implements InterfaceC1331790keU {
    public long LIZ;
    public int LIZIZ = 1;
    public final /* synthetic */ C1331960kel LIZJ;

    public final void LIZIZ() {
        String str;
        C1338580kpR.LJ().step("prop_page", "aweme_success");
        if (this.LIZIZ == 1) {
            str = "prop_aweme_list_refresh";
        } else {
            str = "prop_aweme_list_loadmore";
        }
        C1339010kq8.LJIILIIL(0, System.currentTimeMillis() - this.LIZ, str, this.LIZJ.Q, null);
        this.LIZJ.T = true;
    }

    public C1331740keP(C1331960kel c1331960kel) {
        this.LIZJ = c1331960kel;
    }

    public final void LIZ(Exception exc) {
        String str;
        if (this.LIZIZ == 1) {
            str = "prop_aweme_list_refresh";
        } else {
            str = "prop_aweme_list_loadmore";
        }
        C1339010kq8.LJIILIIL(1, System.currentTimeMillis() - this.LIZ, str, this.LIZJ.Q, exc.getMessage());
    }
}
