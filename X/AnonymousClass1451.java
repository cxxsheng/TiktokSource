package X;

import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.settings.MLVideoMidAdsSetting;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1451, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1451 {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static final LRUCache<String, LRUCache<String, AnonymousClass1456>> LIZIZ = new LRUCache<>(3);
    public static final LRUCache<String, LRUCache<String, C19899512mk>> LIZJ = new LRUCache<>(3);

    public static AnonymousClass1456 LIZJ(String eventType, String mainContentAid) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(mainContentAid, "mainContentAid");
        LRUCache<String, AnonymousClass1456> lRUCacheLIZIZ = LIZIZ.LIZIZ(eventType);
        if (lRUCacheLIZIZ == null) {
            return null;
        }
        AnonymousClass1456 anonymousClass1456LIZIZ = lRUCacheLIZIZ.LIZIZ(mainContentAid);
        if (anonymousClass1456LIZIZ != null && (aweme = anonymousClass1456LIZIZ.LIZ) != null) {
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            if (LIZ.contains(aid)) {
                if (lRUCacheLIZIZ != null) {
                    lRUCacheLIZIZ.LIZLLL(mainContentAid);
                }
                return null;
            }
        }
        return anonymousClass1456LIZIZ;
    }

    public static void LIZ(String eventType, String mainContentAid, AnonymousClass1456 data) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(mainContentAid, "mainContentAid");
        Intrinsics.checkNotNullParameter(data, "data");
        LRUCache<String, LRUCache<String, AnonymousClass1456>> lRUCache = LIZIZ;
        LRUCache<String, AnonymousClass1456> lRUCacheLIZIZ = lRUCache.LIZIZ(eventType);
        if (lRUCacheLIZIZ == null) {
            LRUCache<String, AnonymousClass1456> lRUCache2 = new LRUCache<>(5);
            lRUCache2.LIZJ(mainContentAid, data);
            lRUCache.LIZJ(eventType, lRUCache2);
            return;
        }
        lRUCacheLIZIZ.LIZJ(mainContentAid, data);
    }

    public static void LIZIZ(Aweme adAweme, String eventType, String mainContentAid) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(mainContentAid, "mainContentAid");
        Intrinsics.checkNotNullParameter(adAweme, "adAweme");
        long jLIZ = C1114080ezL.LIZ();
        if (jLIZ <= 0) {
            jLIZ = System.currentTimeMillis();
        }
        long jLJI = jLIZ + MLVideoMidAdsSetting.LIZ().LJI();
        LRUCache<String, LRUCache<String, C19899512mk>> lRUCache = LIZJ;
        LRUCache<String, C19899512mk> lRUCacheLIZIZ = lRUCache.LIZIZ(eventType);
        if (lRUCacheLIZIZ == null) {
            LRUCache<String, C19899512mk> lRUCache2 = new LRUCache<>(10);
            lRUCache2.LIZJ(mainContentAid, new C19899512mk(adAweme, jLJI));
            lRUCache.LIZJ(eventType, lRUCache2);
            return;
        }
        lRUCacheLIZIZ.LIZJ(mainContentAid, new C19899512mk(adAweme, jLJI));
    }
}
