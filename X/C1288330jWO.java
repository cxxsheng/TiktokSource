package X;

import android.os.SystemClock;
import android.view.Window;
import com.bytedance.android.livesdkapi.model.LiveFpsCloseSlardarConfig;
import com.bytedance.apm.perf.PerfCollectUtils;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.apm6.cpu.ApmCpuManager;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.monitor.collector.PerfMonitorManager;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0jWO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288330jWO extends C1288400jWV {
    public LiveFpsCloseSlardarConfig c;
    public double k;
    public InterfaceC1288380jWT l;
    public final FpsTracer a = new FpsTracer("live_frs_tracer", true);
    public final Map<String, FpsTracer> b = new ConcurrentHashMap();
    public boolean d = false;
    public boolean e = false;
    public boolean f = false;
    public final Map<String, Long> g = new ConcurrentHashMap();
    public final Map<String, C1288360jWR> h = new ConcurrentHashMap();
    public final C1288370jWS i = new FpsTracer.IFPSCallBack() { // from class: X.0jWS
        @Override // com.bytedance.apm.trace.fps.FpsTracer.IFPSCallBack
        public final void fpsCallBack(double d) {
            this.LIZ.k = d;
        }
    };
    public final C1288350jWQ j = new FpsTracer.IDropFrameCallback() { // from class: X.0jWQ
        @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
        public final void LIZ(JSONObject jSONObject) {
            C1288330jWO c1288330jWO = this.LIZ;
            c1288330jWO.getClass();
            InterfaceC1288380jWT interfaceC1288380jWT = c1288330jWO.l;
            if (interfaceC1288380jWT != null) {
                interfaceC1288380jWT.LIZ(c1288330jWO.k, jSONObject);
                c1288330jWO.k = 0.0d;
            }
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, FpsTracer> f3130m = new ConcurrentHashMap();
    public final Map<String, C1288340jWP> n = new ConcurrentHashMap();

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void initGpuMonitor() {
        GraphicsMonitor.init();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void stopGpuMonitor() {
        GraphicsMonitor.stop();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final double getGpuUsage() {
        return GraphicsMonitor.getByteGpu();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final float getTemperature() {
        return C0H0H.LIZ.LIZLLL;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void startGpuMonitor() {
        GraphicsMonitor.start(this.f);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final Map<String, String> getCacheInfo() {
        return LiveHostOuterService.LJ().getCacheInfo();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void startFpsTracer() {
        if (this.e) {
            return;
        }
        this.a.start();
        this.a.setIFPSCallBack(this.i);
        this.a.setDropFrameCallback(this.j);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final Map<String, Double> getCpuRate() {
        HashMap map = new HashMap();
        C437200GyR currentWatsonCpuRate = ApmCpuManager.getInstance().getCurrentWatsonCpuRate();
        if (currentWatsonCpuRate != null) {
            map.put("cpu_rate", Double.valueOf(currentWatsonCpuRate.LIZ));
            map.put("cpu_speed", Double.valueOf(currentWatsonCpuRate.LIZIZ));
        }
        return map;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final Map<String, Double> getInstantCpuRate() throws InterruptedException {
        HashMap map = new HashMap();
        C437200GyR currentCpuRateNew = ApmCpuManager.getInstance().getCurrentCpuRateNew();
        if (currentCpuRateNew != null) {
            map.put("cpu_rate", Double.valueOf(currentCpuRateNew.LIZ));
            map.put("cpu_speed", Double.valueOf(currentCpuRateNew.LIZIZ));
        }
        return map;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final Map<String, Long> getSceneCpuTime() {
        HashMap map = new HashMap();
        int cpuCoreNum = CommonMonitorUtil.getCpuCoreNum();
        if (cpuCoreNum > 0) {
            map.put("cpu_time_app", Long.valueOf(PerfMonitorManager.getInstance().dumpAppCPUTime()));
            map.put("cpu_time_sys", Long.valueOf(PerfMonitorManager.getInstance().dumpTotalCPUTimeByTimeInStat(cpuCoreNum)));
        }
        return map;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final Map<String, Long> getMemory() {
        HashMap map = new HashMap();
        MemoryInfo memory = PerfCollectUtils.getMemory(AppContextManager.INSTANCE.getApplicationContext());
        if (memory != null) {
            map.put("mem_java_max", Long.valueOf(Runtime.getRuntime().maxMemory()));
            map.put("mem_java_total", Long.valueOf(memory.javaTotalMemory));
            map.put("mem_java_free", Long.valueOf(memory.javaFreeMemory));
            map.put("mem_java_used", Long.valueOf(memory.javaUsedMemory));
            map.put("mem_pss_dalvik", Long.valueOf(memory.pssDalvik));
            map.put("mem_pss_native", Long.valueOf(memory.pssNative));
            map.put("mem_pss_total", Long.valueOf(memory.pssTotal));
            map.put("mem_graphics", Long.valueOf(memory.graphics));
            map.put("mem_vmsize", Long.valueOf(memory.vmSize));
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0061  */
    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            r4 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZ
            java.lang.Class<X.0a5L> r0 = X.InterfaceC925600a5L.class
            X.0698 r3 = com.ss.android.ugc.aweme.base.common.ServiceCache.LIZIZ(r0)
            X.0a5L r3 = (X.InterfaceC925600a5L) r3
            r2 = 1
            if (r3 == 0) goto L61
            com.bytedance.android.livesdkapi.model.LiveFpsCloseSlardarConfig r1 = new com.bytedance.android.livesdkapi.model.LiveFpsCloseSlardarConfig
            r1.<init>()
            java.lang.String r0 = "live_performance_fps_monitor_close_slardar"
            java.lang.Object r0 = r3.getLiveSettingValue(r0, r1)
            com.bytedance.android.livesdkapi.model.LiveFpsCloseSlardarConfig r0 = (com.bytedance.android.livesdkapi.model.LiveFpsCloseSlardarConfig) r0
            r4.c = r0
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L27
            com.bytedance.apm.trace.fps.FpsTracer r0 = r4.a
            r0.setStopReport(r2)
        L27:
            java.lang.String r1 = "live_performance_bytegpu_opt"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r3.getLiveSettingValue(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4.f = r0
            java.lang.String r1 = "live_performance_release_fps_tracer_opt"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r3.getLiveSettingValue(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L61
            r0 = 1
        L48:
            r4.d = r0
            if (r3 == 0) goto L5f
            java.lang.String r1 = "live_performance_close_all_fps_tracer"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r3.getLiveSettingValue(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L5f
        L5c:
            r4.e = r2
            return
        L5f:
            r2 = 0
            goto L5c
        L61:
            r0 = 0
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1288330jWO.init():void");
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void startFpsTracer(String str) {
        startFpsTracer(str, null);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void removeFpsTracer(String str) {
        if (this.e) {
            return;
        }
        FpsTracer fpsTracer = (FpsTracer) ((ConcurrentHashMap) this.f3130m).remove(str);
        if (fpsTracer != null && this.d) {
            fpsTracer.stop();
        }
        ((ConcurrentHashMap) this.n).remove(str);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void stopFpsTracer(InterfaceC1288380jWT interfaceC1288380jWT) {
        if (this.e) {
            if (interfaceC1288380jWT != null) {
                interfaceC1288380jWT.LIZ(-1.0d, new JSONObject());
            }
        } else {
            this.l = interfaceC1288380jWT;
            this.a.stop();
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void startBlockTracer(String str) {
        if (this.e || str == null) {
            return;
        }
        FpsTracer fpsTracer = (FpsTracer) ((ConcurrentHashMap) this.b).get(str);
        C1288360jWR c1288360jWR = (C1288360jWR) ((ConcurrentHashMap) this.h).get(str);
        if (fpsTracer == null) {
            fpsTracer = new FpsTracer(str);
            ((ConcurrentHashMap) this.b).put(str, fpsTracer);
        }
        if (c1288360jWR == null) {
            c1288360jWR = new C1288360jWR();
            ((ConcurrentHashMap) this.h).put(str, c1288360jWR);
        }
        fpsTracer.setIBlockTimeCallBack(c1288360jWR);
        ((ConcurrentHashMap) this.g).put(str, Long.valueOf(SystemClock.elapsedRealtime()));
        fpsTracer.start();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void startFpsTracer(String str, Window window) {
        List<String> listLIZIZ;
        if (!this.e && str != null && !((ConcurrentHashMap) this.f3130m).containsKey(str)) {
            FpsTracer fpsTracer = new FpsTracer(str);
            C1288340jWP c1288340jWP = new C1288340jWP();
            c1288340jWP.LIZLLL = SystemClock.elapsedRealtime();
            fpsTracer.setIBlockTimeCallBack(c1288340jWP);
            fpsTracer.setDropFrameCallback(c1288340jWP);
            fpsTracer.setIFPSCallBack(c1288340jWP);
            if (window != null) {
                fpsTracer.setWindow(window);
            }
            LiveFpsCloseSlardarConfig liveFpsCloseSlardarConfig = this.c;
            if (liveFpsCloseSlardarConfig != null && liveFpsCloseSlardarConfig.LIZ() && (listLIZIZ = this.c.LIZIZ()) != null && !listLIZIZ.isEmpty() && listLIZIZ.contains(str)) {
                fpsTracer.setStopReport(true);
            }
            ((ConcurrentHashMap) this.f3130m).put(str, fpsTracer);
            ((ConcurrentHashMap) this.n).put(str, c1288340jWP);
            fpsTracer.start();
        }
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void stopBlockTracer(String str, InterfaceC1288390jWU interfaceC1288390jWU) {
        if (this.e) {
            if (interfaceC1288390jWU != null) {
                interfaceC1288390jWU.LIZIZ(-1, -1L, -1L);
                return;
            }
            return;
        }
        if (interfaceC1288390jWU == null) {
            return;
        }
        if (str == null) {
            interfaceC1288390jWU.LIZIZ(-1, -1L, -1L);
            return;
        }
        FpsTracer fpsTracer = (FpsTracer) ((ConcurrentHashMap) this.b).get(str);
        Long l = (Long) ((ConcurrentHashMap) this.g).get(str);
        C1288360jWR c1288360jWR = (C1288360jWR) ((ConcurrentHashMap) this.h).get(str);
        ((ConcurrentHashMap) this.g).remove(str);
        if (fpsTracer != null && l != null && c1288360jWR != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
            c1288360jWR.LIZ = interfaceC1288390jWU;
            c1288360jWR.LIZIZ = jElapsedRealtime;
            fpsTracer.stop();
            return;
        }
        interfaceC1288390jWU.LIZIZ(-1, -1L, -1L);
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor
    public final void stopFpsTracer(String str, InterfaceC1288380jWT interfaceC1288380jWT, InterfaceC1288390jWU interfaceC1288390jWU) {
        if (this.e) {
            if (interfaceC1288380jWT != null) {
                interfaceC1288380jWT.LIZ(-1.0d, new JSONObject());
            }
            if (interfaceC1288390jWU != null) {
                interfaceC1288390jWU.LIZIZ(-1, -1L, -1L);
                return;
            }
            return;
        }
        FpsTracer fpsTracer = (FpsTracer) ((ConcurrentHashMap) this.f3130m).get(str);
        C1288340jWP c1288340jWP = (C1288340jWP) ((ConcurrentHashMap) this.n).get(str);
        if (str != null && fpsTracer != null && c1288340jWP != null) {
            c1288340jWP.LJ = SystemClock.elapsedRealtime();
            c1288340jWP.LIZ = interfaceC1288380jWT;
            c1288340jWP.LIZIZ = interfaceC1288390jWU;
            fpsTracer.stop();
            return;
        }
        if (interfaceC1288380jWT != null) {
            interfaceC1288380jWT.LIZ(-1.0d, null);
        }
        if (interfaceC1288390jWU != null) {
            interfaceC1288390jWU.LIZIZ(-1, -1L, -1L);
        }
    }
}
