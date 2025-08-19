package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0x0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1806930x0q implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC1806690x0S a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1807150x1C interfaceC1807150x1C;
        AtomicBoolean atomicBoolean = this.a.LJIIIZ;
        if ((atomicBoolean == null || atomicBoolean.get()) && (interfaceC1807150x1C = this.a.LJIILIIL) != null) {
            interfaceC1807150x1C.LIZ();
            this.a.LJIILIIL = null;
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("ApiShareBaseCtrl", "upload img timeout, forward...");
            }
        }
    }

    public RunnableC1806930x0q(AbstractC1806690x0S abstractC1806690x0S) {
        this.a = abstractC1806690x0S;
    }
}
