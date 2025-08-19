package X;

import Y.ACallableS397S0100000_10;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.13Q2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13Q2 {
    public static volatile C13Q2 LJIIIZ;
    public double LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public long LJI;
    public long LJII;
    public boolean LJIIIIZZ;

    public static C13Q2 LIZ() {
        if (LJIIIZ == null) {
            synchronized (C13Q2.class) {
                if (LJIIIZ == null) {
                    LJIIIZ = new C13Q2();
                }
            }
        }
        return LJIIIZ;
    }

    public static void LIZIZ(double d, int i) {
        int i2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("weak_ping_type_new", C13Q3.LJIILJJIL);
        eventMapBuilderNewBuilder.appendParam("weak_tcp_type_new", C13Q3.LJIILL);
        eventMapBuilderNewBuilder.appendParam("ttnet_type_new", TTNetInit.getEffectiveConnectionType());
        int i3 = -1;
        try {
            i2 = TTNetInit.getNetworkQuality().LIZIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.man.wea", "gttnet1htrtt", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            i2 = -1;
        }
        eventMapBuilderNewBuilder.appendParam("httprtt_new", i2);
        eventMapBuilderNewBuilder.appendParam("downstream_kbps_new", C13Q3.LIZIZ());
        eventMapBuilderNewBuilder.appendParam("weak_scene_new", i);
        try {
            i3 = TTNetInit.getNetworkQuality().LIZ;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.n.man.wea", "gttnet1tcrtt", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        eventMapBuilderNewBuilder.appendParam("tcprtt_new", i3);
        eventMapBuilderNewBuilder.appendParam("timecurrent", System.currentTimeMillis() / 1000);
        eventMapBuilderNewBuilder.appendParam("suctimes", C13Q3.LJIIIZ);
        eventMapBuilderNewBuilder.appendParam("pingtimes", C13Q3.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("tcptimeavg", C13Q3.LJIIJ);
        eventMapBuilderNewBuilder.appendParam("downloadspeed", String.valueOf(d));
        eventMapBuilderNewBuilder.appendParam("error", C13Q3.LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("error_dns_local", C13Q3.LJIJ);
        eventMapBuilderNewBuilder.appendParam("error_dns_http", C13Q3.LJIJI);
        eventMapBuilderNewBuilder.appendParam("signal", C13Q3.LJIIL);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        try {
            Task.callInBackground(new ACallableS397S0100000_10(appContextManager.getApplicationContext(), 1));
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.n.man.wea", "gsig1i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
        eventMapBuilderNewBuilder.appendParam("wifi_signal", C13Q3.LJIILIIL);
        eventMapBuilderNewBuilder.appendParam("net_type", NetworkUtils.isWifi(appContextManager.getApplicationContext()) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("timing_total", String.valueOf(C13Q3.LJIJJ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_weak_net_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.networkopt.VideoSpeedManager", "com.ss.android.ugc.aweme.networkopt.VideoSpeedManager", "weakNetLogEvent", "(ID)V", "0");
    }
}
