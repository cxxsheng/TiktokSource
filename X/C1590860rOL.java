package X;

import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS47S0301000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rOL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590860rOL {
    public final View LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public ManyAnimator.Controller LIZLLL;
    public int LJ;

    public C1590860rOL(View view, Function0<Unit> onShow, Function0<Unit> onDismiss) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.LIZ = view;
        this.LIZIZ = onShow;
        this.LIZJ = onDismiss;
    }

    public final void LIZ(boolean z, int i, int[] anchorViewPosition) {
        Intrinsics.checkNotNullParameter(anchorViewPosition, "anchorViewPosition");
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        ManyAnimator.Controller controller = this.LIZLLL;
        if (controller != null && controller.LIZIZ()) {
            ManyAnimator.Controller controller2 = this.LIZLLL;
            if (controller2 != null) {
                controller2.LIZ();
            }
            this.LIZLLL = null;
        }
        if (z) {
            ALambdaS47S0301000_32 aLambdaS47S0301000_32 = new ALambdaS47S0301000_32(this, anchorViewPosition, view, i, 2);
            ManyAnimator.Companion.getClass();
            ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS47S0301000_32, C1610470rty.LIZ());
            controllerLIZIZ.LIZ.start();
            this.LIZLLL = controllerLIZIZ;
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view);
        this.LIZJ.invoke();
    }

    public final void LIZIZ(boolean z, int i, int[] anchorViewPosition) {
        Intrinsics.checkNotNullParameter(anchorViewPosition, "anchorViewPosition");
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        ManyAnimator.Controller controller = this.LIZLLL;
        if (controller != null && controller.LIZIZ()) {
            ManyAnimator.Controller controller2 = this.LIZLLL;
            if (controller2 != null) {
                controller2.LIZ();
            }
            this.LIZLLL = null;
        }
        UtilityKotlinExtentionsKt.LJIL(view);
        if (z) {
            ALambdaS47S0301000_32 aLambdaS47S0301000_32 = new ALambdaS47S0301000_32(this, anchorViewPosition, view, i, 3);
            ManyAnimator.Companion.getClass();
            ManyAnimator.Controller controller3 = C1963307fo.LIZIZ(aLambdaS47S0301000_32, C1610470rty.LIZ());
            this.LIZLLL = controller3;
            Intrinsics.checkNotNullParameter(controller3, "controller");
            C1591910rQ2.LIZ.put("WelfareCardShow", controller3);
            this.LIZIZ.invoke();
            return;
        }
        C1591910rQ2.LIZ.remove("WelfareCardShow");
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
        this.LIZIZ.invoke();
    }
}
