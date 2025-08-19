package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0byO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998170byO {
    public static final ConcurrentHashMap<String, InterfaceC998200byR> LIZ = new ConcurrentHashMap<>();
    public static final Map<String, C998180byP> LIZIZ = new LinkedHashMap();

    public static void LIZLLL(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZ.remove(scene);
        LIZIZ.remove(scene);
    }

    public static C998180byP LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C998180byP c998180byP = (C998180byP) ((LinkedHashMap) LIZIZ).get(scene);
        if (c998180byP == null) {
            return LIZJ(scene);
        }
        return c998180byP;
    }

    public static C998180byP LIZJ(final String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZ.putIfAbsent(scene, new InterfaceC998200byR(scene) { // from class: X.0byQ
            public final HashMap<String, C998210byS> LIZ;

            @Override // X.InterfaceC998200byR
            public final HashMap<String, C998210byS> getData() {
                return this.LIZ;
            }

            @Override // X.InterfaceC998200byR
            public final boolean hasData() {
                return this.LIZ.containsKey("close_type");
            }

            {
                Intrinsics.checkNotNullParameter(scene, "scene");
                this.LIZ = new HashMap<>();
            }

            @Override // X.InterfaceC998200byR
            public final void LIZ(C998210byS mobData) {
                Intrinsics.checkNotNullParameter(mobData, "mobData");
                this.LIZ.put(mobData.LIZ, mobData);
            }
        });
        C998180byP c998180byP = new C998180byP(scene);
        LIZIZ.put(scene, c998180byP);
        return c998180byP;
    }

    public static void LIZ(Object any, String scene) {
        Map map;
        Intrinsics.checkNotNullParameter(any, "any");
        Intrinsics.checkNotNullParameter(scene, "scene");
        InterfaceC998200byR interfaceC998200byR = LIZ.get(scene);
        if (interfaceC998200byR != null) {
            HashMap<String, C998210byS> data = interfaceC998200byR.getData();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C998210byS> entry : data.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            if (any instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) any;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str = (String) entry2.getKey();
                    C998210byS c998210byS = (C998210byS) entry2.getValue();
                    if (!jSONObject.has(str)) {
                        jSONObject.put(str, c998210byS.LIZIZ);
                    } else if (c998210byS.LIZJ) {
                        jSONObject.put(str, c998210byS.LIZIZ);
                    }
                }
                return;
            }
            if (TypeIntrinsics.isMutableMap(any)) {
                if (TypeIntrinsics.isMutableMap(any) && (map = (Map) any) != null) {
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        Object key = entry3.getKey();
                        C998210byS c998210byS2 = (C998210byS) entry3.getValue();
                        if (!map.containsKey(key)) {
                            map.put(key, c998210byS2.LIZIZ.toString());
                        } else if (c998210byS2.LIZJ) {
                            map.put(key, c998210byS2.LIZIZ.toString());
                        }
                    }
                    return;
                }
                return;
            }
            if (any instanceof EventMapBuilder) {
                EventMapBuilder eventMapBuilder = (EventMapBuilder) any;
                for (Map.Entry entry4 : linkedHashMap.entrySet()) {
                    String str2 = (String) entry4.getKey();
                    C998210byS c998210byS3 = (C998210byS) entry4.getValue();
                    if (!eventMapBuilder.containsKey(str2)) {
                        eventMapBuilder.appendParam(str2, c998210byS3.LIZIZ);
                    } else if (c998210byS3.LIZJ) {
                        eventMapBuilder.appendParam(str2, c998210byS3.LIZIZ);
                    }
                }
            }
        }
    }
}
