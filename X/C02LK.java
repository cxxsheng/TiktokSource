package X;

import com.bytedance.android.latch.prefetch.internal.PrefetchPartial;
import com.bytedance.android.latch.prefetch.internal.Rule;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.02LK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LK {
    public final String LIZ;
    public final int LIZIZ;
    public final PrefetchPartial LIZJ;
    public final List<Rule> LIZLLL;

    public C02LK() {
        throw null;
    }

    public C02LK(JSONObject config) {
        PrefetchPartial prefetchPartial;
        final JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(config, "config");
        String strOptString = config.optString("version");
        Intrinsics.checkNotNullExpressionValue(strOptString, "config.optString(\"version\")");
        int iOptInt = config.optInt("min_sdk_version");
        if (Intrinsics.areEqual(config.optString("prefetch_partial", "native"), "native")) {
            prefetchPartial = PrefetchPartial.NATIVE;
        } else {
            prefetchPartial = PrefetchPartial.LATCH;
        }
        JSONObject jSONObjectOptJSONObject = config.optJSONObject("native");
        List<Rule> rules = (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("rules")) == null || (rules = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length())), new Function1<Integer, Rule>() { // from class: com.bytedance.android.latch.prefetch.internal.PrefetchConfigKt$toNativePrefetchRules$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Rule invoke(Integer num) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, num.intValue());
                Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(it)");
                return new Rule(jSONObject);
            }
        }))) == null) ? CollectionsKt__CollectionsKt.emptyList() : rules;
        Intrinsics.checkNotNullParameter(prefetchPartial, "prefetchPartial");
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.LIZ = strOptString;
        this.LIZIZ = iOptInt;
        this.LIZJ = prefetchPartial;
        this.LIZLLL = rules;
    }
}
