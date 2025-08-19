package X;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusMainViewWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.RealTimeChorusOperateView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0PU7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PU7 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RealTimeChorusMainViewWidget a;
    public final /* synthetic */ boolean b;

    public C0PU7(RealTimeChorusMainViewWidget realTimeChorusMainViewWidget, boolean z) {
        this.a = realTimeChorusMainViewWidget;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams;
        int i;
        int i2;
        int height;
        boolean z;
        int iVh;
        InterfaceC1162304Zu interfaceC1162304Zu;
        ViewGroup.LayoutParams layoutParams2;
        Guideline guideline = this.a.x;
        ConstraintLayout.LayoutParams layoutParams3 = null;
        if (guideline != null) {
            layoutParams = guideline.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams;
        }
        if (layoutParams3 != null) {
            i = layoutParams3.guideBegin;
        } else {
            i = 0;
        }
        RealTimeChorusOperateView realTimeChorusOperateView = this.a.u;
        if (realTimeChorusOperateView != null && (layoutParams2 = realTimeChorusOperateView.getLayoutParams()) != null) {
            i2 = layoutParams2.height;
        } else {
            i2 = 0;
        }
        int i3 = i + i2;
        RealTimeChorusMainViewWidget realTimeChorusMainViewWidget = this.a;
        int iLIZIZ = ScreenUtils.LIZIZ(realTimeChorusMainViewWidget.context);
        ViewGroup viewGroup = realTimeChorusMainViewWidget.containerView;
        if (viewGroup != null) {
            height = viewGroup.getHeight();
        } else {
            height = 0;
        }
        int i4 = iLIZIZ - height;
        int iLIZJ = ScreenUtils.LIZJ();
        boolean zLIZJ = C1503405np.LIZJ();
        if (iLIZJ > i4) {
            z = true;
        } else {
            z = false;
        }
        if (zLIZJ && z) {
            RealTimeChorusMainViewWidget realTimeChorusMainViewWidget2 = this.a;
            boolean z2 = this.b;
            realTimeChorusMainViewWidget2.getClass();
            iVh = RealTimeChorusMainViewWidget.vh(z2) + C1621630sBy.LIZJ(20.0f);
        } else {
            RealTimeChorusMainViewWidget realTimeChorusMainViewWidget3 = this.a;
            boolean z3 = this.b;
            realTimeChorusMainViewWidget3.getClass();
            iVh = RealTimeChorusMainViewWidget.vh(z3);
        }
        int iLJIILLIIL = i3 + iVh;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshMatchScreenHeight: finalPosition=");
        sb.append(iLJIILLIIL);
        sb.append(", hasFixedGuest=");
        sb.append(this.b);
        ALogger.i("RealTimeChorusMainViewWidget", StringBuilderCache.release(sb));
        C1593530rSe.A.getClass();
        C1593530rSe c1593530rSeLIZ = C061G.LIZ();
        if (c1593530rSeLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1593530rSeLIZ.c.LIZ(c1593530rSeLIZ, C1593530rSe.B[1])) != null) {
            this.a.getClass();
            if (iLJIILLIIL <= 0) {
                iLJIILLIIL = C1621630sBy.LJIILLIIL() - UtilityKotlinExtentionsKt.LJIIJ(230);
            }
            interfaceC1162304Zu.setValue(Integer.valueOf(iLJIILLIIL));
        }
        RxBus.LIZJ().LIZ(new C1587250rIW(false, true, "ktv_chorus"));
    }
}
