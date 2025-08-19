package X;

import com.bytedance.common.jato.jit.JitBlock;
import com.ss.android.ugc.aweme.experiment.JitBlockConfig;
import com.ss.android.ugc.aweme.experiment.JitBlockExperiment;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0jCF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275840jCF {
    public static boolean LIZ;

    public static void LIZ(long j) {
        if (j <= 0) {
            return;
        }
        if (!LIZ) {
            JitBlock.initJitBlock(true);
            LIZ = true;
        }
        JitBlock.lightJitBlockStart();
        JitBlockExperiment.LIZJ = true;
        LegoExecutor.INSTANCE.getLegoHandler().postDelayed(new Runnable() { // from class: X.0jCI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JitBlock.lightJitBlockStop();
                JitBlockConfig jitBlockConfig = JitBlockExperiment.LIZ;
                JitBlockExperiment.LIZJ = false;
            }
        }, j);
    }
}
