package X;

import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.02IY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IY {
    public static boolean LIZ;

    public static void LIZ(final int i) {
        if (LIZ) {
            return;
        }
        LIZ = true;
        Task.call(new Callable() { // from class: X.01x3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("first_render_type", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_checkloadmore_after_first_render", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedColdStartLoadMoreDelayReporter", "com.ss.android.ugc.aweme.follow.preload.hitrate.FollowFeedColdStartLoadMoreDelayReporter$report$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }
}
