package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988360biZ {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LIZJ = new ConcurrentHashMap<>();

    public static void LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        LIZIZ.put(pageType.name(), Boolean.TRUE);
        C1002590c5W.LIZJ(pageType, "nearby_bubble_guide").storeLong("nearby_bubble_last_enter_nearby", System.currentTimeMillis());
        if (pageType == NearbyPageType.TAB_NEARBY) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setNearbyXtabCacheTitle: ");
            sb.append("");
            CrashlyticsWrapper.log("NearbyTabTitle", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZIZ;
        String strName = pageType.name();
        Boolean bool = Boolean.FALSE;
        concurrentHashMap.put(strName, bool);
        LIZ.put(pageType.name(), bool);
        LIZJ.put(pageType.name(), bool);
    }

    public static boolean LIZJ(NearbyPageType pageType) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.containsKey(pageType.name()) && (bool = concurrentHashMap.get(pageType.name())) != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
