package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("enable_top_message_types")
/* renamed from: X.0UVU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVU {
    public static final C0UVU LIZ = new C0UVU();
    public static final Map<String, List<String>> LIZIZ;

    @Group(isDefault = true, value = "默认支持类型")
    public static final Map<String, List<String>> LIZJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("7", CollectionsKt__CollectionsKt.mutableListOf("0", "700", "712", "714", "720"));
        linkedHashMap.put("30", new ArrayList());
        linkedHashMap.put("27", new ArrayList());
        linkedHashMap.put("2", new ArrayList());
        linkedHashMap.put("26", new ArrayList());
        linkedHashMap.put("8", new ArrayList());
        linkedHashMap.put("77", new ArrayList());
        linkedHashMap.put("110", new ArrayList());
        linkedHashMap.put("12", new ArrayList());
        linkedHashMap.put("152", new ArrayList());
        linkedHashMap.put("168", new ArrayList());
        LIZIZ = linkedHashMap;
        LIZJ = linkedHashMap;
    }

    public static boolean LIZ(int i, int i2) {
        Map<String, List<String>> map = (Map) SettingsManager.getInstance().getValueSafely("enable_top_message_types", Map.class, LIZJ);
        if (map == null) {
            map = LIZIZ;
        }
        if (map.isEmpty() || !map.containsKey(String.valueOf(i))) {
            return false;
        }
        List<String> arrayList = map.get(String.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        return arrayList.contains(String.valueOf(i2));
    }
}
