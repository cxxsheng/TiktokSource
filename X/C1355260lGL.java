package X;

import com.bytedance.geckox.GeckoClient;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0lGL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355260lGL {
    public final HashMap<String, Map<String, GeckoClient>> LIZ = new HashMap<>();

    public final void LIZ(String str, String str2, GeckoClient geckoClient) {
        synchronized (this.LIZ) {
            Map<String, GeckoClient> linkedHashMap = this.LIZ.get(str2);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(str, geckoClient);
            this.LIZ.put(str2, linkedHashMap);
        }
    }
}
