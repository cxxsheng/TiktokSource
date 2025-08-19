package X;

import androidx.collection.RenamedLruCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.utils.FeedAnchorState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2131108Gk {
    public static final RenamedLruCache<String, Long> LIZ = new RenamedLruCache<>(3);

    static {
        new RenamedLruCache(3);
    }

    public static void LIZ(String awemeId, FeedAnchorState state) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C2131208Gl.LIZ[state.ordinal()];
        if (i != 1) {
            long jLongValue = 0;
            if (i != 2) {
                if (i == 3) {
                    RenamedLruCache<String, Long> renamedLruCache = LIZ;
                    Long l = renamedLruCache.get(awemeId);
                    if (l != null) {
                        jLongValue = l.longValue();
                    }
                    renamedLruCache.put(awemeId, Long.valueOf(jLongValue - System.currentTimeMillis()));
                    return;
                }
                return;
            }
            RenamedLruCache<String, Long> renamedLruCache2 = LIZ;
            Long l2 = renamedLruCache2.get(awemeId);
            if (l2 != null) {
                jLongValue = l2.longValue();
            }
            renamedLruCache2.put(awemeId, Long.valueOf(System.currentTimeMillis() - jLongValue));
            return;
        }
        LIZ.put(awemeId, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LIZIZ(String awemeId, FeedAnchorState state, int i) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(state, "state");
        if (C2131208Gl.LIZ[state.ordinal()] == 4) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            RenamedLruCache<String, Long> renamedLruCache = LIZ;
            Long l = renamedLruCache.get(awemeId);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            long j = jCurrentTimeMillis - jLongValue;
            renamedLruCache.put(awemeId, Long.valueOf(j));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("awemeId", awemeId);
            eventMapBuilderNewBuilder.appendParam("bindTime", j);
            eventMapBuilderNewBuilder.appendParam("anchorType", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_anchor_bind_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.FeedAnchorDurationUtil", "com.ss.android.ugc.aweme.feed.utils.FeedAnchorDurationUtil", "tryReportTime", "(Ljava/lang/String;JI)V", "0");
        }
    }
}
