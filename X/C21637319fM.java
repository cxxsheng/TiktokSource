package X;

import com.bytedance.ies.ugc.nunki.impl.Nunki;
import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.experiment.NPreCreateDegradeMainRootFragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS209S1100000_33;

/* renamed from: X.19fM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21637319fM {
    public static void LIZ() {
        if (NunkiOptAB.LIZ()) {
            if (!NPreCreateDegradeMainRootFragment.LIZ()) {
                AFLambdaS339S0000000_41 aFLambdaS339S0000000_41 = AFLambdaS339S0000000_41.get$arr$(129);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    if (!C800620VMb.LIZ()) {
                        aFLambdaS339S0000000_41.invoke();
                        return;
                    } else {
                        C1277010jE8.LIZLLL(aFLambdaS339S0000000_41, new ALambdaS209S1100000_33("enable_nita_preload_degrade", aFLambdaS339S0000000_41, 2));
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aFLambdaS339S0000000_41.invoke();
                return;
            }
            return;
        }
        if (NPreCreateDegradeMainRootFragment.LIZ()) {
            return;
        }
        AFLambdaS339S0000000_41 aFLambdaS339S0000000_412 = AFLambdaS339S0000000_41.get$arr$(130);
        long jLIZ = C2065907wM.LIZ("enable_nita_preload_degrade");
        if (jLIZ > 0) {
            BizDegradeStrategy.LIZIZ(jLIZ, "enable_nita_preload_degrade", aFLambdaS339S0000000_412);
        } else {
            BizDegradeStrategy.LIZJ("enable_nita_preload_degrade", aFLambdaS339S0000000_412);
        }
    }

    public static void LIZIZ() {
        if (!IMOptSubThreadExperiment.INSTANCE.optMainThreadInit()) {
            if (NunkiOptAB.LIZ()) {
                AFLambdaS339S0000000_41 aFLambdaS339S0000000_41 = AFLambdaS339S0000000_41.get$arr$(131);
                Nunki nunki = C818850VxY.LIZ;
                if (nunki.LJIIIIZZ && nunki.LJII) {
                    C1277010jE8.LIZLLL(aFLambdaS339S0000000_41, new ALambdaS209S1100000_33("enable_report_exam_pass_degrade", aFLambdaS339S0000000_41, 3));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nunki is not working!!!hasInit:");
                sb.append(nunki.LJII);
                NunkiLog.LIZIZ(StringBuilderCache.release(sb));
                aFLambdaS339S0000000_41.invoke();
                return;
            }
            if (BizDegradeStrategy.LIZ("enable_report_exam_pass_degrade")) {
                return;
            }
            IMProxy.get().getSecurityService().LIZ();
        }
    }
}
