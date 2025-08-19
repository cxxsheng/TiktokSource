package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IZ1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IZ1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    @Override // java.lang.Runnable
    public final void run() {
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_apply", this.a, null, null);
        c473260IaPLIZ.LIZ.kv("mp_latest_version", this.b);
        c473260IaPLIZ.LIZ.kv("mp_current_version", this.c);
        c473260IaPLIZ.LIZ();
    }

    public C0IZ1(BdpAppContext bdpAppContext, String str, String str2) {
        this.a = bdpAppContext;
        this.b = str;
        this.c = str2;
    }
}
