package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC482430IpC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ String b;

    @Override // java.lang.Runnable
    public final void run() {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_invite_page_click", this.a, null, null);
        c473260IaPLIZ.LIZ.kv("room_id", this.b);
        c473260IaPLIZ.LIZ();
    }

    public RunnableC482430IpC(BdpAppContext bdpAppContext, String str) {
        this.a = bdpAppContext;
        this.b = str;
    }
}
