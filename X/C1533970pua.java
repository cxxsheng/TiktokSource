package X;

import android.app.Application;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.service.base.BulletMonitorIntercept;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.locallife.cube.experiments.CubeFontFamily;
import com.bytedance.locallife.cube.experiments.CubeSettings;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0pua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533970pua {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final CubeFontFamily LIZJ = CubeSettings.LIZ().getFontFamily();

    static {
        MonitorConfig monitorConfig;
        C1533980pub.LIZIZ();
        String strLIZJ = C1539890q48.LIZ.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "life_service_bid";
        }
        C1533980pub.LIZJ();
        Application applicationLIZ = C1516420pSH.LIZ.LIZ();
        if (applicationLIZ != null) {
            BulletSdk bulletSdk = BulletSdk.INSTANCE;
            C1533980pub.LIZLLL().LJIIIZ();
            bulletSdk.init(C1539900q49.LIZ.LIZ(applicationLIZ, strLIZJ));
        }
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        IBridgeService iBridgeService = (IBridgeService) companion.instance().get("default_bid", IBridgeService.class);
        if (iBridgeService != null) {
            iBridgeService.initialize();
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) companion.instance().get("default_bid", IMonitorReportService.class);
        if (iMonitorReportService != null && (monitorConfig = iMonitorReportService.getMonitorConfig()) != null) {
            final BulletMonitorIntercept intercept = monitorConfig.getIntercept();
            monitorConfig.setIntercept(new BulletMonitorIntercept() { // from class: X.0puQ
                /* JADX WARN: Removed duplicated region for block: B:67:0x0116  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x011c A[PHI: r13
                  0x011c: PHI (r13v2 boolean) = (r13v1 boolean), (r13v6 boolean), (r13v6 boolean) binds: [B:69:0x0119, B:45:0x00d4, B:47:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:74:0x0120 A[PHI: r12 r13
                  0x0120: PHI (r12v3 boolean) = (r12v2 boolean), (r12v6 boolean), (r12v6 boolean) binds: [B:72:0x011d, B:50:0x00e5, B:52:0x00ed] A[DONT_GENERATE, DONT_INLINE]
                  0x0120: PHI (r13v3 boolean) = (r13v2 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:72:0x011d, B:50:0x00e5, B:52:0x00ed] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:77:0x0126  */
                @Override // com.bytedance.ies.bullet.service.base.BulletMonitorIntercept
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onReport(com.bytedance.ies.bullet.service.base.ReportInfo r19) {
                    /*
                        Method dump skipped, instructions count: 309
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1533870puQ.onReport(com.bytedance.ies.bullet.service.base.ReportInfo):void");
                }
            });
        }
    }
}
