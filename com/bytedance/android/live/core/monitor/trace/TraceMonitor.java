package com.bytedance.android.live.core.monitor.trace;

import X.C2237051CaK;
import X.C2237061CaL;
import X.C2237161CaV;
import X.C2237181CaX;
import X.C2237201CaZ;
import X.C2237211Caa;
import X.C2237221Cab;
import X.C2237231Cac;
import X.C2237261Caf;
import X.C2237331Cam;
import X.C2237351Cao;
import X.C280160Arj;
import X.C460901k4;
import X.C935710aLe;
import X.InterfaceC2237251Cae;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.trace.TraceMonitor;
import com.bytedance.android.live.core.monitor.trace.base.TraceMonitorConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.monitor.trace.TraceEventSenderImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class TraceMonitor {
    public static volatile boolean LIZ;
    public static volatile InterfaceC2237251Cae LIZIZ;
    public static volatile C2237161CaV LIZJ;
    public static int LJFF;
    public static volatile int LJI;
    public static volatile ExecutorService LJII;
    public static TransmitHandler LJIIIIZZ;
    public static volatile boolean LJIIJJI;
    public static volatile long LJIIL;
    public static CopyOnWriteArrayList<C2237201CaZ> LJIILJJIL;
    public static final TraceMonitor INSTANCE = new TraceMonitor();
    public static final Object LIZLLL = new Object();
    public static volatile List<C2237181CaX> LJ = new ArrayList();
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(18));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(17));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(320));

    public static TraceMonitorConfig LJ() {
        return LiveInfraSettingKeys.LIVE_TRACE_MONITOR_CONFIG.getValue();
    }

    public static int LIZLLL() {
        int iLIZIZ = -1;
        if (LJ().getUploadRouteStrategy() == 1) {
            C2237061CaL batchConfigV2 = LJ().getBatchConfigV2();
            if (batchConfigV2 != null) {
                iLIZIZ = batchConfigV2.LIZ();
            }
            return C280160Arj.LIZ(iLIZIZ);
        }
        C2237051CaK batchConfig = LJ().getBatchConfig();
        if (batchConfig != null) {
            iLIZIZ = batchConfig.LIZIZ();
        }
        return C280160Arj.LIZ(iLIZIZ);
    }

    public static void LJII() {
        CopyOnWriteArrayList<C2237201CaZ> copyOnWriteArrayList = LJIILJJIL;
        if (copyOnWriteArrayList != null) {
            Iterator<C2237201CaZ> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C2237201CaZ next = it.next();
                if (next != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("report cache monitor: ");
                    TraceMonitor traceMonitor = INSTANCE;
                    C2237351Cao c2237351Cao = next.LIZ;
                    traceMonitor.getClass();
                    sb.append(LIZJ(c2237351Cao));
                    ALogger.i("TraceClientMonitor", StringBuilderCache.release(sb));
                    LJI(next.LIZ, next.LIZIZ, next.LIZJ, next.LIZLLL);
                }
            }
        }
        CopyOnWriteArrayList<C2237201CaZ> copyOnWriteArrayList2 = LJIILJJIL;
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList2.clear();
        }
        LJIILJJIL = null;
    }

    public static void LJIIIIZZ() {
        boolean z;
        TraceEventSenderImpl traceEventSenderImplLIZIZ;
        synchronized (LIZLLL) {
            INSTANCE.getClass();
            long jLIZLLL = LIZLLL();
            boolean z2 = false;
            if (jLIZLLL <= 0) {
                LJIIJJI = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop delay send. maxCacheTime=");
                sb.append(jLIZLLL);
                ALogger.i("TraceClientMonitor", StringBuilderCache.release(sb));
                return;
            }
            long j = jLIZLLL * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis - LJIIL;
            if (j2 >= j) {
                z = true;
            } else {
                z = false;
            }
            if (((Boolean) LJIILIIL.getValue()).booleanValue() && C935710aLe.LIZ != 0) {
                z2 = true;
            }
            if (z) {
                if (!z2 && (!LJ.isEmpty())) {
                    List<C2237181CaX> list = LJ;
                    LJ = new ArrayList();
                    InterfaceC2237251Cae interfaceC2237251Cae = LIZIZ;
                    if (interfaceC2237251Cae != null && (traceEventSenderImplLIZIZ = interfaceC2237251Cae.LIZIZ()) != null) {
                        traceEventSenderImplLIZIZ.LIZ(list);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delay send ");
                    sb2.append(((ArrayList) list).size());
                    sb2.append(" events. gap=");
                    sb2.append(j2);
                    sb2.append("ms. maxCacheTime=");
                    sb2.append(j);
                    sb2.append("ms");
                    ALogger.i("TraceClientMonitor", StringBuilderCache.release(sb2));
                }
                LJIIL = jCurrentTimeMillis;
            } else if (!z2) {
                j = (LJIIL + j) - jCurrentTimeMillis;
            } else {
                LJIIL = jCurrentTimeMillis;
            }
            TransmitHandler transmitHandler = LJIIIIZZ;
            if (transmitHandler != null) {
                transmitHandler.postDelayed(new Runnable() { // from class: X.14TS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TraceMonitor.INSTANCE.getClass();
                        TraceMonitor.LJIIIIZZ();
                    }
                }, j);
            }
        }
    }

    public static boolean LIZ(C2237181CaX c2237181CaX) {
        if (LJ().getMaxPacketSize() <= 0) {
            return false;
        }
        synchronized (LIZLLL) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2237331Cam.LIZ(CollectionsKt__CollectionsJVMKt.listOf(c2237181CaX)));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length = bytes.length;
            c2237181CaX.LJ = length;
            INSTANCE.getClass();
            if (length > LJ().getMaxPacketSize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trace size = ");
                sb.append(length);
                sb.append(" drop!!");
                ALogger.i("TraceMonitor", StringBuilderCache.release(sb));
                return true;
            }
            LJFF += length;
            return false;
        }
    }

    public static String LIZJ(C2237351Cao c2237351Cao) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("productId=");
        sb.append(c2237351Cao.LJ);
        sb.append(" businessType=");
        sb.append(c2237351Cao.LIZIZ);
        sb.append(" eventType=");
        sb.append(c2237351Cao.LIZ);
        sb.append(" traceId=");
        sb.append(c2237351Cao.LIZJ);
        sb.append(" step=");
        sb.append(c2237351Cao.LJFF);
        sb.append(" logId=");
        sb.append(c2237351Cao.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LJFF(C2237211Caa context) {
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (LIZLLL) {
            if (!LIZ) {
                LIZIZ = context;
                LIZJ = new C2237161CaV();
                LJI = context.getConfig().getUploadStrategy();
                LJIIJJI = false;
                LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TraceMonitor_init_handler");
                LJIIIIZZ = transmitHandler;
                LIZ = true;
                INSTANCE.getClass();
                LJII();
            }
        }
    }

    @JvmStatic
    public static final void monitorEvent(C2237351Cao traceMeta, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        LJI(traceMeta, null, null, jSONObject);
    }

    public final void monitorEventOrCache(C2237351Cao traceMeta, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        if (!LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init false, monitor event before init. ");
            sb.append(LIZJ(traceMeta));
            ALogger.i("TraceClientMonitor", StringBuilderCache.release(sb));
            if (LJIILJJIL == null) {
                LJIILJJIL = new CopyOnWriteArrayList<>();
            }
            CopyOnWriteArrayList<C2237201CaZ> copyOnWriteArrayList = LJIILJJIL;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.add(new C2237201CaZ(traceMeta, jSONObject));
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init true, report: ");
        sb2.append(LIZJ(traceMeta));
        ALogger.i("TraceClientMonitor", StringBuilderCache.release(sb2));
        LJI(traceMeta, null, null, jSONObject);
    }

    @JvmStatic
    public static final void LJI(final C2237351Cao traceMeta, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        if (!LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor event before init. ");
            INSTANCE.getClass();
            sb.append(LIZJ(traceMeta));
            ALogger.i("TraceClientMonitor", StringBuilderCache.release(sb));
            return;
        }
        InterfaceC2237251Cae interfaceC2237251Cae = LIZIZ;
        if (interfaceC2237251Cae == null) {
            return;
        }
        if (interfaceC2237251Cae.getConfig().getAsyncUpload()) {
            INSTANCE.getClass();
            ((Handler) LJIIJ.getValue()).post(new Runnable() { // from class: X.1Cad
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    TraceMonitor traceMonitor = TraceMonitor.INSTANCE;
                    C2237351Cao c2237351Cao = traceMeta;
                    JSONObject jSONObject4 = jSONObject;
                    JSONObject jSONObject5 = jSONObject2;
                    JSONObject jSONObject6 = jSONObject3;
                    traceMonitor.getClass();
                    TraceMonitor.LIZIZ(c2237351Cao, jSONObject4, jSONObject5, jSONObject6);
                }
            });
        } else {
            INSTANCE.getClass();
            LIZIZ(traceMeta, jSONObject, jSONObject2, jSONObject3);
        }
    }

    public static void LIZIZ(C2237351Cao c2237351Cao, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws JSONException {
        int iLIZIZ;
        int iLIZ;
        JSONObject jSONObject4 = jSONObject3;
        String str = c2237351Cao.LIZ;
        if (C2237231Cac.LIZ == null) {
            C2237231Cac.LIZ = new SSettingKey<C2237261Caf>() { // from class: X.1Cag
                {
                    new C2237261Caf();
                    new C2237261Caf();
                }
            }.getValue();
        }
        C2237261Caf c2237261Caf = C2237231Cac.LIZ;
        if (c2237261Caf != null && c2237261Caf.LIZ && !TextUtils.isEmpty(str) && !C2237231Cac.LIZJ.containsKey(str)) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = C2237231Cac.LIZIZ;
            Integer num = concurrentHashMap.get(str);
            if (num == null) {
                concurrentHashMap.put(str, 1);
            } else {
                concurrentHashMap.put(str, Integer.valueOf(num.intValue() + 1));
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (C2237231Cac.LIZLLL == 0) {
                C2237231Cac.LIZLLL = jUptimeMillis;
            } else {
                long j = jUptimeMillis - C2237231Cac.LIZLLL;
                if (j >= c2237261Caf.LIZ()) {
                    int i = (int) (c2237261Caf.LIZJ * (j / 60000.0f));
                    HashMap map = new HashMap();
                    for (Map.Entry<String, Integer> entry : concurrentHashMap.entrySet()) {
                        if (entry.getValue().intValue() >= i) {
                            C2237231Cac.LIZJ.put(entry.getKey(), Boolean.TRUE);
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                    C2237231Cac.LIZIZ.clear();
                    C2237231Cac.LIZLLL = SystemClock.uptimeMillis();
                    for (Map.Entry entry2 : map.entrySet()) {
                        Object key = entry2.getKey();
                        JSONObject jSONObject5 = new JSONObject();
                        try {
                            jSONObject5.put("type", "trace_too_frequent");
                            jSONObject5.put("event_type", key);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.co.mon.tra2.fre23", "cat", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        int iIntValue = ((Integer) entry2.getValue()).intValue();
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            jSONObject6.put("count_per_minute", iIntValue);
                        } catch (JSONException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.co.mon.tra2.fre23", "met3", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        LiveTracingMonitor.LJII("ttlive_trace_metrics", jSONObject5, jSONObject6, new JSONObject());
                    }
                }
            }
        }
        InterfaceC2237251Cae interfaceC2237251Cae = LIZIZ;
        if (interfaceC2237251Cae == null) {
            return;
        }
        TraceMonitorConfig config = interfaceC2237251Cae.getConfig();
        if (!config.getEnable()) {
            return;
        }
        C2237221Cab c2237221CabLIZ = interfaceC2237251Cae.LIZ();
        if (c2237221CabLIZ != null) {
            c2237221CabLIZ.LIZ(c2237351Cao);
        }
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        C460901k4.LIZ(jSONObject4, "timestamp", Long.valueOf(System.currentTimeMillis()));
        C2237181CaX c2237181CaX = new C2237181CaX(c2237351Cao, jSONObject, jSONObject2, jSONObject4);
        C2237161CaV c2237161CaV = LIZJ;
        if (c2237161CaV != null && !c2237161CaV.LIZIZ(c2237181CaX, interfaceC2237251Cae)) {
            return;
        }
        interfaceC2237251Cae.LIZJ();
        if (LIZ(c2237181CaX)) {
            return;
        }
        int uploadStrategy = config.getUploadStrategy();
        List<C2237181CaX> list = null;
        if (uploadStrategy != 0) {
            if (uploadStrategy == 1) {
                C2237051CaK batchConfig = config.getBatchConfig();
                C2237061CaL batchConfigV2 = config.getBatchConfigV2();
                if ((LJI != 1 || !LJIIJJI) && LIZLLL() > 0) {
                    synchronized (LIZLLL) {
                        if (LJI != 1 || !LJIIJJI) {
                            INSTANCE.getClass();
                            if (LIZLLL() > 0) {
                                ALogger.i("TraceClientMonitor", "switch from REAL_TIME to BATCH");
                                LJI = 1;
                                int iLIZLLL = LIZLLL();
                                TransmitHandler transmitHandler = LJIIIIZZ;
                                if (transmitHandler != null) {
                                    transmitHandler.postDelayed(new Runnable() { // from class: X.14TR
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            TraceMonitor.INSTANCE.getClass();
                                            TraceMonitor.LJIIIIZZ();
                                        }
                                    }, iLIZLLL * 1000);
                                }
                                LJIIJJI = true;
                            }
                        }
                    }
                }
                synchronized (LIZLLL) {
                    ((ArrayList) LJ).add(c2237181CaX);
                    INSTANCE.getClass();
                    if (LJ().getUploadRouteStrategy() == 0) {
                        int size = ((ArrayList) LJ).size();
                        if (batchConfig != null) {
                            iLIZ = batchConfig.LIZ();
                        } else {
                            iLIZ = 0;
                        }
                        if (size >= iLIZ) {
                            list = LJ;
                            LJ = new ArrayList();
                            LJIIL = System.currentTimeMillis();
                        }
                    } else {
                        int i2 = LJFF;
                        if (batchConfigV2 != null) {
                            iLIZIZ = batchConfigV2.LIZIZ();
                        } else {
                            iLIZIZ = 0;
                        }
                        if (i2 >= iLIZIZ) {
                            list = LJ;
                            LJ = new ArrayList();
                            LJIIL = System.currentTimeMillis();
                            ALogger.i("TraceClientMonitor", "batch send trace data");
                        }
                    }
                }
                if (list != null && (!list.isEmpty())) {
                    LJFF = 0;
                    interfaceC2237251Cae.LIZIZ().LIZ(list);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("batch send ");
                    sb.append(list.size());
                    sb.append(" events");
                    ALogger.i("TraceClientMonitor", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            return;
        }
        if (LJI == 1) {
            synchronized (LIZLLL) {
                if (LJI == 1) {
                    ALogger.i("TraceClientMonitor", "switch from BATCH to REAL_TIME");
                    TransmitHandler transmitHandler2 = LJIIIIZZ;
                    if (transmitHandler2 != null) {
                        QmiHandler.removeCallbacksAndMessages2(transmitHandler2, null);
                    }
                    list = LJ;
                    LJ = new ArrayList();
                    LJIIL = System.currentTimeMillis();
                    LJI = 0;
                }
            }
            if (list != null && (!list.isEmpty())) {
                interfaceC2237251Cae.LIZIZ().LIZ(list);
            }
        }
        interfaceC2237251Cae.LIZIZ().LIZ(CollectionsKt__CollectionsJVMKt.listOf(c2237181CaX));
    }
}
