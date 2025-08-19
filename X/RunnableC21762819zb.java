package X;

import com.bytedance.bdlocation.service.BDLocationExtraDataServer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.19zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21762819zb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C21761319zM a;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<BDLocationExtraDataServer> it = this.a.LJIIJ.iterator();
        while (it.hasNext()) {
            BDLocationExtraDataServer next = it.next();
            if (next != null) {
                next.stopCollectExtraData();
            }
        }
        this.a.LJIIJ.clear();
    }

    public RunnableC21762819zb(C21761319zM c21761319zM) {
        this.a = c21761319zM;
    }
}
