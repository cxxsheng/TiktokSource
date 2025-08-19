package X;

import android.os.Handler;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0J2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class RunnableC489650J2a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GameInfoTask a;
    public final /* synthetic */ C0J2R b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZ.a.LJFF.openMonitor();
        final Handler jsHandler = this.b.LIZ.a.getJsHandler();
        boolean z = C021N.LIZ;
        final boolean z2 = C021N.LJ;
        if (jsHandler != null) {
            jsHandler.postDelayed(new Runnable() { // from class: X.0J2U
                public CallbackRunnable _d_p;
                public boolean a = true;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zIsBackground = ((ForeBackgroundService) this.d.b.LIZ.getMiniAppContext().getService(ForeBackgroundService.class)).isBackground();
                    String monitorData = this.d.b.LIZ.a.LJFF.getMonitorData();
                    if (z2) {
                        this.d.a.LJFF(monitorData);
                    } else if (!zIsBackground && !this.a) {
                        this.d.a.LJFF(monitorData);
                    }
                    this.a = zIsBackground;
                    jsHandler.postDelayed(this, 1000L);
                }
            }, 0L);
        }
    }

    public RunnableC489650J2a(C0J2R c0j2r, GameInfoTask gameInfoTask) {
        this.b = c0j2r;
        this.a = gameInfoTask;
    }
}
