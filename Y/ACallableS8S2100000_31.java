package Y;

import X.C1440650nU4;
import X.C1525850phU;
import X.C1525890phY;
import X.C1526980pjJ;
import X.C1527670pkQ;
import X.C1534550pvW;
import X.C1544810qC4;
import X.C1544820qC5;
import X.C811950VmQ;
import android.app.ActivityManager;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.anniex.base.monitor.MonitorCenter;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.deviceperf.CpuMemoryHelper;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS8S2100000_31 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS8S2100000_31 aCallableS8S2100000_31) {
        C1527670pkQ c1527670pkQ = C1527670pkQ.LIZ;
        String str = aCallableS8S2100000_31.s0;
        Uri uri = (Uri) aCallableS8S2100000_31.l2;
        String str2 = aCallableS8S2100000_31.s1;
        c1527670pkQ.getClass();
        return C1527670pkQ.LIZ(uri, null, str, str2);
    }

    public static final Object call$2(ACallableS8S2100000_31 aCallableS8S2100000_31) {
        LruCache<String, AnnieXWebModel> lruCache = C1525890phY.LIZ;
        AnnieXWebModel annieXWebModelLIZ = C1525890phY.LIZ((Uri) aCallableS8S2100000_31.l2, aCallableS8S2100000_31.s0, aCallableS8S2100000_31.s1);
        C1525890phY.LIZIZ.put(aCallableS8S2100000_31.s1, annieXWebModelLIZ.h);
        return C1525890phY.LIZ.put(aCallableS8S2100000_31.s1, annieXWebModelLIZ);
    }

    public static final Object call$0(ACallableS8S2100000_31 aCallableS8S2100000_31) {
        C1534550pvW c1534550pvW = ((MonitorCenter) aCallableS8S2100000_31.l2).LIZIZ.get(aCallableS8S2100000_31.s0);
        if (c1534550pvW != null) {
            String str = aCallableS8S2100000_31.s1;
            MonitorCenter monitorCenter = (MonitorCenter) aCallableS8S2100000_31.l2;
            if (str != null) {
                c1534550pvW.LIZLLL.put("load_fail_reason", str);
            }
            Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "event_type_container"), TuplesKt.to("container_event", "container_event_navigate_fail"));
            HashMap<String, String> map = c1534550pvW.LIZLLL;
            monitorCenter.getClass();
            c1534550pvW.LIZIZ.onEvent(c1534550pvW.LIZ, mapMapOf, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS8S2100000_31 aCallableS8S2100000_31) {
        String str;
        AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
        Uri uri = Uri.parse(aCallableS8S2100000_31.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        String strLIZLLL = AnnieXJSWorkerManager.LIZLLL(String.valueOf(C1525850phU.LIZIZ(uri)));
        KitType kitType = (KitType) aCallableS8S2100000_31.l2;
        if (kitType == KitType.WEB) {
            str = "web";
        } else if (kitType == KitType.LYNX) {
            str = "lynx";
        } else {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("kit_type:");
            sb.append(kitType);
            sb.append(" can not be identified!");
            hybridLogger.e("AnnieXJSWorkerManager", StringBuilderCache.release(sb), null, null);
            return Unit.INSTANCE;
        }
        HashMap map = new HashMap();
        String str2 = aCallableS8S2100000_31.s1;
        map.put("current_page_url", strLIZLLL);
        map.put("engine_type", str);
        map.put("bid", str2);
        Event event = new Event("page_first_visiable", System.currentTimeMillis(), null);
        event.setMapParams(map);
        EventCenter.enqueueEvent(event);
        AnnieXJSWorkerManager.LJIIIIZZ("page_first_visiable", map);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS8S2100000_31 aCallableS8S2100000_31) {
        Long l;
        Map<String, Long> memory = CpuMemoryHelper.INSTANCE.getMemory();
        if (memory != null && (l = memory.get("mem_java_used")) != null) {
            C1526980pjJ c1526980pjJ = (C1526980pjJ) aCallableS8S2100000_31.l2;
            String str = aCallableS8S2100000_31.s0;
            String str2 = aCallableS8S2100000_31.s1;
            long jLongValue = l.longValue();
            if (c1526980pjJ != null) {
                c1526980pjJ.LIZIZ(jLongValue, str, str2);
            }
        }
        Double d = (Double) ((HashMap) CpuMemoryHelper.LIZIZ()).get("cpu_rate");
        if (d != null) {
            C1526980pjJ c1526980pjJ2 = (C1526980pjJ) aCallableS8S2100000_31.l2;
            String str3 = aCallableS8S2100000_31.s0;
            String str4 = aCallableS8S2100000_31.s1;
            double dDoubleValue = d.doubleValue();
            if (c1526980pjJ2 != null) {
                c1526980pjJ2.LIZ(str3, str4, dDoubleValue);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS8S2100000_31 aCallableS8S2100000_31) {
        JSONObject jSONObjectOptJSONObject;
        C1544810qC4 c1544810qC4 = (C1544810qC4) aCallableS8S2100000_31.l2;
        String str = aCallableS8S2100000_31.s0;
        String str2 = aCallableS8S2100000_31.s1;
        c1544810qC4.getClass();
        C1544820qC5 c1544820qC5 = null;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                C1440650nU4 c1440650nU4 = new C1440650nU4(C811950VmQ.LIZ().getJSSDKConfigUrl());
                c1440650nU4.LIZLLL("client_id", str2);
                c1440650nU4.LIZLLL("partner_domain", str);
                String strExecuteGet = NetworkUtils.executeGet(-1, c1440650nU4.LJ());
                if (!TextUtils.isEmpty(strExecuteGet)) {
                    JSONObject jSONObject = new JSONObject(strExecuteGet);
                    if (C811950VmQ.LIZ().isApiSuccess(jSONObject) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                        C1544820qC5 c1544820qC52 = new C1544820qC5();
                        try {
                            C1544810qC4.LIZ(c1544820qC52.LIZIZ, jSONObjectOptJSONObject.optJSONArray("call"));
                            C1544810qC4.LIZ(c1544820qC52.LIZJ, jSONObjectOptJSONObject.optJSONArray("info"));
                            C1544810qC4.LIZ(c1544820qC52.LIZLLL, jSONObjectOptJSONObject.optJSONArray("event"));
                            return c1544820qC52;
                        } catch (Exception e) {
                            e = e;
                            c1544820qC5 = c1544820qC52;
                            CatcherTrace.reportThrowable(e, "c.s.a.sd.we.jsc", "locon", "java/lang/Exception", ProfileManager.VERSION);
                            return c1544820qC5;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return c1544820qC5;
    }

    public static final Object call$5(ACallableS8S2100000_31 aCallableS8S2100000_31) {
        Map<String, Long> map;
        double dLongValue;
        Long l;
        Map<String, Long> memory = CpuMemoryHelper.INSTANCE.getMemory();
        if (memory != null && (l = memory.get("mem_java_used")) != null) {
            C1526980pjJ c1526980pjJ = (C1526980pjJ) aCallableS8S2100000_31.l2;
            String str = aCallableS8S2100000_31.s1;
            String str2 = aCallableS8S2100000_31.s0;
            long jLongValue = l.longValue();
            if (c1526980pjJ != null) {
                c1526980pjJ.LIZIZ(jLongValue, str, str2);
            }
        }
        C1526980pjJ c1526980pjJ2 = (C1526980pjJ) aCallableS8S2100000_31.l2;
        Object systemService = null;
        if (c1526980pjJ2 != null) {
            map = c1526980pjJ2.LIZLLL;
        } else {
            map = null;
        }
        Intrinsics.checkNotNull(map);
        Long l2 = map.get("initTime");
        Long l3 = map.get("appCpuStat");
        Long l4 = map.get("totalCpuStat");
        long appCPUTime = CommonMonitorUtil.getAppCPUTime();
        long totalCPUTimeByTimeInStat = CommonMonitorUtil.getTotalCPUTimeByTimeInStat();
        double dLongValue2 = -1.0d;
        if (l2 != null && l2.longValue() > 0 && l3 != null && l3.longValue() > 0 && l4 != null && l4.longValue() > 0) {
            if (totalCPUTimeByTimeInStat - l4.longValue() > 0) {
                dLongValue2 = (appCPUTime - l3.longValue()) / (totalCPUTimeByTimeInStat - l4.longValue());
            }
            dLongValue = (((appCPUTime - l3.longValue()) * 1000) / (System.currentTimeMillis() - l2.longValue())) / CommonMonitorUtil.getScClkTck(100L);
        } else {
            dLongValue = -1.0d;
        }
        HashMap map2 = new HashMap();
        map2.put("cpu_rate", Double.valueOf(dLongValue2));
        map2.put("cpu_speed", Double.valueOf(dLongValue));
        Double d = (Double) map2.get("cpu_rate");
        if (d != null) {
            ((C1526980pjJ) aCallableS8S2100000_31.l2).LIZ(aCallableS8S2100000_31.s1, aCallableS8S2100000_31.s0, d.doubleValue());
        }
        if (Intrinsics.areEqual(aCallableS8S2100000_31.s0, "view_page_start")) {
            Application application = BulletEnv.Companion.getInstance().getApplication();
            if (application != null) {
                systemService = application.getSystemService("activity");
            }
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            HashMap map3 = new HashMap();
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            long j = 1024;
            map3.put("MEM_DEVICE_TOTAL", Long.valueOf(memoryInfo.totalMem / j));
            map3.put("mem_device_threshold", Long.valueOf(memoryInfo.threshold / j));
            map3.put("mem_device_avail", Long.valueOf(memoryInfo.availMem / j));
            Long l5 = (Long) map3.get("MEM_DEVICE_TOTAL");
            if (l5 != null) {
                ((C1526980pjJ) aCallableS8S2100000_31.l2).LIZIZ(l5.longValue(), aCallableS8S2100000_31.s1, "device_totalmem");
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS8S2100000_31(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }

    public ACallableS8S2100000_31(C1544810qC4 c1544810qC4, String str, String str2, String str3, int i) {
        this.$t = i;
        this.l2 = c1544810qC4;
        this.s0 = str2;
        this.s1 = str3;
    }
}
