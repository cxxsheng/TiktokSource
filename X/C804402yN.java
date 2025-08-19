package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideCombineConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideCombineConfigProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C804402yN {
    public static final Map<String, Map<String, List<FreeRideCombineConfig>>> LIZ = new LinkedHashMap();

    static {
        FreeRideApiConfig freeRideApiConfig;
        String url;
        String paramsKey;
        FreeRideCombineConfigProvider.LIZ.getClass();
        Set services = ServiceManager.get().getServices(FreeRideCombineConfigProvider.class, true);
        Intrinsics.checkNotNullExpressionValue(services, "getServices(...)");
        Iterator it = services.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, FreeRideCombineConfig> entry : ((FreeRideCombineConfigProvider) it.next()).getConfigs().entrySet()) {
                Map<String, FreeRideConfig> freeRideConfigs = entry.getValue().getFreeRideConfigs();
                if (freeRideConfigs != null && !freeRideConfigs.isEmpty() && (freeRideApiConfig = entry.getValue().getFreeRideApiConfig()) != null && (url = freeRideApiConfig.getUrl()) != null && (paramsKey = freeRideApiConfig.getParamsKey()) != null) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
                    Object linkedHashMap2 = linkedHashMap.get(url);
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap.put(url, linkedHashMap2);
                    }
                    Map map = (Map) linkedHashMap2;
                    Object arrayList = map.get(paramsKey);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(paramsKey, arrayList);
                    }
                    ((List) arrayList).add(entry.getValue());
                }
            }
        }
    }
}
