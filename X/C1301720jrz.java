package X;

import android.os.AsyncTask;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jrz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301720jrz {
    public static final ExecutorService LIZ;

    static {
        Executor executorDelegateExecutor = AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR);
        Intrinsics.checkNotNull(executorDelegateExecutor, "null cannot be cast to non-null type java.util.concurrent.ExecutorService");
        LIZ = (ExecutorService) executorDelegateExecutor;
    }

    @JvmStatic
    public static final void LIZIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ(new Runnable() { // from class: X.0Jbf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                action.invoke();
            }
        });
    }

    @JvmStatic
    public static final void LIZJ(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ.execute(action);
    }

    @JvmStatic
    public static final void LIZLLL(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ.execute(new Runnable(action) { // from class: X.0js0
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(action, "function");
                this.a = action;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }

    @JvmStatic
    public static final void LIZ(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Worker_postMain");
        transmitHandler.post(action);
    }
}
