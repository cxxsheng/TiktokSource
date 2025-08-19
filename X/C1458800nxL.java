package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.common.FloatPivotView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458800nxL {
    public ViewGravity LIZ;
    public final FloatPivotView LIZIZ;
    public final FloatPivotView LIZJ;
    public final ViewTreeObserverOnGlobalLayoutListenerC1458700nxB LIZLLL;

    public final FloatPivotView LIZ(ViewGravity viewGravity) {
        int i = C1458380nwf.LIZ[viewGravity.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return this.LIZJ;
            }
            throw new NoWhenBranchMatchedException();
        }
        return this.LIZIZ;
    }

    public final void LIZIZ(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        FloatPivotView floatPivotViewLIZ = LIZ(this.LIZ);
        floatPivotViewLIZ.getClass();
        floatPivotViewLIZ.LJ = position;
        floatPivotViewLIZ.LIZIZ.LIZIZ();
        floatPivotViewLIZ.LIZJ.LIZLLL();
        floatPivotViewLIZ.LIZLLL.LJIJ(position);
        floatPivotViewLIZ.LIZLLL.LJIIL();
        ViewSize viewSize = ViewSize.LJ;
        floatPivotViewLIZ.LIZIZ(position, C1458690nxA.LIZ());
    }

    public C1458800nxL(FragmentActivity context, C1458850nxQ stateMachine) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        ViewGravity viewGravity = ViewGravity.LEFT;
        this.LIZ = viewGravity;
        FloatPivotView floatPivotView = new FloatPivotView(context, viewGravity);
        this.LIZIZ = floatPivotView;
        FloatPivotView floatPivotView2 = new FloatPivotView(context, ViewGravity.RIGHT);
        this.LIZJ = floatPivotView2;
        ViewTreeObserverOnGlobalLayoutListenerC1458700nxB viewTreeObserverOnGlobalLayoutListenerC1458700nxB = new ViewTreeObserverOnGlobalLayoutListenerC1458700nxB(context, viewGravity);
        this.LIZLLL = viewTreeObserverOnGlobalLayoutListenerC1458700nxB;
        floatPivotView.LIZ();
        floatPivotView.LJII(stateMachine);
        floatPivotView2.LIZ();
        floatPivotView2.LIZIZ.LIZIZ();
        floatPivotView2.LIZJ.LIZLLL();
        floatPivotView2.LIZLLL.LJIIJ();
        floatPivotView2.LJII(stateMachine);
        viewTreeObserverOnGlobalLayoutListenerC1458700nxB.LIZ();
    }
}
