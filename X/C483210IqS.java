package X;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0IqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483210IqS implements ProcessStatusListener {
    @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
    public final void onAlive(ProcessMonitor processMonitor) {
    }

    @Override // com.tt.miniapp.process.manager.base.ProcessStatusListener
    public final void onDied(final List<String> list, ProcessMonitor processMonitor) {
        if (list != null && list.size() > 0) {
            BdpPool.postMain(new Runnable() { // from class: X.0IqV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C486280IvP.LIZ((String) it.next());
                    }
                }
            });
        }
    }
}
