package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0ydX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869360ydX {
    public static final void LIZ() {
        try {
            Map<String, Integer> map = C1870400yfD.LJ;
            if (!map.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Object obj : map.entrySet()) {
                    linkedHashMap.put(((Map.Entry) obj).getKey(), String.valueOf(((Number) ((Map.Entry) obj).getValue()).intValue()));
                }
                C1870220yev.LJ();
                C1869350ydW.LIZ.LIZ("tempo2_task_run_source", linkedHashMap);
                ((LinkedHashMap) C1870400yfD.LJ).clear();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.h.AtFrontOfQueueMainSchedulerKt", "mobAndClearTempoTaskSourceMap", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
