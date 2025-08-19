package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.TimerTask;

/* renamed from: X.0X5F, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X5F {
    public static final PthreadTimer LIZ = new PthreadTimer("ontextCleaner");
    public static C0X5E LIZIZ;
    public static long LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0X5E, java.util.TimerTask] */
    public static void LIZ(long j) {
        if (LIZJ != j) {
            LIZJ = j;
            C0X5E c0x5e = LIZIZ;
            if (c0x5e != null) {
                c0x5e.cancel();
            }
            ?? r3 = new TransmitTimerTask() { // from class: X.0X5E
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        C1250440iXH.LIZJ.LIZIZ();
                        WebViewPageContextProvider.INSTANCE.LIZIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            };
            LIZIZ = r3;
            PthreadTimer pthreadTimer = LIZ;
            if (pthreadTimer != 0) {
                pthreadTimer.schedule((TimerTask) r3, 0L, Math.max(j, ImSdkSlowDbOpCostLimitSettings.DEFAULT));
            }
        }
    }
}
