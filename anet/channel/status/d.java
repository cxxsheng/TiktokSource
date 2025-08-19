package anet.channel.status;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class d implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NetworkStatusMonitor$2 a;

    @Override // java.lang.Runnable
    public void run() {
        b.d();
    }

    public d(NetworkStatusMonitor$2 networkStatusMonitor$2) {
        this.a = networkStatusMonitor$2;
    }
}
