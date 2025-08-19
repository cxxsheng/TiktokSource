package X;

import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;

/* renamed from: X.0FGR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FGR {
    public static final Map<String, JsonElement> LIZ(JsonObject jsonObject) {
        if (jsonObject != null) {
            ArrayList arrayList = new ArrayList(jsonObject.size());
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                arrayList.add(TuplesKt.to(entry.getKey(), entry.getValue()));
            }
            Map<String, JsonElement> map = MapsKt__MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
