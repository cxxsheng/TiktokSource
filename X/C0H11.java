package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import java.util.Set;

/* renamed from: X.0H11, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H11 implements C0H1D<C434850Gue> {
    public final /* synthetic */ C0H10 LIZ;
    public final /* synthetic */ DnsOptimizer LIZIZ;

    @Override // X.C0H1D
    public final void call(C434850Gue c434850Gue) {
        C434850Gue c434850Gue2 = c434850Gue;
        if (c434850Gue2 == null) {
            c434850Gue2 = new C434850Gue(this.LIZ.LIZ, null);
        }
        C0H10 c0h10 = this.LIZ;
        c0h10.LJ.lock();
        c0h10.LIZLLL = c434850Gue2;
        c0h10.LJ.unlock();
        c0h10.LIZ();
        DnsOptimizer dnsOptimizer = this.LIZIZ;
        int i = dnsOptimizer.mResolveCount + 1;
        dnsOptimizer.mResolveCount = i;
        Set<String> set = dnsOptimizer.mHosts;
        if (set != null && i == set.size()) {
            this.LIZIZ.submit(new C0H1I(), new C0H1D<C0H12>() { // from class: X.0H14
                @Override // X.C0H1D
                public final void call(C0H12 c0h12) {
                    this.LIZ.LIZIZ.updateDnsResult(c0h12);
                    QmiHandler.removeMessages2(this.LIZ.LIZIZ.uiHandler, 1024);
                    DnsOptimizer dnsOptimizer2 = this.LIZ.LIZIZ;
                    dnsOptimizer2.uiHandler.sendEmptyMessageDelayed(1024, dnsOptimizer2.mTTLMs);
                }
            });
        }
        DnsOptimizer dnsOptimizer2 = this.LIZIZ;
        if (dnsOptimizer2.mEnablePing) {
            dnsOptimizer2.ping(this.LIZ);
        }
    }

    public C0H11(DnsOptimizer dnsOptimizer, C0H10 c0h10) {
        this.LIZIZ = dnsOptimizer;
        this.LIZ = c0h10;
    }
}
