package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;

/* renamed from: X.0x4F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final /* synthetic */ class RunnableC1809040x4F implements Runnable {
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ RunnableC1809040x4F(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        this.a = bdpAppContext;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BdpAppContext bdpAppContext = this.a;
        String str = this.b;
        String str2 = this.c;
        String str3 = this.d;
        C473260IaP c473260IaP = new C473260IaP("mp_game_ranklist_click", bdpAppContext, null, null);
        c473260IaP.LIZIZ(str, "tab_type");
        c473260IaP.LIZIZ(str2, "state_type");
        c473260IaP.LIZIZ(str3, "click_btn_type");
        c473260IaP.LIZ();
    }
}
