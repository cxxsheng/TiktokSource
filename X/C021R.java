package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.021R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021R {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Map<String, ?> LIZ(Map<?, ?> map) {
        if (!map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (!(((Map.Entry) it.next()).getKey() instanceof String)) {
                    return null;
                }
            }
            return map;
        }
        return map;
    }

    public static final List<Object> LIZIZ(JSONArray jSONArray) throws JSONException {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            Object string = jSONArray.get(((IntIterator) it).nextInt());
            if (string instanceof JSONObject) {
                string = LIZJ((JSONObject) string);
            } else if (string instanceof JSONArray) {
                string = LIZIZ((JSONArray) string);
            } else if (!(string instanceof Boolean) && !(string instanceof Integer) && !(string instanceof Long) && !(string instanceof Double) && !(string instanceof String)) {
                string = string.toString();
            }
            arrayList.add(string);
        }
        return arrayList;
    }

    public static final Map<String, Object> LIZJ(JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "keys()");
        Sequence sequenceAsSequence = SequencesKt__SequencesKt.asSequence(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceAsSequence) {
            Object string = jSONObject.get((String) obj);
            if (string instanceof JSONObject) {
                string = LIZJ((JSONObject) string);
            } else if (string instanceof JSONArray) {
                string = LIZIZ((JSONArray) string);
            } else if (!(string instanceof Boolean) && !(string instanceof Integer) && !(string instanceof Long) && !(string instanceof Double) && !(string instanceof String)) {
                string = string.toString();
            }
            linkedHashMap.put(obj, string);
        }
        return linkedHashMap;
    }
}
