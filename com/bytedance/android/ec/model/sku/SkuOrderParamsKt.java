package com.bytedance.android.ec.model.sku;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuOrderParamsKt {
    public static final void mergeJSONObject(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String strOptString = jSONObject2.optString(next);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    jSONObject.put(next, strOptString);
                }
            }
        }
    }
}
