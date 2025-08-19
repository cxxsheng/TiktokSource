package X;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC483090IqG implements Runnable {
    public static final RunnableC483090IqG a = new RunnableC483090IqG();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        BdpAppEvent bdpAppEventPoll;
        while (BlockALog.LJIILJJIL <= SystemClock.elapsedRealtime() && (bdpAppEventPoll = BlockALog.LJIILIIL.poll()) != null) {
            bdpAppEventPoll.flush();
        }
    }
}
