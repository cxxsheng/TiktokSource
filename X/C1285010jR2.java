package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.0jR2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1285010jR2 {
    public volatile ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1, new ThreadFactory() { // from class: X.0iEt
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new TransmitThread(runnable, "Apm_Log_Bypass_Store");
        }
    });

    public static C1285010jR2 LIZ() {
        if (ApmContext.isInternalTest()) {
            return C1286190jSw.LIZ;
        }
        return null;
    }

    public final void LIZIZ(Runnable runnable) {
        this.LIZ.submit(runnable);
    }
}
