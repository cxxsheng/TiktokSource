package X;

import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C546101xo {
    public static final ConcurrentHashMap<Integer, Long> LIZ = new ConcurrentHashMap<>();

    @JvmStatic
    public static final void LIZ(final int i, final String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Task.callInBackground(new Callable() { // from class: X.01xn
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ConcurrentHashMap<Integer, Long> concurrentHashMap = C546101xo.LIZ;
                String str = scene;
                int i2 = i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str.hashCode());
                sb.append(i2);
                Long l = concurrentHashMap.get(Integer.valueOf(StringBuilderCache.release(sb).hashCode()));
                if (l != null) {
                    long j = jCurrentTimeMillis;
                    String str2 = scene;
                    long jLongValue = j - l.longValue();
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam(Scene.SCENE_SERVICE, str2);
                    eventMapBuilder.appendParam("cost", jLongValue);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("search_common_scene_cost", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.search.mob.SearchCommonCostMobEvent", "com.ss.android.ugc.aweme.search.mob.SearchCommonCostMobEvent$onSceneEnd$1", "call", "()V", "0");
                }
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(int i, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        ConcurrentHashMap<Integer, Long> concurrentHashMap = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene.hashCode());
        sb.append(i);
        concurrentHashMap.put(Integer.valueOf(StringBuilderCache.release(sb).hashCode()), lValueOf);
    }
}
