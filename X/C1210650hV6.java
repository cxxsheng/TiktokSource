package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.AiTimeManagerExperiment;
import kotlin.Lazy;

/* renamed from: X.0hV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210650hV6 {
    public static long LIZ() {
        long currentTime;
        Lazy lazy = AiTimeManagerExperiment.LIZ;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                currentTime = TimeManager.inst().getCurrentTimeStamp();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((Number) lazy.getValue()).intValue());
            sb.append(" -> time = 0 use system ");
            sb.append(jCurrentTimeMillis);
            C1200500hEj.LIZIZ("AiTimeManagerWrapper", StringBuilderCache.release(sb));
            return jCurrentTimeMillis;
        }
        currentTime = com.bytedance.ies.ugc.timemanager.TimeManager.INSTANCE.getCurrentTime();
        if (currentTime != 0) {
            return currentTime;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(((Number) lazy.getValue()).intValue());
        sb2.append(" -> time = 0 use system ");
        sb2.append(jCurrentTimeMillis2);
        C1200500hEj.LIZIZ("AiTimeManagerWrapper", StringBuilderCache.release(sb2));
        return jCurrentTimeMillis2;
    }
}
