package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Uhl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783580Uhl {
    public static final C783580Uhl LIZ = new C783580Uhl();
    public static boolean LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StartUpApiWhiteListHelper_<clinit>_handler");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0Uhm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C783580Uhl.LIZ.getClass();
                C783580Uhl.LIZIZ = true;
            }
        }, 5000L);
    }
}
