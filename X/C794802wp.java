package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureProviderConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02wp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C794802wp implements LogFeatureConfigProvider {
    public static final List<LogFeatureProviderConfig> LIZIZ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogFeatureConfigProvider
    public final List<LogFeatureProviderConfig> getConfigs() {
        return LIZIZ;
    }

    static {
        LogFeatureConfigProvider.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_provider_LogFeatureConfigProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_provider_LogFeatureConfigProvider(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_provider_LogFeatureConfigProvider, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_provider_LogFeatureConfigProvider.iterator();
        while (it.hasNext()) {
            ((ArrayList) LIZIZ).addAll(((LogFeatureConfigProvider) it.next()).getConfigs());
        }
    }
}
