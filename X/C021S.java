package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonNull;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.021S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021S {
    public static final boolean LIZJ(Collection<? extends Object> collection) {
        boolean z;
        if (collection != null && !collection.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final JSONArray LJI(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static final String LJIIIIZZ(Object obj) {
        try {
            String strLIZJ = C021T.LIZJ(obj);
            Intrinsics.checkNotNull(strLIZJ);
            return strLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ut.jso24", "tjsonstr", "java/lang/Exception", ProfileManager.VERSION);
            String strLIZJ2 = C021T.LIZJ(JsonNull.INSTANCE);
            Intrinsics.checkNotNull(strLIZJ2);
            return strLIZJ2;
        }
    }

    public static final Map<String, Object> LIZ(Map<?, ?> map) {
        Object value;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if ((key instanceof String) && (value = entry.getValue()) != null) {
                linkedHashMap.put(key, value);
            }
        }
        return linkedHashMap;
    }

    public static final JSONObject LJII(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            return new JSONObject(C021T.LIZJ(obj));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ut.jso24", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final List<Object> LJIIIZ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object map = jSONArray.get(i);
            if (map instanceof JSONArray) {
                map = LJIIIZ((JSONArray) map);
            } else if (map instanceof JSONObject) {
                map = JsonExtKt.toMap((JSONObject) map);
            }
            Intrinsics.checkNotNull(map);
            arrayList.add(map);
        }
        return arrayList;
    }

    public static final Map<String, Object> LJIIJ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceAsSequence = SequencesKt__SequencesKt.asSequence(itKeys);
        HashMap map = new HashMap();
        for (Object obj : sequenceAsSequence) {
            Object map2 = jSONObject.get((String) obj);
            if (map2 instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) map2;
                IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArray.length());
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10)), 16));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    Pair pair = new Pair(String.valueOf(iNextInt), jSONArray.get(iNextInt));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                map2 = CollectionsKt___CollectionsKt.toList(JsonExtKt.toMap(new JSONObject(linkedHashMap)).values());
            } else if (map2 instanceof JSONObject) {
                map2 = JsonExtKt.toMap((JSONObject) map2);
            } else if (Intrinsics.areEqual(map2, JSONObject.NULL)) {
                map2 = "";
            }
            map.put(obj, map2);
        }
        return map;
    }

    public static final String LIZIZ(String key, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject.has(key)) {
            return jSONObject.optString(key);
        }
        return null;
    }

    public static final void LJ(JSONObject jSONObject, JSONObject template) throws JSONException {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(template, "template");
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject.isNull(next)) {
                Object obj = jSONObject.get(next);
                if (!template.has(next)) {
                    template.putOpt(next, obj);
                } else {
                    Object obj2 = template.get(next);
                    if ((obj instanceof JSONObject) && (obj2 instanceof JSONObject)) {
                        LJ((JSONObject) obj, (JSONObject) obj2);
                    } else {
                        template.putOpt(next, obj);
                    }
                }
            }
        }
    }

    public static final void LJFF(JSONObject jSONObject, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.jso24", "pual", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LIZLLL(JSONObject jSONObject, JSONObject jSONObject2, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject.has(next) || z) {
                jSONObject.put(next, jSONObject2.get(next));
            }
        }
    }
}
