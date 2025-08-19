package com.bytedance.android.live.broadcast.monitor;

import X.C1431860nFt;
import X.C1435400nLb;
import X.C2359291HGy;
import X.C638610OuW;
import X.C638620OuX;
import X.InterfaceC631720OjP;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_CORE_PERFORMANCE_CALLBACK_LOG;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.service.IPushStreamDataManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class AnchorPerformanceMonitor {
    public static final /* synthetic */ int LJI = 0;
    public final InterfaceC639450Ovs LIZ;
    public final LiveMode LIZIZ;
    public final List<InterfaceC631720OjP> LIZJ;
    public final long LIZLLL;
    public final CompositeDisposable LJ;
    public boolean LJFF;

    public final void LIZ() {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C638610OuW.class).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 31), 17)), this.LJ);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C638620OuX.class).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 32), 17)), this.LJ);
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        long interval = LIVE_CORE_PERFORMANCE_CALLBACK_LOG.INSTANCE.getValue().getInterval();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        RxUtilKt.LIZIZ(ObservableCompat.LIZ(0L, interval, timeUnit).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 33), 17)), this.LJ);
    }

    public final void LIZIZ(int i) {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("report_action", String.valueOf(i));
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC631720OjP) it.next()).LIZ(linkedHashMap);
        }
        String str = this.LIZIZ.sceneName;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, str);
        linkedHashMap.put("stage", "video_stream_pipline");
        linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.LIZLLL));
        List<String> list = LiveEffectContext.LJII;
        List<Sticker> currentSticker = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZJ);
        if (!currentSticker.isEmpty()) {
            linkedHashMap.put("effect_id", currentSticker.get(0).getEffectId());
            String name = currentSticker.get(0).getName();
            if (name != null) {
                str2 = name;
            }
            linkedHashMap.put("effect_name", str2);
        }
        AnchorVideoResolutionManager.LIZ.getClass();
        linkedHashMap.put("resolution", AnchorVideoResolutionManager.LJII);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_perf_monitor", linkedHashMap, Room.class);
        this.LJFF = false;
    }

    public AnchorPerformanceMonitor(final InterfaceC639450Ovs iLiveStream, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(iLiveStream, "iLiveStream");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        this.LIZ = iLiveStream;
        this.LIZIZ = liveMode;
        ArrayList arrayList = new ArrayList();
        this.LIZJ = arrayList;
        this.LIZLLL = System.currentTimeMillis();
        this.LJ = new CompositeDisposable();
        arrayList.add(new InterfaceC631720OjP() { // from class: X.0OjN
            @Override // X.InterfaceC631720OjP
            public final void LIZ(Map<String, String> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                try {
                    IPushStreamDataManager iPushStreamDataManager = (IPushStreamDataManager) ServiceManager.getService(IPushStreamDataManager.class);
                    Set<String> setKeySet = LIVE_CORE_PERFORMANCE_CALLBACK_LOG.INSTANCE.getValue().getEffectList().keySet();
                    if (!setKeySet.isEmpty()) {
                        Intrinsics.checkNotNull(iPushStreamDataManager);
                        Map<String, Double> effectInfo = iPushStreamDataManager.getEffectInfo();
                        if (effectInfo != null) {
                            for (Map.Entry<String, Double> entry : effectInfo.entrySet()) {
                                map.put(entry.getKey(), entry.getValue().toString());
                            }
                        }
                        JSONObject jSONObject = new JSONObject(iPushStreamDataManager.getEffectParams());
                        for (String str : setKeySet) {
                            if (jSONObject.has(str)) {
                                map.put(str, jSONObject.get(str).toString());
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mon.eff23", "ui", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("EffectPerformance", e);
                }
            }
        });
        arrayList.add(new InterfaceC631720OjP(iLiveStream) { // from class: X.0OjQ
            public final InterfaceC639450Ovs LIZ;

            {
                Intrinsics.checkNotNullParameter(iLiveStream, "iLiveStream");
                this.LIZ = iLiveStream;
            }

            @Override // X.InterfaceC631720OjP
            public final void LIZ(Map<String, String> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                Map<String, Double> mapLIZ = this.LIZ.LIZ();
                if (mapLIZ != null) {
                    for (Map.Entry<String, Double> entry : mapLIZ.entrySet()) {
                        map.put(entry.getKey(), entry.getValue().toString());
                    }
                }
            }
        });
        arrayList.add(new InterfaceC631720OjP() { // from class: X.0OuY
            @Override // X.InterfaceC631720OjP
            public final void LIZ(Map<String, String> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    map.put("cpu_rate", String.valueOf(iPerformanceManager.getCpuRate()));
                    map.put("gpu_rate", String.valueOf(iPerformanceManager.getGpuUsed()));
                    map.put("battery_level", String.valueOf(iPerformanceManager.getBatteryLevel()));
                    map.put("net_quality", String.valueOf(iPerformanceManager.getNetQuality()));
                    map.put("battery_state_android", String.valueOf(iPerformanceManager.getBatteryChange()));
                    map.put("temperature_android", String.valueOf(iPerformanceManager.getTemperature()));
                    map.put("mem_summary_native_heap", String.valueOf(iPerformanceManager.getNativeHeapSum()));
                    map.put("mem_summary_java_heap", String.valueOf(iPerformanceManager.getJavaHeapSum()));
                    map.put("mem_pss_total", String.valueOf(iPerformanceManager.getPssTotal()));
                }
            }
        });
    }
}
