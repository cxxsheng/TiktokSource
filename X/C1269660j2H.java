package X;

import android.os.Debug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.Map;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0j2H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269660j2H {
    public static C1269680j2J LIZ() {
        try {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            Map<String, String> memoryStats = memoryInfo.getMemoryStats();
            return new C1269680j2J(LIZJ(memoryStats.get("summary.java-heap")), LIZJ(memoryStats.get("summary.native-heap")), LIZJ(memoryStats.get("summary.graphics")), LIZJ(memoryStats.get("summary.total-pss")));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.eff.ut.mem8", "gdemem2i", "java/lang/Throwable", ProfileManager.VERSION);
            ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDebugMemoryInfo failed! errorMsg = ");
            sb.append(th.getMessage());
            ToolsLogUtil.e(genericTemplatePerfOpt, StringBuilderCache.release(sb));
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0037 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZIZ() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1269660j2H.LIZIZ():kotlin.Pair");
    }

    public static long LIZJ(String str) {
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
