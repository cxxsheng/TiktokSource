package anet.channel;

import android.content.Intent;
import anet.channel.util.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Intent a;
    public final /* synthetic */ AccsSessionManager b;

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = AccsSessionManager.c.iterator();
        while (it.hasNext()) {
            try {
                ((ISessionListener) it.next()).onConnectionChanged(this.a);
            } catch (Exception e) {
                ALog.e("awcn.AccsSessionManager", "notifyListener exception.", null, e, new Object[0]);
            }
        }
    }

    public a(AccsSessionManager accsSessionManager, Intent intent) {
        this.b = accsSessionManager;
        this.a = intent;
    }
}
