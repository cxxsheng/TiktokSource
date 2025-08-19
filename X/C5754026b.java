package X;

import com.bytedance.ies.tools.prefetch.Rule;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.026b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5754026b {
    public final Map<String, Rule> LIZ;

    public C5754026b(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "jsonObject.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, it);
            Intrinsics.checkExpressionValueIsNotNull(jSONObject2, "jsonObject.getJSONObject(it)");
            linkedHashMap.put(it, new Rule(it, jSONObject2));
        }
        this.LIZ = linkedHashMap;
    }
}
