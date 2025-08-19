package X;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* renamed from: X.0Czg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC336050Czg implements Runnable {
    public CallbackRunnable _d_p;
    public volatile boolean a;
    public final /* synthetic */ long b;

    @Override // java.lang.Runnable
    public final void run() {
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        eCProcessMonitor.getClass();
        ECProcessMonitor.LJIIIIZZ("ec_product_detail", "ecSdkInit_BootFinish", jCurrentTimeMillis, null, null);
        if (!this.a) {
            this.a = true;
            ThreadUtilKt.LIZIZ(AFLambdaS303S0000000_7.get$arr$(136));
        }
    }

    public RunnableC336050Czg(long j) {
        this.b = j;
    }
}
