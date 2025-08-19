package X;

import android.net.Uri;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C618202Mn {
    public static final String LIZJ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        String string = JSONObjectProtectorUtils.getString(jSONObject, "__callback_id");
        Intrinsics.checkNotNullExpressionValue(string, "this.getString(\"__callback_id\")");
        return string;
    }

    public static final boolean LIZLLL(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        return Intrinsics.areEqual(jSONObject.optString("__type"), "jsb");
    }

    public static final JSONObject LJ(Map<String, ? extends Object> map) throws JSONException {
        if (map == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    public static final SortedMap<String, String> LJFF(JSONObject jSONObject) {
        TreeMap treeMap = new TreeMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            treeMap.put(next, JSONObjectProtectorUtils.getString(jSONObject, next));
        }
        return treeMap;
    }

    public static final JSONObject LIZIZ(JSONObject originalObject) throws JSONException {
        Intrinsics.checkNotNullParameter(originalObject, "originalObject");
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = originalObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "originalObject.keys()");
        for (String str : SequencesKt___SequencesKt.sorted(SequencesKt__SequencesKt.asSequence(itKeys))) {
            Object obj = originalObject.get(str);
            if (obj instanceof JSONObject) {
                jSONObject.put(str, LIZIZ((JSONObject) obj));
            } else {
                jSONObject.put(str, obj);
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final SortedMap<String, AbstractC617902Mk<?>> LJI(JSONObject jSONObject) {
        TreeMap treeMap = new TreeMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "this@toTypedMap.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, key);
            String string = JSONObjectProtectorUtils.getString(jSONObject2, "source");
            Intrinsics.checkNotNullExpressionValue(string, "obj.getString(\"source\")");
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = string.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            switch (lowerCase.hashCode()) {
                case -892481938:
                    if (!lowerCase.equals("static")) {
                        break;
                    } else {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        final Object obj = jSONObject2.get("value");
                        Intrinsics.checkNotNullExpressionValue(obj, "obj.get(\"value\")");
                        treeMap.put(key, new AbstractC617902Mk<Object>(obj) { // from class: X.02Mp
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(obj);
                                Intrinsics.checkNotNullParameter(obj, "value");
                            }
                        });
                        break;
                    }
                case -855399539:
                    if (!lowerCase.equals("globalProps")) {
                        break;
                    } else {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        final String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "value");
                        Intrinsics.checkNotNullExpressionValue(string2, "obj.getString(\"value\")");
                        treeMap.put(key, new AbstractC617902Mk<String>(string2) { // from class: X.02Mo
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(string2);
                                Intrinsics.checkNotNullParameter(string2, "value");
                            }
                        });
                        break;
                    }
                case -423400308:
                    if (!lowerCase.equals("initialProps")) {
                        break;
                    } else {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        final String string3 = JSONObjectProtectorUtils.getString(jSONObject2, "value");
                        Intrinsics.checkNotNullExpressionValue(string3, "obj.getString(\"value\")");
                        treeMap.put(key, new AbstractC617902Mk<String>(string3) { // from class: X.02Mq
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(string3);
                                Intrinsics.checkNotNullParameter(string3, "value");
                            }
                        });
                        break;
                    }
                case 107944136:
                    if (!lowerCase.equals("query")) {
                        break;
                    } else {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        String string4 = JSONObjectProtectorUtils.getString(jSONObject2, "value");
                        Intrinsics.checkNotNullExpressionValue(string4, "obj.getString(\"value\")");
                        treeMap.put(key, new C618102Mm(string4));
                        break;
                    }
            }
        }
        return treeMap;
    }

    public static final String LIZ(String baseUrl, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Uri.Builder builderBuildUpon = Uri.parse(baseUrl).buildUpon();
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue().toString());
            }
        }
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }
}
