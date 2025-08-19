package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0izE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267770izE {
    public static volatile C1267770izE LJ;
    public final HandlerC1267760izD LIZ;
    public volatile boolean LIZIZ;
    public long LIZJ = 120000;
    public int LIZLLL = 10;

    public C1267770izE() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0izD
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                if (message.what == 1) {
                    int i = message.arg1;
                    C936300aMb c936300aMbLIZ = C1267750izC.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("timer_");
                    int i2 = i + 1;
                    sb.append((i2 * this.r.LIZJ) / 1000);
                    sb.append("_s");
                    String strRelease = StringBuilderCache.release(sb);
                    C936300aMb c936300aMb = (C936300aMb) message.obj;
                    C936300aMb c936300aMb2 = new C936300aMb();
                    c936300aMb2.LIZ = c936300aMbLIZ.LIZ;
                    c936300aMb2.LIZIZ = c936300aMbLIZ.LIZIZ;
                    c936300aMb2.LIZJ = c936300aMbLIZ.LIZJ;
                    c936300aMb2.LIZLLL = c936300aMbLIZ.LIZLLL;
                    C1267750izC.LIZIZ("gc_info_timer_v1", "timer", strRelease, -1.0d, c936300aMb, c936300aMb2);
                    C1267770izE c1267770izE = this.r;
                    if (c1267770izE.LIZIZ) {
                        if (i2 >= c1267770izE.LIZLLL) {
                            c1267770izE.LIZIZ = false;
                        } else {
                            c1267770izE.LIZ.sendMessageDelayed(c1267770izE.LIZ.obtainMessage(1, i2, 0, c936300aMbLIZ), c1267770izE.LIZJ);
                        }
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "GcTimerTracer_<init>_mHandler");
        this.LIZ = (HandlerC1267760izD) transmitHandler;
    }
}
