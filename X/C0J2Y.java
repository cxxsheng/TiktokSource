package X;

import android.os.Handler;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0J2Y, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J2Y implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GameInfoTask a;
    public final /* synthetic */ C0J2P b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.LIZ.mTmgRuntime.LJFF.openMonitor();
        final Handler jsHandler = this.b.LIZ.mTmgRuntime.getJsHandler();
        boolean z = C021N.LIZ;
        final boolean z2 = C021N.LJ;
        if (jsHandler != null) {
            jsHandler.postDelayed(new Runnable() { // from class: X.0J2V
                public CallbackRunnable _d_p;
                public boolean a = true;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zIsBackground = ((ForeBackgroundService) this.d.b.LIZ.getMiniAppContext().getService(ForeBackgroundService.class)).isBackground();
                    String monitorData = this.d.b.LIZ.mTmgRuntime.LJFF.getMonitorData();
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

    public C0J2Y(C0J2P c0j2p, GameInfoTask gameInfoTask) {
        this.b = c0j2p;
        this.a = gameInfoTask;
    }
}
