package X;

import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS144S0110000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t8C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657730t8C {
    public static final void LIZIZ(ICommonHorizonView iCommonHorizonView) {
        Intrinsics.checkNotNullParameter(iCommonHorizonView, "<this>");
        LIZ(iCommonHorizonView, new ALambdaS864S0100000_33(iCommonHorizonView, 465));
    }

    public static void LIZJ(ICommonHorizonView iCommonHorizonView) {
        Intrinsics.checkNotNullParameter(iCommonHorizonView, "<this>");
        LIZ(iCommonHorizonView, new ALambdaS144S0110000_33(iCommonHorizonView, false, 6));
    }

    public static final boolean LIZ(ICommonHorizonView iCommonHorizonView, Function0<Unit> taskEnabledAction) {
        boolean zCheckTaskEnable;
        Intrinsics.checkNotNullParameter(iCommonHorizonView, "<this>");
        Intrinsics.checkNotNullParameter(taskEnabledAction, "taskEnabledAction");
        IHorizonProgressEnable horizonProgressEnable = iCommonHorizonView.getHorizonProgressEnable();
        if (horizonProgressEnable != null) {
            zCheckTaskEnable = horizonProgressEnable.checkTaskEnable();
            if (zCheckTaskEnable) {
            }
            return zCheckTaskEnable;
        }
        zCheckTaskEnable = true;
        taskEnabledAction.invoke();
        return zCheckTaskEnable;
    }
}
