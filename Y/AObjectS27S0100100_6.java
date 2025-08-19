package Y;

import X.C275340Ajx;
import X.C275350Ajy;
import Y.AObjectS27S0100100_6;
import android.os.Handler;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* loaded from: classes52.dex */
public class AObjectS27S0100100_6 implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(final AObjectS27S0100100_6 aObjectS27S0100100_6) {
        TransmitHandler transmitHandler = ((C275350Ajy) aObjectS27S0100100_6.l0).f1359t.x5;
        if (transmitHandler != null) {
            transmitHandler.post(new Runnable() { // from class: X.0Ak5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AObjectS27S0100100_6 aObjectS27S0100100_62 = this.a;
                    C271440Adf c271440Adf = ((C275350Ajy) aObjectS27S0100100_62.l0).f1359t;
                    long j = aObjectS27S0100100_62.j1;
                    c271440Adf.getClass();
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        iPerformanceManager.startMkStallMonitor(j);
                    }
                }
            });
            return null;
        }
        return null;
    }

    public static final Object invoke$1(final AObjectS27S0100100_6 aObjectS27S0100100_6) {
        Handler handler = ((C275340Ajx) aObjectS27S0100100_6.l0).d.LJIJI;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.0Ak7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AObjectS27S0100100_6 aObjectS27S0100100_62 = this.a;
                    C275340Ajx c275340Ajx = (C275340Ajx) aObjectS27S0100100_62.l0;
                    long j = aObjectS27S0100100_62.j1;
                    c275340Ajx.getClass();
                    IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                    if (iPerformanceManager != null) {
                        iPerformanceManager.startMkStallMonitor(j);
                    }
                }
            });
            return null;
        }
        return null;
    }

    public AObjectS27S0100100_6(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
