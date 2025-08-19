package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfigProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C794402wl implements FreeRideConfigProvider {
    public static final List<FreeRideConfig> LIZIZ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfigProvider
    public final List<FreeRideConfig> getConfigs() {
        return LIZIZ;
    }

    static {
        FreeRideConfigProvider.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_net_FreeRideConfigProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_net_FreeRideConfigProvider(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_net_FreeRideConfigProvider, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_net_FreeRideConfigProvider.iterator();
        while (it.hasNext()) {
            ((ArrayList) LIZIZ).addAll(((FreeRideConfigProvider) it.next()).getConfigs());
        }
    }
}
