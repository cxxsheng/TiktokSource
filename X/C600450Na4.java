package X;

import com.bytedance.android.shopping.store.home.slice.ECStoreHeaderInfoSliceConfig;
import com.bytedance.android.shopping.store.slicecard.dto.ShopSliceItemConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Na4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600450Na4 {
    public static final Map<String, ShopSliceItemConfig> LIZ(C600460Na5 c600460Na5) {
        Intrinsics.checkNotNullParameter(c600460Na5, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ECStoreHeaderInfoSliceConfig> map = c600460Na5.LIZ;
        if (map != null) {
            for (Map.Entry<String, ECStoreHeaderInfoSliceConfig> entry : map.entrySet()) {
                ShopSliceItemConfig sliceItemConfig = entry.getValue().getSliceItemConfig();
                if (sliceItemConfig != null) {
                    linkedHashMap.put(entry.getKey(), sliceItemConfig);
                }
            }
        }
        return linkedHashMap;
    }
}
