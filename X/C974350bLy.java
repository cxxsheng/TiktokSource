package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0bLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974350bLy {
    public final Map<String, Map<String, String>> LIZ = new LinkedHashMap();
    public final Map<String, Map<String, String>> LIZIZ = new LinkedHashMap();
    public final Map<NearbyPageType, Set<String>> LIZJ = new LinkedHashMap();
    public final Map<NearbyPageType, Set<String>> LIZLLL = new LinkedHashMap();
    public boolean LJ = true;

    public static void LIZ(Map map, NearbyPageType nearbyPageType, String str) {
        Set linkedHashSet;
        synchronized (map) {
            if (map.containsKey(nearbyPageType)) {
                linkedHashSet = (Set) ((LinkedHashMap) map).get(nearbyPageType);
                if (linkedHashSet != null) {
                }
            } else {
                linkedHashSet = new LinkedHashSet();
                map.put(nearbyPageType, linkedHashSet);
            }
            linkedHashSet.add(str);
        }
    }
}
