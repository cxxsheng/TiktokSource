package X;

import Y.AComparatorS55S0000000_1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.PackConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C796002x1 implements PackConfigProvider {
    public static final List<SequenceConfig> LIZIZ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.PackConfigProvider
    public final List<SequenceConfig> getConfigs() {
        return LIZIZ;
    }

    static {
        PackConfigProvider.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_pack_PackConfigProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_pack_PackConfigProvider(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_pack_PackConfigProvider, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_pack_PackConfigProvider.iterator();
        while (it.hasNext()) {
            ((ArrayList) LIZIZ).addAll(((PackConfigProvider) it.next()).getConfigs());
        }
        CollectionsKt___CollectionsKt.sortedWith(LIZIZ, new AComparatorS55S0000000_1(21));
    }
}
