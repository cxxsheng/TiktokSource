package X;

import Y.ARunnableS359S0100000_23;
import com.bytedance.common.jato.view.ViewLeakChecker;
import com.ss.android.ugc.aweme.ab.ViewLeakReporterAB;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0bDM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969010bDM implements InterfaceC1262360iqV {
    public final int LIZ = ((C963130b3s) ViewLeakReporterAB.LIZIZ.getValue()).LIZLLL();
    public final ViewLeakChecker LIZIZ = new ViewLeakChecker();
    public long LIZJ = 0;

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ boolean LIZ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ boolean LIZIZ(String str) {
        return false;
    }

    @Override // X.InterfaceC1262360iqV
    public final int getPriority() {
        return 50;
    }

    @Override // X.InterfaceC1262360iqV
    public final void report() {
    }

    @Override // X.InterfaceC1262360iqV
    public final void start(String str) {
    }

    @Override // X.InterfaceC1262360iqV
    public final C969020bDN LIZJ() {
        return C969020bDN.LIZLLL;
    }

    @Override // X.InterfaceC1262360iqV
    public final IMemoryMonitor.Type getType() {
        return IMemoryMonitor.Type.ViewLeakChecker;
    }

    @Override // X.InterfaceC1262360iqV
    public final void stop() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LIZJ > this.LIZ) {
            long jLIZ = ((C963130b3s) ViewLeakReporterAB.LIZIZ.getValue()).LIZ();
            this.LIZJ = jCurrentTimeMillis + jLIZ;
            ThreadPoolHelper.getScheduledExecutor().schedule(new ARunnableS359S0100000_23(this, 4), jLIZ, TimeUnit.MILLISECONDS);
        }
    }

    @Override // X.InterfaceC1262360iqV
    public final boolean isEnable(String str) {
        if (System.currentTimeMillis() - this.LIZJ > this.LIZ) {
            return true;
        }
        return false;
    }
}
