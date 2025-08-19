package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS20S2200000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC747860TFd {
    public abstract void LIZ(String str, Map<String, String> map);

    public abstract String LIZJ();

    public final void LIZIZ(String eventName, String message, Map paramsMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Intrinsics.checkNotNullParameter(message, "message");
        CreativeMonitorExperiment.LJII("av_recommend_mob_monitor", new ALambdaS20S2200000_18(eventName, (String) paramsMap, (Map<String, String>) this, (AbstractC747860TFd) message, (String) 0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event name:");
        sb.append(eventName);
        sb.append("；----》params:");
        sb.append(paramsMap);
        sb.append(", trace:");
        sb.append(Log.getStackTraceString(new Throwable()));
        CreativeMonitorExperiment.LIZIZ(4, "RecommendMob", StringBuilderCache.release(sb));
    }
}
