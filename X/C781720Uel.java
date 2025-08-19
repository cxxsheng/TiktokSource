package X;

import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Uel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781720Uel {
    public final Map<String, Integer> LIZ = new LinkedHashMap();
    public final Map<String, Integer> LIZIZ = new LinkedHashMap();
    public final HashMap<String, LynxInitDataWrapper> LIZJ = new HashMap<>();
    public final HashMap<String, HashMap<String, JSONObject>> LIZLLL = new HashMap<>();
    public int LJ;

    public final int LIZ(int i, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) "disable_recycle", false, 2, (Object) null)) {
            String strValueOf = String.valueOf(i);
            if (((LinkedHashMap) this.LIZIZ).get(strValueOf) == null) {
                Map<String, Integer> map = this.LIZIZ;
                int i2 = this.LJ;
                this.LJ = i2 + 1;
                map.put(strValueOf, Integer.valueOf(i2));
            }
            Object obj = ((LinkedHashMap) this.LIZIZ).get(strValueOf);
            Intrinsics.checkNotNull(obj);
            return ((Number) obj).intValue();
        }
        if (((LinkedHashMap) this.LIZ).get(schema) == null) {
            Map<String, Integer> map2 = this.LIZ;
            int i3 = this.LJ;
            this.LJ = i3 + 1;
            map2.put(schema, Integer.valueOf(i3));
        }
        Object obj2 = ((LinkedHashMap) this.LIZ).get(schema);
        Intrinsics.checkNotNull(obj2);
        return ((Number) obj2).intValue();
    }

    public final void LIZIZ(int i, String key, JSONObject storageData) {
        Set<String> setKeySet;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(storageData, "storageData");
        String strValueOf = String.valueOf(i);
        LynxInitDataWrapper lynxInitDataWrapper = this.LIZJ.get(strValueOf);
        if (this.LIZLLL.get(strValueOf) == null) {
            this.LIZLLL.put(strValueOf, new HashMap<>());
        }
        HashMap<String, JSONObject> map = this.LIZLLL.get(strValueOf);
        if (map != null) {
            map.put(key, storageData);
        }
        HashMap<String, JSONObject> map2 = this.LIZLLL.get(strValueOf);
        if (map2 != null && (setKeySet = map2.keySet()) != null) {
            for (String str : setKeySet) {
                if (lynxInitDataWrapper != null) {
                    Intrinsics.checkNotNull(str);
                    HashMap<String, JSONObject> map3 = this.LIZLLL.get(strValueOf);
                    if (map3 != null) {
                        jSONObject = map3.get(str);
                    } else {
                        jSONObject = null;
                    }
                    lynxInitDataWrapper.put(str, jSONObject);
                }
            }
        }
    }
}
