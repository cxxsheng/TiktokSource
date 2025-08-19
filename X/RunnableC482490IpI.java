package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC482490IpI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ boolean b;

    @Override // java.lang.Runnable
    public final void run() {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_authority_setting", this.a, null, null);
        c473260IaPLIZ.LIZ.kv("screen_record", Integer.valueOf(this.b ? 1 : 0));
        c473260IaPLIZ.LIZ();
    }

    public RunnableC482490IpI(BdpAppContext bdpAppContext, boolean z) {
        this.a = bdpAppContext;
        this.b = z;
    }
}
