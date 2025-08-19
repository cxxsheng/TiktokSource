package X;

import android.app.Application;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.service.base.BulletMonitorIntercept;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.cube.bridge.POINativeModule;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeFontFamily;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxEnv;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* renamed from: X.0puV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533920puV {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final CubeFontFamily LIZJ = CubeSettings.LIZIZ().getFontFamily();

    static {
        MonitorConfig monitorConfig;
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        Application application = ApplicationHolder.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        bulletSdk.init(new InitializeConfig(application, "life_service_bid"));
        ServiceCenter.Companion companion = ServiceCenter.Companion;
        IBridgeService iBridgeService = (IBridgeService) companion.instance().get("default_bid", IBridgeService.class);
        if (iBridgeService != null) {
            iBridgeService.initialize();
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) companion.instance().get("default_bid", IMonitorReportService.class);
        if (iMonitorReportService != null && (monitorConfig = iMonitorReportService.getMonitorConfig()) != null) {
            final BulletMonitorIntercept intercept = monitorConfig.getIntercept();
            monitorConfig.setIntercept(new BulletMonitorIntercept() { // from class: X.0puS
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
                    throw new UnsupportedOperationException("Method not decompiled: X.C1533890puS.onReport(com.bytedance.ies.bullet.service.base.ReportInfo):void");
                }
            });
        }
    }

    public static void LIZ() {
        if (ABManager.getInstance().getIntValue(true, "poi_cube_native_module_opt", 31744, 0) == 1 && LIZ.get()) {
            return;
        }
        ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
        if (!iLynxServiceLIZLLL.LIZ()) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ALog.i("Cube", "cube instance register POINativeModule init lynx env start");
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            iLynxServiceLIZLLL.LIZIZ(application, new ILynxService.OnLynxInitialized() { // from class: X.0puW
                @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                public final void onSuccess() {
                    AtomicBoolean atomicBoolean = C1533920puV.LIZ;
                    LynxEnv lynxEnvInst = LynxEnv.inst();
                    if (lynxEnvInst != null) {
                        lynxEnvInst.registerModule("POINativeModule", POINativeModule.class);
                        C1533920puV.LIZ.set(true);
                    } else {
                        ALog.e("Cube", "register POINativeModule err: LynxEnv.inst() is null");
                    }
                }

                @Override // m.l.lynx.svs.api.ILynxService.OnLynxInitialized
                public final void onFailed(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cube instance init lynx env takes ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    sb.append("ms, err = ");
                    sb.append(th);
                    ALog.i("Cube", StringBuilderCache.release(sb));
                }
            });
            return;
        }
        LynxEnv lynxEnvInst = LynxEnv.inst();
        if (lynxEnvInst != null) {
            lynxEnvInst.registerModule("POINativeModule", POINativeModule.class);
            LIZ.set(true);
        } else {
            ALog.e("Cube", "register POINativeModule err: LynxEnv.inst() is null");
        }
    }
}
