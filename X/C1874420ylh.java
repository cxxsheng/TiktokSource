package X;

import com.bytedance.common.jato.JatoXL;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0ylh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874420ylh {
    public static final C1874420ylh LIZ = new C1874420ylh();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final void LIZ(long j) {
        if (LIZIZ.compareAndSet(false, true)) {
            JatoXL.requestBlockGc(j);
            JatoXL.tryCpuBoost(j);
            JatoXL.tryGpuBoost(j);
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0ylg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1874420ylh.LIZIZ.set(false);
                }
            }, j, TimeUnit.MILLISECONDS);
        }
    }
}
