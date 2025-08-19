package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0MAT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MAT<T> implements Consumer {
    public static final C0MAT<T> a = new C0MAT<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        if (CukaieManifest.LIZJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }
}
