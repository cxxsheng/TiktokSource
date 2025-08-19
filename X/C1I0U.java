package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.radar.SimRadar;

/* renamed from: X.1I0U, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I0U implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1I0V a;

    public C1I0U(C1I0V c1i0v) {
        this.a = c1i0v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1I0V c1i0v = this.a;
        if (c1i0v.e) {
            c1i0v.e = false;
            QmiHandler.removeCallbacksAndMessages2(c1i0v.g, null);
            QmiHandler.removeCallbacksAndMessages2(this.a.h, null);
            C1I0V c1i0v2 = this.a;
            c1i0v2.f = -1L;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Thread(");
            sb.append(this.a.a.getName());
            sb.append("#{");
            sb.append(this.a.a.getThreadId());
            sb.append("}) stopBlockTest -> isBlocking = ");
            sb.append(this.a.d);
            sb.append('.');
            SimRadar.keyScan(c1i0v2, StringBuilderCache.release(sb), new Object[0]);
        }
    }
}
