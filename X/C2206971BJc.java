package X;

import com.bytedance.common.jato.JatoXL;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EntranceBoostExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1BJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206971BJc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        if (!C2EntranceBoostExp.LIZ()) {
            return;
        }
        if (C2EntranceBoostExp.LIZ()) {
            long jLIZ = ((C2206961BJb) C2EntranceBoostExp.LIZIZ.getValue()).LIZ();
            if (jLIZ > 0) {
                JatoXL.tryCpuBoost(jLIZ);
            }
        }
        if (C2EntranceBoostExp.LIZ()) {
            long jLIZLLL = ((C2206961BJb) C2EntranceBoostExp.LIZIZ.getValue()).LIZLLL();
            if (jLIZLLL > 0) {
                JatoXL.tryGpuBoost(jLIZLLL);
            }
        }
        if (C2EntranceBoostExp.LIZ()) {
            long jLIZJ = ((C2206961BJb) C2EntranceBoostExp.LIZIZ.getValue()).LIZJ();
            if (jLIZJ > 0) {
                JatoXL.requestBlockGc(jLIZJ);
            }
        }
        if (C2EntranceBoostExp.LIZ()) {
            long jLJ = ((C2206961BJb) C2EntranceBoostExp.LIZIZ.getValue()).LJ();
            if (jLJ > 0) {
                JatoXL.lightJitBlockStart();
                ThreadUtils.LIZJ(jLJ, new Runnable() { // from class: X.1BJd
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        JatoXL.lightJitBlockStop();
                    }
                });
            }
        }
    }
}
