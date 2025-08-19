package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfigProvider;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02x8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C796702x8 implements FreeRideApiConfigProvider {
    public static final Map<String, FreeRideApiConfig> LIZIZ = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfigProvider
    public final Map<String, FreeRideApiConfig> getConfigs() {
        return LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String paramsKey;
        String url;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FreeRideApiConfigProvider.LIZ.getClass();
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_net_FreeRideApiConfigProvider = MonsterSingleTon.com_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_net_FreeRideApiConfigProvider(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_net_FreeRideApiConfigProvider, "getServices(...)");
        Iterator it = setCom_ss_android_ugc_aweme_feed_plato_business_experience_v2sequence_core_net_FreeRideApiConfigProvider.iterator();
        while (it.hasNext()) {
            linkedHashMap.putAll(((FreeRideApiConfigProvider) it.next()).getConfigs());
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String url2 = ((FreeRideApiConfig) entry.getValue()).getUrl();
            if (url2 != null && !StringsKt__StringsKt.isBlank(url2) && (paramsKey = ((FreeRideApiConfig) entry.getValue()).getParamsKey()) != null && !StringsKt__StringsKt.isBlank(paramsKey) && (url = ((FreeRideApiConfig) entry.getValue()).getUrl()) != null) {
                LIZIZ.put(url, entry.getValue());
            }
        }
    }
}
