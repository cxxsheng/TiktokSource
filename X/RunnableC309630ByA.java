package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ByA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class RunnableC309630ByA implements Runnable {
    public static final RunnableC309630ByA a = new RunnableC309630ByA();
    public static final List<InterfaceC309660ByD> b = new ArrayList();
    public static final TransmitHandler c;
    public static boolean d;
    public CallbackRunnable _d_p;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CountDownTimerManager_<clinit>_mHandler");
        c = transmitHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(b);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC309660ByD) it.next()).LIZJ();
        }
        if (((ArrayList) b).size() == 0) {
            QmiHandler.removeCallbacks2(c, this);
            d = false;
        }
        c.postDelayed(this, 1000L);
    }

    public static void LIZIZ(InterfaceC309660ByD timerCallback) {
        Intrinsics.checkNotNullParameter(timerCallback, "timerCallback");
        ArrayList arrayList = (ArrayList) b;
        if (arrayList.contains(timerCallback)) {
            arrayList.remove(timerCallback);
        }
    }

    public final void LIZ(InterfaceC309660ByD timerCallback) {
        Intrinsics.checkNotNullParameter(timerCallback, "timerCallback");
        ArrayList arrayList = (ArrayList) b;
        if (arrayList.contains(timerCallback)) {
            return;
        }
        arrayList.add(timerCallback);
        if (!d) {
            TransmitHandler transmitHandler = c;
            QmiHandler.removeCallbacks2(transmitHandler, this);
            transmitHandler.post(this);
            d = true;
        }
    }
}
