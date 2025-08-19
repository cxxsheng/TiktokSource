package X;

import com.ss.android.ugc.aweme.playkit.common.ServiceManager;
import com.ss.android.ugc.aweme.simreporter.api.DefaultSimReporterConfig;
import com.ss.android.ugc.aweme.simreporter.api.ISimReporterConfig;
import com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13UG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13UG {
    public static IPlayerEventReportService LIZ;
    public static ISimReporterConfig LIZIZ;

    public static synchronized IPlayerEventReportService LIZ() {
        IPlayerEventReportService iPlayerEventReportService;
        if (LIZIZ == null) {
            ISimReporterConfig iSimReporterConfig = (ISimReporterConfig) InjectedConfigManager.getConfig(ISimReporterConfig.class);
            LIZIZ = iSimReporterConfig;
            if (iSimReporterConfig == null) {
                LIZIZ = new DefaultSimReporterConfig();
            }
        }
        if (LIZIZ == null) {
            if (!C20059413Tx.LIZIZ().isDebug()) {
                C20059413Tx.LJII().ensureNotReachHere(new Exception(), "SimReporterService getInstance NULL.");
            } else {
                throw new RuntimeException("SimReporterService getInstance NULL.");
            }
        }
        if (LIZ == null) {
            C13UH c13uh = IPlayerEventReportService.LIZ;
            IPlayerEventReportService.ReporterType type = LIZIZ.getReporterType();
            c13uh.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            boolean enableReportServiceV2 = PlayerSettingCenter.INSTANCE.getEnableReportServiceV2();
            if (!enableReportServiceV2) {
                iPlayerEventReportService = (IPlayerEventReportService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.simreporterdt.SimDtReportService");
            } else if (enableReportServiceV2) {
                iPlayerEventReportService = (IPlayerEventReportService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.simreporterdt.SimDtReportServiceV2");
            } else {
                throw new NoWhenBranchMatchedException();
            }
            LIZ = iPlayerEventReportService;
            iPlayerEventReportService.initConfig(LIZIZ);
        }
        return LIZ;
    }
}
