package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.horizon.experiment.HorizonRefactorOptimize;

@ABKey("horizon_refactor_optimize")
/* renamed from: X.0tCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660350tCQ {
    public static final HorizonRefactorOptimize LIZ;

    static {
        HorizonRefactorOptimize horizonRefactorOptimize = new HorizonRefactorOptimize(true, true, true, false, true, true, true, true);
        HorizonRefactorOptimize horizonRefactorOptimize2 = (HorizonRefactorOptimize) ABManager.getInstance().getValueSafely(true, "horizon_refactor_optimize", 31744, HorizonRefactorOptimize.class, new HorizonRefactorOptimize(false, false, false, false, false, false, false, false));
        if (horizonRefactorOptimize2 != null) {
            horizonRefactorOptimize = horizonRefactorOptimize2;
        }
        LIZ = horizonRefactorOptimize;
    }
}
