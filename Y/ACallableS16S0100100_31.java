package Y;

import X.C1224980hsD;
import X.InterfaceC1506120pBf;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS16S0100100_31 implements Callable {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS16S0100100_31 aCallableS16S0100100_31) {
        InterfaceC1506120pBf bridgeRegistry = ((LynxBridgeModule) aCallableS16S0100100_31.l0).getBridgeRegistry();
        if (bridgeRegistry != null) {
            bridgeRegistry.u1();
        }
        ((LynxBridgeModule) aCallableS16S0100100_31.l0).doMonitorInitLog(SystemClock.elapsedRealtime() - aCallableS16S0100100_31.j1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS16S0100100_31 aCallableS16S0100100_31) {
        Object objCreateFailure;
        String bid;
        String strLIZ;
        String strLIZIZ;
        C1224980hsD uriIdentifier;
        C1224980hsD uriIdentifier2;
        LynxBridgeModule lynxBridgeModule = (LynxBridgeModule) aCallableS16S0100100_31.l0;
        long j = aCallableS16S0100100_31.j1;
        try {
            IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
            BulletContext bulletContext = lynxBridgeModule.bulletContext;
            if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
                bid = "default_bid";
            }
            IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
            if (iMonitorReportService != null) {
                ReportInfo reportInfo = new ReportInfo("bdx_monitor_bridge_init_duration", null, null, null, null, Boolean.FALSE, null, null);
                JSONObject jSONObject = new JSONObject();
                BulletContext bulletContext2 = lynxBridgeModule.bulletContext;
                if (bulletContext2 != null && (uriIdentifier2 = bulletContext2.getUriIdentifier()) != null) {
                    strLIZ = uriIdentifier2.LIZ();
                } else {
                    strLIZ = null;
                }
                jSONObject.put("_full_url", strLIZ);
                reportInfo.setCategory(jSONObject);
                BulletContext bulletContext3 = lynxBridgeModule.bulletContext;
                if (bulletContext3 == null || (uriIdentifier = bulletContext3.getUriIdentifier()) == null || (strLIZIZ = uriIdentifier.LIZIZ()) == null) {
                    strLIZIZ = "Unknown";
                }
                reportInfo.setUrl(strLIZIZ);
                reportInfo.setPlatform("lynx");
                reportInfo.setHighFrequency(Boolean.TRUE);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("platform", 3);
                reportInfo.setCommon(jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("init_bridge_time", j);
                reportInfo.setMetrics(jSONObject3);
                iMonitorReportService.report(reportInfo);
            }
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init bridge end, time use == ");
            sb.append(j);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XLynxKit");
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.br.LynxBridgeModule$doMonitorInitLog$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public ACallableS16S0100100_31(LynxBridgeModule lynxBridgeModule, long j, int i) {
        this.$t = i;
        this.l0 = lynxBridgeModule;
        this.j1 = j;
    }
}
