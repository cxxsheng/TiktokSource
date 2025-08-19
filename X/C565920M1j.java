package X;

import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPerformanceOptSetting;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565920M1j {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final int i, final String bizType, final boolean z) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        if (LiveTabPerformanceOptSetting.LIZ(512)) {
            Task.call(new Callable() { // from class: X.02IX
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("is_hit", z ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("view_type", i);
                    eventMapBuilderNewBuilder.appendParam("biz_type", bizType);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("live_tab_view_holder_hit_rate_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabViewCacheMonitor", "com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabViewCacheMonitor$monitor$1", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            }, Task.BACKGROUND_EXECUTOR);
        }
    }
}
