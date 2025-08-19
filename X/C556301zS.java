package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.Executor;

/* renamed from: X.01zS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C556301zS {
    public static volatile C556301zS LIZLLL;
    public final Executor LIZ;
    public final Executor LIZIZ;
    public final Executor LIZJ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.01zR] */
    public static C556301zS LIZ() {
        if (LIZLLL == null) {
            synchronized (C556301zS.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C556301zS(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new Executor() { // from class: X.01zR
                        public final TransmitHandler a;

                        {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "ThreadManager$MainThreadExecutor_<init>_mMainHandler");
                            this.a = transmitHandler;
                        }

                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            this.a.post(runnable);
                        }
                    });
                }
            }
        }
        return LIZLLL;
    }

    public C556301zS(Executor executor, Executor executor2, ExecutorC556201zR executorC556201zR) {
        this.LIZ = executor;
        this.LIZIZ = executor2;
        this.LIZJ = executorC556201zR;
    }
}
