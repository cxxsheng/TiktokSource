package X;

import Y.ARunnableS347S0100000_11;
import android.view.Choreographer;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import java.lang.ref.WeakReference;

/* renamed from: X.0J2R, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J2R implements JsEngine.ScopeCallback {
    public final /* synthetic */ C0J23 LIZ;

    public C0J2R(C0J23 c0j23) {
        this.LIZ = c0j23;
    }

    @Override // com.he.jsbinding.JsEngine.ScopeCallback
    public final void run(JsScopedContext jsScopedContext) {
        C0JGA c0jga;
        if (this.LIZ.isVConsoleSwitchOn()) {
            c0jga = new C0JGA(this.LIZ.getMiniAppContext(), Choreographer.getInstance(), 1000L);
            this.LIZ.mVConsolePerformanceTv = new C305640Brj(this.LIZ.getMiniAppContext());
            c0jga.g = new WeakReference<>(this.LIZ.mVConsolePerformanceTv);
        } else {
            c0jga = new C0JGA(this.LIZ.getMiniAppContext(), Choreographer.getInstance());
        }
        PerformanceService performanceService = (PerformanceService) this.LIZ.getAppContext().getService(PerformanceService.class);
        performanceService.setFpsMonitorTask(c0jga);
        if (performanceService.isReportPerformance()) {
            GameInfoTask gameInfoTask = new GameInfoTask(this.LIZ.getMiniAppContext());
            ((PerformanceService) this.LIZ.getMiniAppContext().getService(PerformanceService.class)).setGameInfoTask(gameInfoTask);
            this.LIZ.a.LJFF.post(new RunnableC489650J2a(this, gameInfoTask));
        }
        BdpThreadUtil.runOnUIThread(new ARunnableS347S0100000_11(this, 29));
    }
}
