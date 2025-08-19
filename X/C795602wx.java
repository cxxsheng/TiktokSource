package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.global.GlobalFeatureProviderService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C795602wx {
    public static final ConcurrentHashMap<String, AbstractC8145030a> LIZ = new ConcurrentHashMap<>();

    static {
        GlobalFeatureProviderService.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_business_global_GlobalFeatureProviderService = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_business_global_GlobalFeatureProviderService(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_business_global_GlobalFeatureProviderService, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_business_global_GlobalFeatureProviderService.iterator();
        while (it.hasNext()) {
            LIZ.putAll(((GlobalFeatureProviderService) it.next()).LIZ());
        }
    }
}
