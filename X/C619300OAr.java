package X;

import com.bytedance.geckox.GeckoClient;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619300OAr {
    public final HashMap<String, Map<String, GeckoClient>> LIZ = new HashMap<>();

    public final void LIZ(String accessKey, String bid, GeckoClient geckoClient) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(bid, "bid");
        synchronized (this.LIZ) {
            Map<String, GeckoClient> linkedHashMap = this.LIZ.get(bid);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(accessKey, geckoClient);
            this.LIZ.put(bid, linkedHashMap);
        }
    }
}
