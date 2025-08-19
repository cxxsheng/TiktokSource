package X;

import Y.ARunnableS347S0100000_11;
import android.view.Choreographer;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import java.lang.ref.WeakReference;

/* renamed from: X.0J2P, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J2P implements JsEngine.ScopeCallback {
    public final /* synthetic */ MiniGameActivityProxyHelper LIZ;

    public C0J2P(MiniGameActivityProxyHelper miniGameActivityProxyHelper) {
        this.LIZ = miniGameActivityProxyHelper;
    }

    @Override // com.he.jsbinding.JsEngine.ScopeCallback
    public final void run(JsScopedContext jsScopedContext) {
        C0JGA c0jga;
        if (this.LIZ.isVConsoleSwitchOn()) {
            c0jga = new C0JGA(this.LIZ.getMiniAppContext(), Choreographer.getInstance(), 1000L);
            C305640Brj c305640Brj = new C305640Brj(this.LIZ.getMiniAppContext());
            c0jga.g = new WeakReference<>(c305640Brj);
            this.LIZ.getContextContentView().setVConsoleViews(c305640Brj);
        } else {
            c0jga = new C0JGA(this.LIZ.getMiniAppContext(), Choreographer.getInstance());
        }
        PerformanceService performanceService = (PerformanceService) this.LIZ.getAppContext().getService(PerformanceService.class);
        performanceService.setFpsMonitorTask(c0jga);
        if (performanceService.isReportPerformance()) {
            GameInfoTask gameInfoTask = new GameInfoTask(this.LIZ.getMiniAppContext());
            ((PerformanceService) this.LIZ.getMiniAppContext().getService(PerformanceService.class)).setGameInfoTask(gameInfoTask);
            this.LIZ.mTmgRuntime.LJFF.post(new C0J2Y(this, gameInfoTask));
        }
        BdpThreadUtil.runOnUIThread(new ARunnableS347S0100000_11(this, 8));
    }
}
