package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon_monitor_impl.call.stastics.ApiStatisticsEventHandler;

/* renamed from: X.0iPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1245740iPh {
    public static C1245740iPh LIZ;

    public void LJ(InterfaceC1247880iT9 interfaceC1247880iT9, InterfaceC1246480iQt interfaceC1246480iQt) {
    }

    public boolean LJFF() {
        return false;
    }

    public boolean LJI() {
        return false;
    }

    public void LJII(String str, String str2, boolean z) {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ(String str, InterfaceC1248060iTR... interfaceC1248060iTRArr) {
    }

    public void LJIIJ(ApiStatisticsEventHandler apiStatisticsEventHandler) {
    }

    public void LJIIJJI(String str, boolean z) {
    }

    public void LJIIL(InterfaceC1245790iPm interfaceC1245790iPm) {
    }

    public void LJIILIIL(InterfaceC447901hy interfaceC447901hy) {
    }

    public void LJIILJJIL() {
    }

    public void setAppLog(InterfaceC1248590iUI interfaceC1248590iUI) {
    }

    public void setEventMonitor(InterfaceC1248130iTY interfaceC1248130iTY) {
    }

    public void setExceptionMonitor(InterfaceC1248080iTT interfaceC1248080iTT) {
    }

    public void setLogger(InterfaceC1237510iCQ interfaceC1237510iCQ) {
    }

    public void setRuleEngine(InterfaceC1246620iR7 interfaceC1246620iR7) {
    }

    public void setStore(InterfaceC1248140iTZ interfaceC1248140iTZ) {
    }

    public static C1245740iPh LIZ() {
        if (LIZ == null) {
            synchronized (C1245740iPh.class) {
                if (LIZ == null) {
                    LIZ = LIZJ();
                }
            }
        }
        return LIZ;
    }

    public static C1245740iPh LIZJ() throws Throwable {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.helios.sdk.HeliosEnvImpl");
            return (C1245740iPh) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, new Class[0]).invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.api.HeliosEnv", "gins1", "java/lang/Exception", ProfileManager.VERSION);
            C1248400iTz.LIZ(e);
            return new C1245740iPh();
        }
    }

    public final void LIZLLL(InterfaceC1247880iT9 interfaceC1247880iT9, InterfaceC1246480iQt interfaceC1246480iQt) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                synchronized (this) {
                    LJ(interfaceC1247880iT9, interfaceC1246480iQt);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.api.HeliosEnv", "in", "java/lang/Exception", ProfileManager.VERSION);
                C1248400iTz.LIZ(e);
            }
        } finally {
            C1247580iSf.LIZIZ(C1247720iSt.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "HeliosEnv.init"));
        }
    }
}
