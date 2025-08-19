package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.02FS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FS {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{20002, 3, 13057});
    public static final Map<Integer, Class<IFeedAnchorFrameworkService>> LIZIZ;
    public static final ConcurrentHashMap<Integer, IFeedAnchorFrameworkService> LIZJ;

    static {
        ServiceManager.get();
        Set<IFeedAnchorFrameworkService> setCom_ss_android_ugc_aweme_feed_anchor_framework_service_IFeedAnchorFrameworkService = MonsterSingleTon.com_ss_android_ugc_aweme_feed_anchor_framework_service_IFeedAnchorFrameworkService(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_anchor_framework_service_IFeedAnchorFrameworkService, "getServices(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setCom_ss_android_ugc_aweme_feed_anchor_framework_service_IFeedAnchorFrameworkService, 10)), 16));
        for (IFeedAnchorFrameworkService iFeedAnchorFrameworkService : setCom_ss_android_ugc_aweme_feed_anchor_framework_service_IFeedAnchorFrameworkService) {
            Pair pair = TuplesKt.to(Integer.valueOf(iFeedAnchorFrameworkService.LIZ()), iFeedAnchorFrameworkService.getClass());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        LIZIZ = linkedHashMap;
        LIZJ = new ConcurrentHashMap<>();
    }

    public static IFeedAnchorFrameworkService LIZ(int i) {
        IFeedAnchorFrameworkService iFeedAnchorFrameworkService;
        try {
            if (LIZ.contains(Integer.valueOf(i))) {
                Class cls = (Class) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(i));
                if (cls == null) {
                    return null;
                }
                return (IFeedAnchorFrameworkService) cls.newInstance();
            }
            ConcurrentHashMap<Integer, IFeedAnchorFrameworkService> concurrentHashMap = LIZJ;
            if (!concurrentHashMap.containsKey(Integer.valueOf(i))) {
                Class cls2 = (Class) ((LinkedHashMap) LIZIZ).get(Integer.valueOf(i));
                if (cls2 != null && (iFeedAnchorFrameworkService = (IFeedAnchorFrameworkService) cls2.newInstance()) != null) {
                    concurrentHashMap.put(Integer.valueOf(i), iFeedAnchorFrameworkService);
                }
            }
            return concurrentHashMap.get(Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.fee200", "ganc", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            C21641219fz.LIZJ("[getAnchor Exception]", e);
            return null;
        }
    }
}
