package X;

import com.bytedance.android.blender.base.core.util.BlenderFetchUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01z0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C553501z0 {
    public static final C553501z0 LIZ = new C553501z0();
    public static final Map<String, C551901yk> LIZIZ = new LinkedHashMap();

    public static void LIZIZ(String str, String timingKey) {
        C551901yk c551901yk = (C551901yk) ((LinkedHashMap) LIZIZ).get(str);
        if (c551901yk != null) {
            Intrinsics.checkNotNullParameter(timingKey, "timingKey");
            c551901yk.LIZ.put(timingKey, String.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.ArrayList] */
    public static Map LIZ(Map map, JSONObject jSONObject) {
        ?? EmptyList;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectLJIJ;
        JSONObject jSONObjectLJIJ2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rules");
        if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("prefetch_apis")) != null) {
            EmptyList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                EmptyList.add(jSONArrayOptJSONArray.get(i).toString());
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("prefetch_apis");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : EmptyList) {
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(str)) != null) {
                String strOptString = jSONObjectOptJSONObject.optString("url");
                if (strOptString == null) {
                    strOptString = "";
                }
                String strOptString2 = jSONObjectOptJSONObject.optString("method");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                String upperCase = strOptString2.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                Regex regex = BlenderFetchUtil.LIZ;
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("data");
                JSONObject jSONObjectLJIJ3 = null;
                if (map != null) {
                    jSONObjectLJIJ = C337620D5h.LJIJ(map);
                } else {
                    jSONObjectLJIJ = null;
                }
                Map map2 = (Map) BlenderFetchUtil.LIZJ(jSONObjectOptJSONObject4, jSONObjectLJIJ, new JSONObject()).getFirst();
                JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject.optJSONObject("params");
                if (map != null) {
                    jSONObjectLJIJ2 = C337620D5h.LJIJ(map);
                } else {
                    jSONObjectLJIJ2 = null;
                }
                Map map3 = (Map) BlenderFetchUtil.LIZJ(jSONObjectOptJSONObject5, jSONObjectLJIJ2, new JSONObject()).getFirst();
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("headers");
                if (map != null) {
                    jSONObjectLJIJ3 = C337620D5h.LJIJ(map);
                }
                linkedHashMap.put(str, new C1EGM(str, strOptString, upperCase, map2, (Map) BlenderFetchUtil.LIZJ(jSONObjectOptJSONObject6, jSONObjectLJIJ3, new JSONObject()).getFirst(), map3, (Map) null, 192));
            }
        }
        return linkedHashMap;
    }
}
