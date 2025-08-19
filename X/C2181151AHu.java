package X;

import com.bytedance.ies.ugc.aweme.learning.model.ExternalFlowType;
import com.bytedance.ies.ugc.aweme.learning.model.FlowType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181151AHu {
    public static boolean LIZ;

    public static void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2181171AHw c2181171AHwLIZ = C2181181AHx.LIZ("learning_feed_request_time");
        if (c2181171AHwLIZ != null) {
            String identifier = c2181171AHwLIZ.LIZIZ;
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            C2076307y2.LIZ.put(identifier, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static void LIZIZ(C1AHU request, int i) {
        int i2;
        C2181171AHw c2181171AHwLIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlowType flowType = request.LIZIZ;
        FlowType flowType2 = FlowType.INTERNAL;
        if (flowType == flowType2 && request.LJ) {
            Map<String, Long> map = C2076307y2.LIZ;
            Long l = (Long) ((LinkedHashMap) map).get("first_request_start_time");
            if (l != null) {
                long jLongValue = l.longValue();
                if (jLongValue > 0) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("event_type", "related_video_first_request");
                    eventMapBuilderNewBuilder.appendParam("cost_time", jCurrentTimeMillis - jLongValue);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("detail_feed_performance_statistics", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.learning.utils.mob.performance.MobLearningPerformanceUtils", "com.bytedance.ies.ugc.aweme.learning.utils.mob.performance.MobLearningPerformanceUtils", "mobOnResultReturn", "(Lcom/bytedance/ies/ugc/aweme/learning/model/FeedLearningRequest;I)V", "0");
                    map.put("first_request_start_time", -1L);
                }
            }
        }
        if (request.LJFF == ExternalFlowType.CARD_LIST && (c2181171AHwLIZ = C2181181AHx.LIZ("learning_feed_init_complete")) != null) {
            c2181171AHwLIZ.LIZLLL = request.LJFF.getType();
            c2181171AHwLIZ.LIZIZ(jCurrentTimeMillis);
            c2181171AHwLIZ.LIZJ();
        }
        C2181171AHw c2181171AHwLIZ2 = C2181181AHx.LIZ("learning_feed_request_time");
        if (c2181171AHwLIZ2 != null) {
            c2181171AHwLIZ2.LIZLLL = request.LJFF.getType();
            c2181171AHwLIZ2.LJ = request.LIZ.getType();
            c2181171AHwLIZ2.LJFF = i;
            c2181171AHwLIZ2.LJI = request.LIZIZ.getType();
            if (request.LIZIZ != flowType2 ? LIZ : request.LJ) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            c2181171AHwLIZ2.LJII = i2;
            c2181171AHwLIZ2.LIZIZ(jCurrentTimeMillis);
            c2181171AHwLIZ2.LIZJ();
        }
        LIZ = false;
    }
}
