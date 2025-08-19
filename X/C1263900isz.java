package X;

import android.os.Debug;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.SCXMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0isz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263900isz {
    public static long LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.scx.ut.PerfUtils", "tlon", "java/lang/Exception", ProfileManager.VERSION);
                return 0L;
            }
        }
        return 0L;
    }

    public static long LIZ(String tag, JSONObject jSONObject) throws JSONException {
        long totalPss;
        Intrinsics.checkNotNullParameter(tag, "tag");
        System.currentTimeMillis();
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        try {
            String memoryStat = memoryInfo.getMemoryStat("summary.java-heap");
            String memoryStat2 = memoryInfo.getMemoryStat("summary.native-heap");
            String memoryStat3 = memoryInfo.getMemoryStat("summary.code");
            String memoryStat4 = memoryInfo.getMemoryStat("summary.stack");
            String memoryStat5 = memoryInfo.getMemoryStat("summary.graphics");
            String memoryStat6 = memoryInfo.getMemoryStat("summary.private-other");
            String memoryStat7 = memoryInfo.getMemoryStat("summary.system");
            String memoryStat8 = memoryInfo.getMemoryStat("summary.total-swap");
            if (jSONObject != null) {
                Intrinsics.checkNotNull(memoryStat);
                jSONObject.put("javaHeap", LIZIZ(memoryStat) * 1024);
                Intrinsics.checkNotNull(memoryStat2);
                jSONObject.put("nativeHeap", LIZIZ(memoryStat2) * 1024);
                Intrinsics.checkNotNull(memoryStat3);
                jSONObject.put("code", LIZIZ(memoryStat3) * 1024);
                Intrinsics.checkNotNull(memoryStat4);
                jSONObject.put("stack", LIZIZ(memoryStat4) * 1024);
                Intrinsics.checkNotNull(memoryStat5);
                jSONObject.put("graphics", LIZIZ(memoryStat5) * 1024);
                Intrinsics.checkNotNull(memoryStat6);
                jSONObject.put("privateOther", LIZIZ(memoryStat6) * 1024);
                Intrinsics.checkNotNull(memoryStat7);
                jSONObject.put("system", LIZIZ(memoryStat7) * 1024);
                Intrinsics.checkNotNull(memoryStat8);
                jSONObject.put("swap", LIZIZ(memoryStat8) * 1024);
            }
            Intrinsics.checkNotNull(memoryStat);
            long jLIZIZ = LIZIZ(memoryStat);
            Intrinsics.checkNotNull(memoryStat2);
            long jLIZIZ2 = jLIZIZ + LIZIZ(memoryStat2);
            Intrinsics.checkNotNull(memoryStat3);
            long jLIZIZ3 = jLIZIZ2 + LIZIZ(memoryStat3);
            Intrinsics.checkNotNull(memoryStat4);
            long jLIZIZ4 = jLIZIZ3 + LIZIZ(memoryStat4);
            Intrinsics.checkNotNull(memoryStat5);
            long jLIZIZ5 = jLIZIZ4 + LIZIZ(memoryStat5);
            Intrinsics.checkNotNull(memoryStat6);
            long jLIZIZ6 = jLIZIZ5 + LIZIZ(memoryStat6);
            Intrinsics.checkNotNull(memoryStat7);
            long jLIZIZ7 = jLIZIZ6 + LIZIZ(memoryStat7);
            Intrinsics.checkNotNull(memoryStat8);
            totalPss = jLIZIZ7 + LIZIZ(memoryStat8);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.ut.PerfUtils", "getTotalPSSMemory", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getTotalPSSMemory[");
            sb.append(tag);
            sb.append(']');
            SCXMonitor.LIZIZ(StringBuilderCache.release(sb), e);
            totalPss = memoryInfo.getTotalPss();
        }
        return totalPss * 1024;
    }
}
