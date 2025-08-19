package X;

import Y.ARunnableS155S0000000_27;
import Y.ARunnableS41S1000000_27;
import com.ss.android.ugc.aweme.experiment.JavaAllocMonitorAB;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0ipn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1261920ipn implements InterfaceC1262360iqV {
    public final C1262160iqB LIZ = LIZLLL();

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ boolean LIZ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ boolean LIZIZ(String str) {
        return false;
    }

    @Override // X.InterfaceC1262360iqV
    public final /* synthetic */ int getPriority() {
        return 0;
    }

    @Override // X.InterfaceC1262360iqV
    public IMemoryMonitor.Type getType() {
        return IMemoryMonitor.Type.JavaAlloc;
    }

    @Override // X.InterfaceC1262360iqV
    public C969020bDN LIZJ() {
        return JavaAllocMonitorAB.LIZ().LIZ();
    }

    @Override // X.InterfaceC1262360iqV
    public void report() {
        ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS155S0000000_27(47));
    }

    @Override // X.InterfaceC1262360iqV
    public void stop() {
        ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS155S0000000_27(48));
        C1261950ipq.LIZ = "alloc";
    }

    public C1262160iqB LIZLLL() {
        return new C1262160iqB(true, JavaAllocMonitorAB.LIZ().LIZIZ(), JavaAllocMonitorAB.LIZ().LIZJ(), JavaAllocMonitorAB.LIZ().LJII(), JavaAllocMonitorAB.LIZ().LJIIIIZZ());
    }

    @Override // X.InterfaceC1262360iqV
    public final void start(String str) {
        C1261960ipr.LIZ.LIZIZ = this.LIZ;
        ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS41S1000000_27(str, 2));
    }

    @Override // X.InterfaceC1262360iqV
    public boolean isEnable(String str) {
        if (!((Boolean) JavaAllocMonitorAB.LIZJ.getValue()).booleanValue() || RangesKt___RangesKt.random(new IntRange(0, 10000), Random.Default) >= JavaAllocMonitorAB.LIZ().LJI()) {
            return false;
        }
        return true;
    }
}
