package X;

import com.bytedance.android.live.broadcast.api.model.component.ComponentConfig;
import com.bytedance.android.live.broadcast.api.model.component.ComponentDescription;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0AY3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AY3 {
    public static Map LIZ(String str, Map map) {
        ComponentDescription componentDescription;
        HashMap map2 = new HashMap();
        if (str != null && map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Map<String, ComponentDescription> map3 = ((ComponentConfig) entry.getValue()).componentDescMap;
                if (map3 != null && (componentDescription = map3.get(str)) != null) {
                    map2.put(entry.getKey(), componentDescription);
                }
            }
        }
        return map2;
    }
}
