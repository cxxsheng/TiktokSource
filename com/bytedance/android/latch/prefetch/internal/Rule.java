package com.bytedance.android.latch.prefetch.internal;

import X.C02LL;
import X.C617302Me;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class Rule {
    public final JSONObject LIZ;
    public final Map<String, C617302Me> LIZIZ;
    public final List<C02LL> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.Map<java.lang.String, X.02Me>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map] */
    public Rule(JSONObject json) {
        ?? apis;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(json, "api_path");
        Intrinsics.checkNotNullExpressionValue(jSONObject, "json.getJSONObject(\"api_path\")");
        if (JSONObjectProtectorUtils.getJSONObject(json, "api_path").has("__type")) {
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("apis");
            if (jSONObjectOptJSONObject == null || (apis = MapsKt__MapsJVMKt.mapOf(new Pair("anonymous", new C617302Me(jSONObjectOptJSONObject)))) == 0) {
                apis = MapsKt__MapsKt.emptyMap();
            }
        } else {
            apis = new LinkedHashMap();
            JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("apis");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(key);
                    if (jSONObjectOptJSONObject3 != null) {
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        apis.put(key, new C617302Me(jSONObjectOptJSONObject3));
                    }
                }
            }
        }
        final JSONArray jSONArrayOptJSONArray = json.optJSONArray("conditions");
        List<C02LL> conditions = (jSONArrayOptJSONArray == null || (conditions = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length())), new Function1<Integer, C02LL>() { // from class: com.bytedance.android.latch.prefetch.internal.Rule$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ C02LL invoke(Integer num) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, num.intValue());
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "it.getJSONObject(index)");
                return new C02LL(jSONObject2);
            }
        }))) == null) ? CollectionsKt__CollectionsKt.emptyList() : conditions;
        Intrinsics.checkNotNullParameter(apis, "apis");
        Intrinsics.checkNotNullParameter(conditions, "conditions");
        this.LIZ = jSONObject;
        this.LIZIZ = apis;
        this.LIZJ = conditions;
    }
}
