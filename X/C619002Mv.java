package X;

import android.net.Uri;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C619002Mv {
    public static final JSONObject LIZIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "originalObject.keys()");
        for (String str : SequencesKt___SequencesKt.sorted(SequencesKt__SequencesKt.asSequence(itKeys))) {
            Object obj = jSONObject.get(str);
            if (obj instanceof JSONObject) {
                jSONObject2.put(str, LIZIZ((JSONObject) obj));
            } else {
                jSONObject2.put(str, obj);
            }
        }
        return jSONObject2;
    }

    public static final SortedMap<String, Object> LIZJ(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return new TreeMap();
        }
        TreeMap treeMap = new TreeMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            Object obj = jSONObject.get(it);
            Intrinsics.checkExpressionValueIsNotNull(obj, "get(it)");
            treeMap.put(it, obj);
        }
        return treeMap;
    }

    public static final JSONObject LIZLLL(Map<String, ? extends Object> map) {
        if (map != null) {
            JSONObject jSONObject = new JSONObject();
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            return jSONObject;
        }
        return new JSONObject();
    }

    public static final List<String> LJ(JSONArray jSONArray) {
        if (jSONArray == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = JSONArrayProtectorUtils.getString(jSONArray, i);
            Intrinsics.checkExpressionValueIsNotNull(string, "this@toStringList.getString(i)");
            arrayList.add(string);
        }
        return arrayList;
    }

    public static final SortedMap<String, String> LJFF(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new TreeMap();
        }
        TreeMap treeMap = new TreeMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            treeMap.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
        }
        return treeMap;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final SortedMap<String, AbstractC619202Mx<?>> LJI(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return new TreeMap();
        }
        TreeMap treeMap = new TreeMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "this@toTypedMap.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, key);
            String string = JSONObjectProtectorUtils.getString(jSONObject2, "type");
            Intrinsics.checkExpressionValueIsNotNull(string, "obj.getString(\"type\")");
            Locale locale = Locale.ROOT;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
            String lowerCase = string.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            switch (lowerCase.hashCode()) {
                case -1249586564:
                    if (!lowerCase.equals("variable")) {
                        break;
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        final String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "value");
                        Intrinsics.checkExpressionValueIsNotNull(string2, "obj.getString(\"value\")");
                        treeMap.put(key, new AbstractC619202Mx<String>(string2) { // from class: X.02N1
                        });
                        break;
                    }
                case -1048944393:
                    if (!lowerCase.equals("nested")) {
                        break;
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        final SortedMap<String, AbstractC619202Mx<?>> sortedMapLJI = LJI(JSONObjectProtectorUtils.getJSONObject(jSONObject2, "value"));
                        treeMap.put(key, new AbstractC619202Mx<SortedMap<String, AbstractC619202Mx<?>>>(sortedMapLJI) { // from class: X.02Mw
                        });
                        break;
                    }
                case -892481938:
                    if (!lowerCase.equals("static")) {
                        break;
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        final Object obj = jSONObject2.get("value");
                        Intrinsics.checkExpressionValueIsNotNull(obj, "obj.get(\"value\")");
                        treeMap.put(key, new AbstractC619202Mx<Object>(obj) { // from class: X.02N0
                        });
                        break;
                    }
                case -362445944:
                    if (!lowerCase.equals("pathparam")) {
                        break;
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        String string3 = JSONObjectProtectorUtils.getString(jSONObject2, "value");
                        Intrinsics.checkExpressionValueIsNotNull(string3, "obj.getString(\"value\")");
                        String strOptString = jSONObject2.optString("dataType", "string");
                        Intrinsics.checkExpressionValueIsNotNull(strOptString, "obj.optString(\"dataType\", \"string\")");
                        treeMap.put(key, new C619402Mz(string3, strOptString));
                        break;
                    }
                case 107944136:
                    if (!lowerCase.equals("query")) {
                        break;
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                        String string4 = JSONObjectProtectorUtils.getString(jSONObject2, "value");
                        Intrinsics.checkExpressionValueIsNotNull(string4, "obj.getString(\"value\")");
                        String strOptString2 = jSONObject2.optString("dataType", "string");
                        Intrinsics.checkExpressionValueIsNotNull(strOptString2, "obj.optString(\"dataType\", \"string\")");
                        treeMap.put(key, new C619302My(string4, strOptString2));
                        break;
                    }
            }
        }
        return treeMap;
    }

    public static final String LIZ(String str, Map<String, ? extends Object> map) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue().toString());
            }
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "builder.toString()");
        return string;
    }
}
