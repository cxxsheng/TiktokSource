package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438730H2e {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainThreadHandler_<clinit>_handler");
        LIZ = transmitHandler;
    }

    public static void LIZ(final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            action.invoke();
        } else {
            LIZ.post(new Runnable() { // from class: X.0H2f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    action.invoke();
                }
            });
        }
    }
}
