package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC482470IpG implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    @Override // java.lang.Runnable
    public final void run() {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_share_click", this.a, null, null);
        c473260IaPLIZ.LIZ.kv("position", this.b);
        c473260IaPLIZ.LIZ.kv("content_type", this.c);
        c473260IaPLIZ.LIZ.kv("share_id", this.d);
        c473260IaPLIZ.LIZ();
    }

    public RunnableC482470IpG(BdpAppContext bdpAppContext, String str, String str2, String str3) {
        this.a = bdpAppContext;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }
}
