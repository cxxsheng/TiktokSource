package com.bytedance.android.live.broadcastgame.opengame.performance;

import X.C1476650oQ8;
import X.C18574079d;
import X.InterfaceC1476870oQU;
import android.os.Build;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.xiaomi.clientreport.data.Config;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;

/* loaded from: classes25.dex */
public final class OpenPlatformPerfDog implements InterfaceC1476870oQU {
    public static int LJFF;
    public static volatile boolean LJII;
    public static volatile float LJIIIIZZ;
    public static volatile float LJIIIZ;
    public static volatile int LJIIJ;
    public static volatile float LJIIJJI;
    public static volatile float LJIIL;
    public static volatile long LJIILIIL;
    public static Disposable LJIILL;
    public static final OpenPlatformPerfDog LIZ = new OpenPlatformPerfDog();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(223));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(224));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(222));
    public static final int LJ = 2;
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(225));
    public static final C18574079d LJIILJJIL = new C18574079d(C1476650oQ8.LIZ.getValue().LJFF(), 1);

    @Override // X.InterfaceC1476870oQU
    public final float LIZIZ() {
        return ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getTemperature();
    }

    @Override // X.InterfaceC1476870oQU
    public final int LIZJ() {
        return (int) ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getStreamRenderFps();
    }

    @Override // X.InterfaceC1476870oQU
    public final float getUIStallRate() {
        float uIStallRate = ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).getUIStallRate();
        if (uIStallRate < 0.0f) {
            return 0.0f;
        }
        return uIStallRate;
    }

    @Override // X.InterfaceC1476870oQU
    public final float LIZ() {
        Map<String, Long> memory;
        Long l;
        IHostPerformanceMonitor iHostPerformanceMonitor = (IHostPerformanceMonitor) LJI.getValue();
        if (iHostPerformanceMonitor != null && (memory = iHostPerformanceMonitor.getMemory()) != null && (l = memory.get("mem_pss_total")) != null) {
            return l.longValue() / Config.DEFAULT_MAX_FILE_LENGTH;
        }
        return -1.0f;
    }

    @Override // X.InterfaceC1476870oQU
    public final float LIZLLL() {
        Map<String, Double> cpuRate;
        Double d;
        double dDoubleValue;
        Map<String, Double> cpuRate2;
        Double d2;
        if (Build.VERSION.SDK_INT >= 26) {
            IHostPerformanceMonitor iHostPerformanceMonitor = (IHostPerformanceMonitor) LJI.getValue();
            if (iHostPerformanceMonitor != null && (cpuRate2 = iHostPerformanceMonitor.getCpuRate()) != null && (d2 = cpuRate2.get("cpu_speed")) != null) {
                dDoubleValue = d2.doubleValue();
            } else {
                return -1.0f;
            }
        } else {
            IHostPerformanceMonitor iHostPerformanceMonitor2 = (IHostPerformanceMonitor) LJI.getValue();
            if (iHostPerformanceMonitor2 != null && (cpuRate = iHostPerformanceMonitor2.getCpuRate()) != null && (d = cpuRate.get("cpu_rate")) != null) {
                dDoubleValue = d.doubleValue();
            } else {
                return -1.0f;
            }
        }
        return (float) dDoubleValue;
    }
}
