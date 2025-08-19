package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC482450IpE implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ String b = "create_fans_group";
    public final /* synthetic */ String c;

    @Override // java.lang.Runnable
    public final void run() {
        C473260IaP c473260IaP = new C473260IaP("mp_auth_apply_pop_click", this.a, null, null);
        c473260IaP.LIZIZ(this.b, "auth_name");
        c473260IaP.LIZIZ(this.c, "click_icon_name");
        c473260IaP.LIZ();
    }

    public RunnableC482450IpE(BdpAppContext bdpAppContext, String str) {
        this.a = bdpAppContext;
        this.c = str;
    }
}
