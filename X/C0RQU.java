package X;

import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.aicreation.AIGCInitialNavigationPage;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RQU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RQU {
    public static final C0RQH LIZ(Effect effect) {
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable() && C0RQX.LJIIIZ(effect) && ((!C418540GMn.LJJIJL(effect) || C418540GMn.LJIJI(effect)) && !C418540GMn.LJJJJJL(effect) && ((strLJIIIIZZ = C699860RQn.LJIIIIZZ(effect, "initial_navigation")) == null || strLJIIIIZZ.length() == 0 || !Intrinsics.areEqual(C699860RQn.LJIIIIZZ(effect, "initial_navigation"), AIGCInitialNavigationPage.Record.getValue())))) {
            C417920GKd.LJ("route to aigc page");
            return C0RQG.LIZ;
        }
        C417920GKd.LJ("route to main record");
        return C0RQI.LIZ;
    }
}
