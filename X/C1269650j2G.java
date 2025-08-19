package X;

import android.os.Debug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0j2G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269650j2G {
    public static C699210ROa LIZ() {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            Map<String, String> memoryStats = memoryInfo.getMemoryStats();
            return new C699210ROa(LIZIZ(memoryStats.get("summary.java-heap")), LIZIZ(memoryStats.get("summary.native-heap")), LIZIZ(memoryStats.get("summary.graphics")), LIZIZ(memoryStats.get("summary.total-pss")));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pe.mon.mem.mem8", "gdemem2i", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDebugMemoryInfo failed! errorMsg = ");
            sb.append(th.getMessage());
            ToolsLogUtil.e(genericTemplatePerfOpt, StringBuilderCache.release(sb));
            return null;
        }
    }

    public static long LIZIZ(String str) {
        long jLongValue;
        Long longOrNull;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        return jLongValue / 1024;
    }
}
