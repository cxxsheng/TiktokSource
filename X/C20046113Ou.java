package X;

import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.13Ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20046113Ou implements InterfaceC777530UVg<Map<String, InterfaceC1777920wG3<String>>> {
    public C20046313Ow LIZ;
    public volatile Map<String, InterfaceC1777920wG3<String>> LIZIZ;

    public final Map<String, InterfaceC1777920wG3<String>> LIZ() {
        if (this.LIZIZ == null) {
            final Map<String, String> map = new HashMap<>();
            C20046313Ow c20046313Ow = this.LIZ;
            if (c20046313Ow != null) {
                Map<String, String> map2 = c20046313Ow.LIZLLL;
                if (map2 != null) {
                    map = map2;
                } else {
                    JsonObject jsonObject = c20046313Ow.LIZJ;
                    if (jsonObject != null) {
                        map = (Map) C423301e0.LIZ(jsonObject, new TypeToken<Map<String, String>>() { // from class: X.08Az
                        }.getType());
                    }
                }
            }
            this.LIZIZ = new HashMap();
            for (final String str : map.keySet()) {
                ((HashMap) this.LIZIZ).put(str, new InterfaceC1777920wG3() { // from class: X.13P2
                    @Override // X.InterfaceC1777920wG3
                    public final Object get() {
                        return map.get(str);
                    }
                });
            }
        }
        return this.LIZIZ;
    }
}
