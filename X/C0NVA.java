package X;

import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NVA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NVA {
    public static final Map<String, Object> LIZ(ECShopABSettings eCShopABSettings, ECStoreParam params) {
        Intrinsics.checkNotNullParameter(eCShopABSettings, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Object> mapLIZJ = eCShopABSettings.LIZJ();
        if (params.isCroppedStyle()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((ConcurrentHashMap) mapLIZJ).entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "ec_shop_live_tab")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return linkedHashMap;
        }
        return mapLIZJ;
    }
}
