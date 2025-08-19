package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.ProcessedFeatureConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.process.ProcessedFeatureProviderConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.ProcessedFeatureProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03QJ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03QJ {
    public static final Map<String, C03QL> LIZ = new LinkedHashMap();

    static {
        ProcessedFeatureConfigProvider.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_process_ProcessedFeatureConfigProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_process_ProcessedFeatureConfigProvider(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_process_ProcessedFeatureConfigProvider, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_process_ProcessedFeatureConfigProvider.iterator();
        while (it.hasNext()) {
            for (ProcessedFeatureProviderConfig processedFeatureProviderConfig : ((ProcessedFeatureConfigProvider) it.next()).getConfigs()) {
                if (processedFeatureProviderConfig.getFeatureOperator() != null) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
                    C03QL c03ql = (C03QL) linkedHashMap.get(processedFeatureProviderConfig.getFromFeatureKey());
                    if (c03ql == null) {
                        c03ql = new C03QL();
                        linkedHashMap.put(processedFeatureProviderConfig.getFromFeatureKey(), c03ql);
                    }
                    c03ql.LIZ.add(new ProcessedFeatureProvider(processedFeatureProviderConfig));
                }
            }
        }
    }
}
