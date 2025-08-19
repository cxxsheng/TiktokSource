package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503630JiI {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtils2_<clinit>_mainHandler");
        LIZ = transmitHandler;
    }

    @JvmStatic
    public static final boolean LIZ() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZLLL(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            block.invoke();
        } else {
            LIZ.post(new Runnable() { // from class: X.0Jb4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }

    @JvmStatic
    public static final void LIZIZ(String taskName, final Function0<Unit> taskInBackGround) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(taskInBackGround, "taskInBackGround");
        if (LIZ()) {
            ImTask.callInBackground(taskName, new Callable() { // from class: X.01nY
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    taskInBackGround.invoke();
                    return Unit.INSTANCE;
                }
            });
        } else {
            taskInBackGround.invoke();
        }
    }

    public static void LIZJ(Object obj, long j, final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (j <= 0) {
            LIZ.post(new Runnable(block) { // from class: X.0JiJ
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(block, "function");
                    this.a = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        } else {
            LIZ.postDelayed(new Runnable(block) { // from class: X.0JiJ
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(block, "function");
                    this.a = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            }, j);
        }
    }
}
