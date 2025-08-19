package X;

import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.13mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class RunnableC20154313mk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PowerFeedManager a;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.p) {
            Iterator it = ((ArrayList) this.a.p).iterator();
            while (it.hasNext()) {
                ((InterfaceC20154813mp) it.next()).LIZ(this.a.i);
            }
        }
    }

    public RunnableC20154313mk(PowerFeedManager powerFeedManager) {
        this.a = powerFeedManager;
    }
}
