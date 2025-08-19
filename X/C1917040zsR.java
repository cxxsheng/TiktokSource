package X;

import com.bytedance.common.jato.Jato;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0zsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917040zsR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0zsS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1917110zsY.LIZ();
                if (!C1917110zsY.LIZ) {
                    Jato.preloadBoostInfo();
                    C1917110zsY.LIZ = true;
                }
                Jato.releaseBoost();
            }
        });
    }

    public static void LIZIZ(final long j) {
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0zsT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1917110zsY.LIZ();
                if (!C1917110zsY.LIZ) {
                    Jato.preloadBoostInfo();
                    C1917110zsY.LIZ = true;
                }
                Jato.tryCpuBoost(j);
                Jato.tryGpuBoost(j);
            }
        });
    }
}
