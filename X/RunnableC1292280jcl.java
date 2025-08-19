package X;

import com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0jcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1292280jcl implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NetworkPartnerGroup.PartnerInterceptor a;
    public final /* synthetic */ Throwable b;

    public RunnableC1292280jcl(NetworkPartnerGroup.PartnerInterceptor partnerInterceptor, Throwable th) {
        this.a = partnerInterceptor;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = ((ArrayList) this.a.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC1292290jcm) it.next()).onException(this.b);
        }
    }
}
