package X;

import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Chg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324890Chg {
    public static final Map LIZ(String str, String str2, String str3, Map map) {
        Map linkedHashMap;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        String string = ExtensionsKt.getString(linkedHashMap, "action_chain_path", null);
        if (string != null && string.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(str2);
            sb.append(str);
            linkedHashMap.put("action_chain_path", StringBuilderCache.release(sb));
        } else {
            linkedHashMap.put("action_chain_path", str);
        }
        if (str3 != null && str3.length() != 0 && !linkedHashMap.containsKey("action_monitor_id")) {
            linkedHashMap.put("action_monitor_id", str3);
        }
        return linkedHashMap;
    }
}
