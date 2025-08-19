package Y;

import X.C0D93;
import X.C0DEI;
import X.C0DFE;
import X.C323650Cfg;
import X.C323670Cfi;
import X.C330200CqF;
import X.C335420Cyf;
import X.InterfaceC330220CqH;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public class ACallableS105S0200000_7 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object call$3(ACallableS105S0200000_7 aCallableS105S0200000_7) {
        C0DFE c0dfe = (C0DFE) aCallableS105S0200000_7.l1;
        C335420Cyf.LIZIZ(c0dfe, (Context) aCallableS105S0200000_7.l0);
        c0dfe.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0dfe.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0dfe;
    }

    public static final Object call$1(ACallableS105S0200000_7 aCallableS105S0200000_7) {
        C323650Cfg c323650Cfg = new C323650Cfg();
        Integer num = (Integer) aCallableS105S0200000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c323650Cfg, (Context) aCallableS105S0200000_7.l1, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c323650Cfg, (Context) aCallableS105S0200000_7.l1);
            }
        }
        c323650Cfg.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c323650Cfg.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c323650Cfg;
    }

    public static final Object call$2(ACallableS105S0200000_7 aCallableS105S0200000_7) {
        C323670Cfi c323670Cfi = new C323670Cfi();
        Integer num = (Integer) aCallableS105S0200000_7.l0;
        if (num != null) {
            if (num.intValue() == 2) {
                C0D93.LIZ(c323670Cfi, (Context) aCallableS105S0200000_7.l1, null);
            } else if (num.intValue() == 0) {
                C0D93.LIZIZ(c323670Cfi, (Context) aCallableS105S0200000_7.l1);
            }
        }
        c323670Cfi.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c323670Cfi.appendParam("ec_product_feed_async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c323670Cfi;
    }

    public static final Object call$0(ACallableS105S0200000_7 aCallableS105S0200000_7) {
        ((C0DEI) aCallableS105S0200000_7.l0).LIZ((BaseMetricsEvent) aCallableS105S0200000_7.l1);
        Object objEmptyMap = MapsKt__MapsKt.emptyMap();
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("iesec_video_track_event_verify", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = OptSettingManager.getShopSetting("iesec_video_track_event_verify", obj, objEmptyMap);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("iesec_video_track_event_verify", Map.class, objEmptyMap, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                objEmptyMap = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ab.inf25", "get2vidtra15evver3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(((Map) objEmptyMap).get(((BaseMetricsEvent) aCallableS105S0200000_7.l1).getEventName()), Boolean.TRUE)) {
            Context context = ((C0DEI) aCallableS105S0200000_7.l0).LIZ;
            BaseMetricsEvent baseMetricsEvent = (BaseMetricsEvent) aCallableS105S0200000_7.l1;
            String checkScene = baseMetricsEvent.getCheckScene();
            String checkContextProvider = ((BaseMetricsEvent) aCallableS105S0200000_7.l1).getCheckContextProvider();
            if (checkContextProvider == null) {
                ((C0DEI) aCallableS105S0200000_7.l0).LIZIZ();
                checkContextProvider = null;
            }
            String checkScriptPath = ((BaseMetricsEvent) aCallableS105S0200000_7.l1).getCheckScriptPath();
            if (checkScriptPath == null) {
                checkScriptPath = ((C0DEI) aCallableS105S0200000_7.l0).LIZJ();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            if (checkScriptPath != null) {
                try {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(ECHybridGsonUtilKt.toJSONObject(baseMetricsEvent.m260getParams()));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    if (checkScene == null) {
                        checkScene = baseMetricsEvent.getEventName();
                    }
                    IMonitorService iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class);
                    if (iMonitorService != null) {
                        iMonitorService.monitor(context, checkScene, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, checkContextProvider, checkScriptPath);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.ut.eve21", "che", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        return (BaseMetricsEvent) aCallableS105S0200000_7.l1;
    }

    public ACallableS105S0200000_7(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
