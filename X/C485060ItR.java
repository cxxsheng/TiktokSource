package X;

import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.interactgame.process.ipc.host.HostProcessBridge;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.core.container.IBdpAppView;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.container.ActivityExitHelper;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ItR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C485060ItR extends BdpAppContainer {
    public final InnerInteractAppView LIZ;
    public final C0J1U LIZIZ;
    public final BdpAppContext LIZJ;

    @Override // com.bytedance.bdp.bdpbase.core.container.BdpAppContainer
    public final boolean onBackPressed() {
        if (this.LIZ.onBackPress()) {
            return true;
        }
        ((ExitReasonService) this.LIZJ.getService(ExitReasonService.class)).setExitReason(ExitReason.ANDROID_PHYSICAL_BACK_BTN, "");
        LIZIZ(100);
        return true;
    }

    public final void LIZ(int i) {
        if (getCurrentState() == BdpAppContainer.StateEvent.ON_DESTROY) {
            return;
        }
        LIZIZ(i);
        InnerInteractAppView innerInteractAppView = this.LIZ;
        InteractGameView interactGameView = innerInteractAppView.c;
        if (interactGameView != null) {
            BdpPool.runOnMain(new ALambdaS536S0200000_11(innerInteractAppView, interactGameView, 8));
        }
        super.destroy();
    }

    public final void LIZIZ(int i) {
        C0J1U c0j1u = this.LIZIZ;
        if (c0j1u.isFinishing()) {
            return;
        }
        ActivityExitHelper activityExitHelper = ActivityExitHelper.INSTANCE;
        if (activityExitHelper.isUserCloseApp(i)) {
            ((MpTimeLineReporterService) this.LIZJ.getService(MpTimeLineReporterService.class)).addPoint("user_close_app");
        }
        boolean zIsInHostStack = c0j1u.isInHostStack();
        boolean zIsFinishApp = activityExitHelper.isFinishApp(i);
        boolean zIsRemoveTask = activityExitHelper.isRemoveTask(i);
        boolean zIsSilentClose = activityExitHelper.isSilentClose(i);
        if (i != 1) {
            HostProcessBridge.LIZ(this.LIZJ.getAppInfo().getAppId(), null, false, zIsFinishApp, activityExitHelper.isAbnormalExit(i), null);
        }
        activityExitHelper.exitApp(c0j1u, zIsFinishApp, zIsRemoveTask, zIsInHostStack);
        if (zIsSilentClose) {
            c0j1u.overridePendingTransition(R.anim.microapp_i_slide_no_special_over_23, R.anim.microapp_i_slide_no_special_over_23);
        } else {
            c0j1u.overrideActivityExitAnimation();
        }
        ((ForeBackgroundService) this.LIZJ.getService(ForeBackgroundService.class)).setGoingBackground(true);
    }

    @Override // com.bytedance.bdp.bdpbase.core.container.BdpAppContainer
    public final void setBdpAppView(IBdpAppView bdpAppView, boolean z) {
        Intrinsics.checkNotNullParameter(bdpAppView, "bdpAppView");
        this.mBdpAppView = bdpAppView;
        if ((bdpAppView instanceof InteractGameView) && z) {
            InnerInteractAppView innerInteractAppView = this.LIZ;
            InteractGameView gameView = (InteractGameView) bdpAppView;
            innerInteractAppView.getClass();
            Intrinsics.checkNotNullParameter(gameView, "gameView");
            innerInteractAppView.c = gameView;
            BdpPool.runOnMain(new ALambdaS536S0200000_11(innerInteractAppView, gameView, 7));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C485060ItR(InnerInteractAppView appRootView, C0J1U activity, InteractGameContext appContext) {
        super(appRootView, activity);
        Intrinsics.checkNotNullParameter(appRootView, "appRootView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appRootView;
        this.LIZIZ = activity;
        this.LIZJ = appContext;
    }
}
