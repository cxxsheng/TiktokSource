package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0nHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1432950nHe {
    public static boolean LIZ() {
        double cpuRate;
        long javaHeapLeave;
        double streamRealFps;
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            cpuRate = iPerformanceManager.getCpuRate();
        } else {
            cpuRate = 0.0d;
        }
        IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        long nativeHeapLeave = 0;
        if (iPerformanceManager2 != null) {
            javaHeapLeave = iPerformanceManager2.getJavaHeapLeave();
        } else {
            javaHeapLeave = 0;
        }
        IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager3 != null) {
            nativeHeapLeave = iPerformanceManager3.getNativeHeapLeave();
        }
        IPerformanceManager iPerformanceManager4 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager4 != null) {
            streamRealFps = iPerformanceManager4.getStreamRealFps();
        } else {
            streamRealFps = 0.0d;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current cpuRate=");
        sb.append(cpuRate);
        sb.append(",jMem=");
        sb.append(javaHeapLeave);
        sb.append(",nMem=");
        sb.append(nativeHeapLeave);
        sb.append(",fps=");
        sb.append(streamRealFps);
        ALogger.i("EffectPreviewHelper", StringBuilderCache.release(sb));
        C1432980nHh c1432980nHhLIZ = LiveEffectSettings.LIVE_ANCHOR_EFFECT_PREVIEW_CONFIG.getValue().LIZ();
        if (streamRealFps > 0.0d && streamRealFps < c1432980nHhLIZ.LIZ()) {
            return false;
        }
        return true;
    }
}
