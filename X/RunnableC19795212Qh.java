package X;

import com.bytedance.scx.constants.SCXError;
import com.bytedance.scx.core.ISCXGameProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class RunnableC19795212Qh implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ISCXGameProxy a;
    public final /* synthetic */ SCXError b;

    public RunnableC19795212Qh(ISCXGameProxy iSCXGameProxy, SCXError sCXError) {
        this.a = iSCXGameProxy;
        this.b = sCXError;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC19795812Qn interfaceC19795812Qn = this.a.LIZJ;
        if (interfaceC19795812Qn != null) {
            interfaceC19795812Qn.LIZIZ(this.b);
        }
    }
}
