package Y;

import X.C1224980hsD;
import X.C1517160pTT;
import X.C1530030poE;
import X.C1530060poH;
import X.C1530080poJ;
import X.C1534550pvW;
import android.net.Uri;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.TemplateBundle;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS29S1200000_31 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            default:
                return null;
        }
    }

    public static final Object call$4(ACallableS29S1200000_31 aCallableS29S1200000_31) {
        ((LynxKitView) aCallableS29S1200000_31.l1).LIZLLL(aCallableS29S1200000_31.s0, (TemplateBundle) aCallableS29S1200000_31.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS29S1200000_31 aCallableS29S1200000_31) {
        ((LynxKitView) aCallableS29S1200000_31.l1).LIZLLL(aCallableS29S1200000_31.s0, (TemplateBundle) aCallableS29S1200000_31.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS29S1200000_31 aCallableS29S1200000_31) {
        ((LynxKitView) aCallableS29S1200000_31.l1).load((byte[]) aCallableS29S1200000_31.l2, aCallableS29S1200000_31.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS29S1200000_31 aCallableS29S1200000_31) {
        ((LynxKitView) aCallableS29S1200000_31.l1).load((byte[]) aCallableS29S1200000_31.l2, aCallableS29S1200000_31.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS29S1200000_31 aCallableS29S1200000_31) {
        HashMap<String, String> map;
        C1534550pvW c1534550pvW = ((MonitorCenter) aCallableS29S1200000_31.l1).LIZIZ.get(aCallableS29S1200000_31.s0);
        if (c1534550pvW != null && (map = c1534550pvW.LIZLLL) != null) {
            return map.put("title_bar", GsonProtectorUtils.toJson((Gson) ((MonitorCenter) aCallableS29S1200000_31.l1).LIZ.getValue(), (List) aCallableS29S1200000_31.l2));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS29S1200000_31 r6) {
        /*
            java.lang.Object r0 = r6.l1
            android.content.Context r0 = (android.content.Context) r0
            android.app.Activity r5 = X.C1226520huh.LIZ(r0)
            if (r5 == 0) goto L4d
            java.lang.String r4 = r6.s0
            java.lang.Object r2 = r6.l2
            com.bytedance.ies.bullet.core.common.Scenes r2 = (com.bytedance.ies.bullet.core.common.Scenes) r2
            com.bytedance.ies.bullet.service.base.BulletLogger r3 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Callee "
            r1.append(r0)
            android.content.ComponentName r0 = r5.getComponentName()
            java.lang.String r0 = r0.toShortString()
            r1.append(r0)
            java.lang.String r0 = ": "
            r1.append(r0)
            int r0 = r5.hashCode()
            r1.append(r0)
            java.lang.String r0 = " on "
            r1.append(r0)
            java.lang.String r0 = r2.getTag()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "XView"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r3.printCoreLog(r4, r2, r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L70
        L4d:
            com.bytedance.ies.bullet.service.base.BulletLogger r4 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
            java.lang.String r3 = r6.s0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Callee unknown on "
            r1.append(r0)
            java.lang.Object r0 = r6.l2
            com.bytedance.ies.bullet.core.common.Scenes r0 = (com.bytedance.ies.bullet.core.common.Scenes) r0
            java.lang.String r0 = r0.getTag()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r1 = "XView"
            com.bytedance.ies.bullet.service.base.api.LogLevel r0 = com.bytedance.ies.bullet.service.base.api.LogLevel.I
            r4.printCoreLog(r3, r2, r1, r0)
        L70:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS29S1200000_31.call$1(Y.ACallableS29S1200000_31):java.lang.Object");
    }

    public static final Object call$2(ACallableS29S1200000_31 aCallableS29S1200000_31) throws Throwable {
        try {
            Function1 function1 = (Function1) aCallableS29S1200000_31.l1;
            Uri uri = Uri.parse(aCallableS29S1200000_31.s0);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(sourceUrl)");
            C1530060poH c1530060poH = new C1530060poH(uri);
            C1530080poJ c1530080poJ = (C1530080poJ) aCallableS29S1200000_31.l2;
            C1530030poE c1530030poE = new C1530030poE(new File(c1530080poJ.LIZ));
            c1530030poE.LIZJ = 0L;
            c1530030poE.LIZIZ = c1530080poJ.LIZIZ;
            c1530060poH.LIZ = c1530030poE;
            function1.invoke(c1530060poH);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.loa.CDNLoader$downloadResourceFile$1$onSuccess$runnable$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            if (!ResourceLoader.INSTANCE.isDebug()) {
                RLLogger rLLogger = RLLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CDNLoader resolveOnException,uri=");
                sb.append(aCallableS29S1200000_31.s0);
                sb.append(", message=");
                sb.append(th.getMessage());
                String strRelease = StringBuilderCache.release(sb);
                rLLogger.getClass();
                RLLogger.LIZ(strRelease);
            } else {
                throw new Throwable(th);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS29S1200000_31 aCallableS29S1200000_31) {
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ((DefaultWebKitDelegate) aCallableS29S1200000_31.l1).b.getService(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            DefaultWebKitDelegate defaultWebKitDelegate = (DefaultWebKitDelegate) aCallableS29S1200000_31.l1;
            C1517160pTT c1517160pTT = (C1517160pTT) aCallableS29S1200000_31.l2;
            String str = aCallableS29S1200000_31.s0;
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_bridge_duration", null, null, null, null, Boolean.FALSE, null, null);
            if (defaultWebKitDelegate.d != null) {
                reportInfo.setPageIdentifier(defaultWebKitDelegate.getBulletContext().getUriIdentifier());
            }
            reportInfo.setMetrics(c1517160pTT.LIZLLL());
            JSONObject jSONObject = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject.put("method_name", str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$onPerfDataReady$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            reportInfo.setCategory(jSONObject);
            reportInfo.setPlatform("web");
            reportInfo.setHighFrequency(Boolean.TRUE);
            iMonitorReportService.report(reportInfo);
            return iMonitorReportService;
        }
        return null;
    }

    public static final Object call$6(ACallableS29S1200000_31 aCallableS29S1200000_31) {
        String bid;
        IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
        BulletContext bulletContext = ((LynxBridgeModule) aCallableS29S1200000_31.l1).bulletContext;
        if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
            bid = "default_bid";
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
        C1224980hsD uriIdentifier = null;
        if (iMonitorReportService == null) {
            return null;
        }
        LynxBridgeModule lynxBridgeModule = (LynxBridgeModule) aCallableS29S1200000_31.l1;
        C1517160pTT c1517160pTT = (C1517160pTT) aCallableS29S1200000_31.l2;
        String str = aCallableS29S1200000_31.s0;
        ReportInfo reportInfo = new ReportInfo("bdx_monitor_bridge_duration", null, null, null, null, Boolean.FALSE, null, null);
        BulletContext bulletContext2 = lynxBridgeModule.bulletContext;
        if (bulletContext2 != null) {
            uriIdentifier = bulletContext2.getUriIdentifier();
        }
        reportInfo.setPageIdentifier(uriIdentifier);
        reportInfo.setMetrics(c1517160pTT.LIZLLL());
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("method_name", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.br.LynxBridgeModule$onReady$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        reportInfo.setCategory(jSONObject);
        reportInfo.setPlatform("lynx");
        reportInfo.setHighFrequency(Boolean.TRUE);
        iMonitorReportService.report(reportInfo);
        return iMonitorReportService;
    }

    public ACallableS29S1200000_31(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
