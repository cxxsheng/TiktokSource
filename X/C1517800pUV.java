package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.depend.IThreadPoolExecutorDepend;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pUV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517800pUV {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadExtentionsKt_<clinit>_uiHandler");
        LIZ = transmitHandler;
    }

    public static final void LIZ(Function0<Unit> action) {
        ExecutorService iOThreadExecutor;
        Intrinsics.checkNotNullParameter(action, "action");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if (Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper))) {
            RunnableC2011007nV runnableC2011007nV = new RunnableC2011007nV(action);
            IThreadPoolExecutorDepend iThreadPoolExecutorDepend = C1544500qBZ.LJFF;
            if (iThreadPoolExecutorDepend != null && (iOThreadExecutor = iThreadPoolExecutorDepend.getIOThreadExecutor()) != null) {
                iOThreadExecutor.submit(runnableC2011007nV);
                return;
            }
            return;
        }
        action.invoke();
    }

    public static final void LIZIZ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if (Intrinsics.areEqual(threadCurrentThread, ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper))) {
            action.invoke();
        } else {
            LIZ.post(new RunnableC2011007nV(action));
        }
    }
}
