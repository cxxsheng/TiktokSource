package X;

import com.bytedance.android.livesdk.log.ContextTraceLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308860Bwv implements InterfaceC2359281HGx {
    public static final C308860Bwv a = new C308860Bwv();
    public static final ContextTraceLogger b = new ContextTraceLogger("MultiLinkDynamicLogInjector", null);
    public static final Map<String, Map<String, String>> c = new LinkedHashMap();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
        b.d("removed");
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
        b.d("added");
    }

    public final void LIZ(Map<String, ? extends Map<String, String>> map) {
        if (map == null) {
            return;
        }
        for (Map.Entry<String, ? extends Map<String, String>> entry : map.entrySet()) {
            String key = entry.getKey();
            Map<String, String> value = entry.getValue();
            Map<String, Map<String, String>> map2 = c;
            Map map3 = (Map) ((LinkedHashMap) map2).get(key);
            if (map3 != null) {
                for (Map.Entry<String, String> entry2 : value.entrySet()) {
                    map3.put(entry2.getKey(), entry2.getValue());
                }
            } else {
                map2.put(key, value);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        Map map;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, Map<String, String>> map2 = c;
        if (map2.containsKey(eventName) && (map = (Map) ((LinkedHashMap) map2).get(eventName)) != null) {
            for (Map.Entry entry : map.entrySet()) {
                params.put(entry.getKey(), entry.getValue());
            }
        }
    }
}
