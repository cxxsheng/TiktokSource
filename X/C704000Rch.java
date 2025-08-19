package X;

import Y.ARunnableS153S0200000_16;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Rch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704000Rch {
    public volatile boolean LIZ;
    public volatile int LIZIZ;
    public final ConcurrentLinkedQueue<Function0<Unit>> LIZJ = new ConcurrentLinkedQueue<>();
    public final TransmitHandler LIZLLL;

    public C704000Rch() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DelayCloseCameraManger_<init>_mHandler");
        this.LIZLLL = transmitHandler;
    }

    public final void LIZIZ() {
        this.LIZ = false;
        while (this.LIZJ.peek() != null) {
            Function0<Unit> function0Poll = this.LIZJ.poll();
            if (function0Poll != null) {
                function0Poll.invoke();
            }
        }
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
    }

    public final void LIZ(Function0<Unit> function0) {
        if (this.LIZ && this.LIZIZ > 0) {
            this.LIZJ.offer(function0);
            this.LIZLLL.postDelayed(new ARunnableS153S0200000_16(this, function0, 5), this.LIZIZ);
        } else {
            function0.invoke();
        }
    }
}
