package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jeu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501530Jeu {
    public static final TransmitHandler LIZ;

    public static boolean LIZ() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils_<clinit>_handle");
        LIZ = transmitHandler;
    }

    public static void LIZIZ(final Function0 method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (LIZ()) {
            method.invoke();
        } else {
            LIZ.post(new Runnable() { // from class: X.0JZs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    method.invoke();
                }
            });
        }
    }

    public static void LIZJ(long j, final Function0 method) {
        Intrinsics.checkNotNullParameter(method, "method");
        LIZ.postDelayed(new Runnable() { // from class: X.0JZt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                method.invoke();
            }
        }, j);
    }
}
