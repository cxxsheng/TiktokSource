package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12pB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19914612pB {
    public static final C19914612pB LIZ = new C19914612pB();
    public static final ConcurrentHashMap<String, Object> LIZIZ = new ConcurrentHashMap<>();
    public static long LIZJ;

    @JvmStatic
    public static final void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("event_type", "reach_old_feed");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_reach_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "mobLastRead", "()V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZJ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("event_type", "reach_nothing");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_reach_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "mobLoadEmpty", "()V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZLLL() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("event_type", "empty_guide_show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_reach_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "com.ss.android.ugc.aweme.feed.util.FollowMobHelper", "mobRefreshEmpty", "()V", ProfileManager.VERSION);
    }

    public static void LIZ(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ.put(key, value);
    }
}
