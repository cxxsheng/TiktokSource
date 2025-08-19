package X;

import com.GlobalProxyLancet;
import com.bytedance.android.shopping.mall.widget.ECTouchEventDetector;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0N9L, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N9L implements Runnable {
    public CallbackRunnable _d_p;
    public final TransmitHandler a;
    public final /* synthetic */ ECTouchEventDetector b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZIZ();
    }

    public C0N9L(ECTouchEventDetector eCTouchEventDetector) {
        this.b = eCTouchEventDetector;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECTouchEventDetector$LongClickRunnable_<init>_handler");
        this.a = transmitHandler;
    }
}
