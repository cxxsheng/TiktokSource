package X;

import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526980pjJ {
    public final ConcurrentHashMap<String, Double> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>();
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public Map<String, Long> LIZLLL = new LinkedHashMap();
    public String LJ = "";

    public final void LIZ(String sessionId, String stepName, double d) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stepName);
        sb.append("  recordCpu cpurate: ");
        sb.append(d);
        bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "CpuMemoryPerfMetric", LogLevel.I);
        this.LIZ.put(stepName, Double.valueOf(d));
    }

    public final void LIZIZ(long j, String sessionId, String stepName) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stepName);
        sb.append("  recordMemroy memory: ");
        sb.append(j);
        bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "CpuMemoryPerfMetric", LogLevel.I);
        this.LIZIZ.put(stepName, Long.valueOf(j));
    }
}
