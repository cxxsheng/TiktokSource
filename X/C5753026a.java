package X;

import com.bytedance.ies.tools.prefetch.Rule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.026a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5753026a {
    public final Map<String, List<Rule>> LIZ;

    public C5753026a(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "rulesObj.keys()");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object objOpt = jSONObject.opt(key);
            if (objOpt instanceof JSONObject) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                linkedHashMap.put(key, CollectionsKt__CollectionsKt.mutableListOf(new Rule(key, (JSONObject) objOpt)));
            } else if (objOpt instanceof JSONArray) {
                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = (JSONArray) objOpt;
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new Rule(key, jSONObjectOptJSONObject));
                    }
                }
                linkedHashMap.put(key, arrayList);
            }
        }
        this.LIZ = linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.util.List<java.lang.String>, java.util.SortedMap<java.lang.String, java.lang.String>> LIZ(java.lang.String r6, com.bytedance.ies.tools.prefetch.UriWrapper r7) {
        /*
            r5 = this;
            java.lang.String r1 = r7.LJ
            java.util.Map<java.lang.String, java.util.List<com.bytedance.ies.tools.prefetch.Rule>> r0 = r5.LIZ
            boolean r0 = r0.containsKey(r1)
            r4 = 0
            if (r0 == 0) goto L31
            java.util.Map<java.lang.String, java.util.List<com.bytedance.ies.tools.prefetch.Rule>> r0 = r5.LIZ
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
        L13:
            if (r0 == 0) goto L74
        L15:
            java.util.Iterator r2 = r0.iterator()
        L19:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r2.next()
            com.bytedance.ies.tools.prefetch.Rule r0 = (com.bytedance.ies.tools.prefetch.Rule) r0
            java.util.List r1 = r0.LIZ(r6, r7)
            if (r1 == 0) goto L19
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r1, r4)
            return r0
        L31:
            android.net.Uri r2 = r7.LIZIZ()
            java.lang.String r1 = r2.getPath()
            if (r1 == 0) goto L46
            java.util.Map<java.lang.String, java.util.List<com.bytedance.ies.tools.prefetch.Rule>> r0 = r5.LIZ
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L46
            goto L15
        L46:
            java.lang.String r3 = r2.getPath()
            if (r3 != 0) goto L4e
            java.lang.String r3 = ""
        L4e:
            r2 = 47
            r0 = 0
            r1 = 2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r2, r0, r1, r4)
            if (r0 == 0) goto L65
            java.lang.String r1 = kotlin.text.StringsKt.substringBeforeLast$default(r3, r2, r4, r1, r4)
        L5c:
            java.util.Map<java.lang.String, java.util.List<com.bytedance.ies.tools.prefetch.Rule>> r0 = r5.LIZ
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            goto L13
        L65:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L5c
        L74:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C5753026a.LIZ(java.lang.String, com.bytedance.ies.tools.prefetch.UriWrapper):kotlin.Pair");
    }
}
