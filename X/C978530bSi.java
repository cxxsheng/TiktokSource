package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978530bSi {
    public static final C978530bSi LIZ = new C978530bSi();
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainThreadHelper_<clinit>_mHandler");
        LIZIZ = transmitHandler;
    }

    public static void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        QmiHandler.removeCallbacks2(LIZIZ, runnable);
    }

    public static void LIZJ(final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZIZ.post(new Runnable() { // from class: X.0b6R
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0<Unit> function0 = action;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
    }

    public static void LIZIZ(Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LIZIZ.postDelayed(runnable, j);
    }
}
