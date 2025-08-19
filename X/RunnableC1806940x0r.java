package X;

import com.bytedance.bdp.app.miniapp.se.share.ApiShareBaseCtrl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0x0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1806940x0r implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ApiShareBaseCtrl a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1807140x1B interfaceC1807140x1B;
        AtomicBoolean atomicBoolean = this.a.LJIIIZ;
        if ((atomicBoolean == null || atomicBoolean.get()) && (interfaceC1807140x1B = this.a.LJIILIIL) != null) {
            interfaceC1807140x1B.LIZ();
            this.a.LJIILIIL = null;
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("ApiShareBaseCtrl", "upload img timeout, forward...");
            }
        }
    }

    public RunnableC1806940x0r(ApiShareBaseCtrl apiShareBaseCtrl) {
        this.a = apiShareBaseCtrl;
    }
}
