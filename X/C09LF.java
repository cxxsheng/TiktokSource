package X;

import android.content.Context;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09LF, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09LF {
    public static final /* synthetic */ int LIZ = 0;

    public static C2396009Kh LIZIZ() {
        int iLIZ;
        TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
        if (TheaterRecommendLayoutStyleExperiment.LIZIZ()) {
            iLIZ = TheaterRecommendLayoutStyleExperiment.LIZ().LIZ();
        } else {
            iLIZ = 1;
        }
        return new C2396009Kh(iLIZ, TheaterRecommendLayoutStyleExperiment.LIZ().LJI(), TheaterRecommendLayoutStyleExperiment.LIZ().LJFF());
    }

    public static C2396009Kh LIZ(Context context) {
        if (IPadUIService.LIZ.getInstance().LIZ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig(context);
            duxWindowAdaptManager.getClass();
            BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
            if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF)) {
                if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII)) {
                    if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIIZZ)) {
                        return new C2396009Kh(3, 12, 32);
                    }
                    if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIIZ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJ)) {
                        if (Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJIIJJI)) {
                            return new C2396009Kh(5, 16, 32);
                        }
                        return LIZIZ();
                    }
                    return new C2396009Kh(4, 16, 32);
                }
                return new C2396009Kh(3, 12, 16);
            }
            return LIZIZ();
        }
        return LIZIZ();
    }
}
