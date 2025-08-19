package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oL6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473530oL6 {
    public final C1473520oL5 LIZ;
    public final InterfaceC1473630oLG LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final Map<Long, Long> LJFF;
    public final HandlerC1473570oLA LJI;

    public C1473530oL6(C1473520oL5 prefHelper, InterfaceC1473630oLG callback) {
        long jLIZLLL;
        long jLJFF;
        long jLIZ;
        Intrinsics.checkNotNullParameter(prefHelper, "prefHelper");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = prefHelper;
        this.LIZIZ = callback;
        C1473540oL7 c1473540oL7LIZIZ = C1473580oLB.LIZ.getValue().LIZIZ();
        if (c1473540oL7LIZIZ != null) {
            jLIZLLL = c1473540oL7LIZIZ.LIZLLL();
        } else {
            jLIZLLL = 1;
        }
        this.LIZJ = jLIZLLL;
        if (c1473540oL7LIZIZ != null) {
            jLJFF = c1473540oL7LIZIZ.LJFF();
        } else {
            jLJFF = 600;
        }
        long j = 1000;
        this.LIZLLL = jLJFF * j;
        if (c1473540oL7LIZIZ != null) {
            jLIZ = c1473540oL7LIZIZ.LIZ();
        } else {
            jLIZ = 10;
        }
        this.LJ = jLIZ * j;
        this.LJFF = new LinkedHashMap();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0oLA
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 1) {
                        this.r.LIZIZ.LIZJ("auto_show_explain_card");
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "HighIntentionFrequencyController_<init>_delayHandler");
        this.LJI = (HandlerC1473570oLA) transmitHandler;
    }
}
