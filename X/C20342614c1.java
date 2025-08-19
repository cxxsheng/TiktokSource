package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.14c1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20342614c1 {
    public static final ThreadLocal<Boolean> LIZ = new ThreadLocal<>();

    public static void LIZ() {
        boolean z;
        ThreadLocal<Boolean> threadLocal = LIZ;
        Boolean bool = threadLocal.get();
        if (bool == Boolean.TRUE) {
            return;
        }
        if (bool == null) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper == Looper.myLooper() && ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) == ThreadMethodProxy.currentThread()) {
                z = true;
            } else {
                z = false;
            }
            threadLocal.set(Boolean.valueOf(z));
            if (z) {
                return;
            }
        }
        C1984507jE.LIZ(new Runnable() { // from class: X.14c2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                throw new IllegalStateException("This method must call on main thread");
            }
        });
    }
}
