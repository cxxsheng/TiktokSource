package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0wzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1806000wzL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC1805820wz3 a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1806200wzf interfaceC1806200wzf;
        AtomicBoolean atomicBoolean = this.a.LJIIIZ;
        if ((atomicBoolean == null || atomicBoolean.get()) && (interfaceC1806200wzf = this.a.LJIILIIL) != null) {
            interfaceC1806200wzf.LIZ();
            this.a.LJIILIIL = null;
            AppBrandLogger.d("ApiShareBaseCtrl", "upload img timeout, forward...");
        }
    }

    public RunnableC1806000wzL(AbstractC1805820wz3 abstractC1805820wz3) {
        this.a = abstractC1805820wz3;
    }
}
