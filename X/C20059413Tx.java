package X;

import android.app.Application;
import android.hardware.Sensor;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.feedback.IFeedbackController;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import com.ss.android.ugc.playerkit.simapicommon.IAppConfig;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IALog;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* renamed from: X.13Tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20059413Tx {
    public static Application LIZ;
    public static final Object LIZIZ = new Object();
    public static volatile ExecutorService LIZJ = null;
    public static final ExecutorService LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    public static final AnonymousClass0252 LJ;
    public static IAppConfig LJFF;
    public static IMonitor LJI;
    public static IEvent LJII;
    public static IALog LJIIIIZZ;
    public static IFeedbackController LJIIIZ;
    public static Sensor LJIIJ;
    public static IRadarTransmitter LJIIJJI;
    public static Cert LJIIL;
    public static Cert LJIILIIL;
    public static WeakReference<ISimplifyPlayer> LJIILJJIL;

    public static Application LIZLLL() {
        return LIZ;
    }

    public static IALog LIZ() {
        IALog iALog = LJIIIIZZ;
        if (iALog == null) {
            return (IALog) InjectedConfigManager.getConfig(IALog.class, IALog.DEF);
        }
        return iALog;
    }

    public static IAppConfig LIZIZ() {
        IAppConfig iAppConfig = LJFF;
        if (iAppConfig == null) {
            return (IAppConfig) InjectedConfigManager.getConfig(IAppConfig.class, IAppConfig.DEF);
        }
        return iAppConfig;
    }

    public static IEvent LIZJ() {
        IEvent iEvent = LJII;
        if (iEvent == null) {
            return (IEvent) InjectedConfigManager.getConfig(IEvent.class, IEvent.DEF);
        }
        return iEvent;
    }

    public static IMonitor LJII() {
        IMonitor iMonitor = LJI;
        if (iMonitor == null) {
            return (IMonitor) InjectedConfigManager.getConfig(IMonitor.class, IMonitor.DEF);
        }
        return iMonitor;
    }

    public static IRadarTransmitter LJIIIIZZ() {
        IRadarTransmitter iRadarTransmitter = LJIIJJI;
        if (iRadarTransmitter == null) {
            return (IRadarTransmitter) InjectedConfigManager.getConfig(IRadarTransmitter.class, IRadarTransmitter.DEF);
        }
        return iRadarTransmitter;
    }

    static {
        AnonymousClass0252 anonymousClass0252 = new AnonymousClass0252();
        QmiHandler.setName2(anonymousClass0252, "SimContext_<clinit>_mMainHandler");
        LJ = anonymousClass0252;
    }

    public static IFeedbackController LJ() {
        IFeedbackController iFeedbackController = LJIIIZ;
        if (iFeedbackController == null) {
            return (IFeedbackController) InjectedConfigManager.getConfig(IFeedbackController.class, IFeedbackController.CC.getDEF());
        }
        return iFeedbackController;
    }

    public static ExecutorService LJI() {
        if (LIZJ == null) {
            synchronized (LIZIZ) {
                if (LIZJ == null) {
                    int executorThreadPoolCapacity = PlayerSettingCenter.INSTANCE.getExecutorThreadPoolCapacity();
                    if (executorThreadPoolCapacity >= 8) {
                        executorThreadPoolCapacity = 8;
                    }
                    if (executorThreadPoolCapacity <= 0) {
                        LIZJ = LIZLLL;
                    } else {
                        LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(executorThreadPoolCapacity);
                    }
                }
            }
        }
        return LIZJ;
    }

    public static Cert LJFF(boolean z) {
        if (z) {
            if (LJIIL == null) {
                LJIIL = LIZIZ().getLightSensorCert(true);
            }
            return LJIIL;
        }
        if (LJIILIIL == null) {
            LJIILIIL = LIZIZ().getLightSensorCert(false);
        }
        return LJIILIIL;
    }
}
