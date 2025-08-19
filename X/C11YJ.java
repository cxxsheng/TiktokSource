package X;

import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.11YJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YJ implements AppStatusManager.AppStatusChangeListener {
    public final /* synthetic */ C11XA a;
    public final /* synthetic */ long b;
    public final /* synthetic */ C11YQ c;

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public final void onAppBackground() {
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public final void onAppForeground() {
        AppStatusManager.getInstance().unregisterAppSwitchListener(this);
        C11L7.LIZ.LIZJ(new Runnable() { // from class: X.11YG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jOptInt;
                boolean zLJIL = C11ZL.LJIL(this.a.a.LIZ.LJFF);
                C11XA c11xa = this.a.a;
                int i = C19530111Mi.LIZ;
                if (c11xa == null) {
                    jOptInt = PageSessionHandleDelay.DEFAULT;
                } else {
                    jOptInt = C11X4.LJIILIIL(c11xa).optInt("app_link_opt_back_time_limit", 3) * 1000;
                }
                if (!zLJIL || jOptInt >= System.currentTimeMillis() - this.a.b) {
                    long jOptLong = C11X4.LJIILIIL(this.a.a).optLong("app_link_check_timeout", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C11YJ c11yj = this.a;
                    if (jCurrentTimeMillis - c11yj.b > jOptLong) {
                        AdEventHandler adEventHandler = C19531211Mt.LIZ;
                        C11XA c11xa2 = c11yj.a;
                        adEventHandler.getClass();
                        AdEventHandler.LJIILL(c11xa2, "deeplink_delay_timeout");
                        return;
                    }
                    C11XA c11xa3 = c11yj.a;
                    c11xa3.LJJJLIIL = true;
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIILL(c11xa3, "deeplink_delay_invoke");
                    ((C11XJ) ((C11YO) this.a.c).LIZ.b).LIZ(true);
                    C11XA c11xa4 = this.a.a;
                    C19530111Mi.LIZ(c11xa4, C11X4.LJIILIIL(c11xa4).optInt("app_link_check_count", 10));
                }
            }
        }, false);
    }

    public C11YJ(C11XA c11xa, long j, C11YO c11yo) {
        this.a = c11xa;
        this.b = j;
        this.c = c11yo;
    }
}
