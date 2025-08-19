package X;

import android.net.Uri;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Asb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280700Asb {
    public static final JSONObject LIZ(JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject2.put(next, jSONObject.get(next));
        }
        return jSONObject2;
    }

    public static final JSONObject LIZJ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        JSONObject jSONObject = new JSONObject();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            jSONObject.put(str, uri.getQueryParameter(str));
        }
        return jSONObject;
    }

    public static final void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        String string;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.has(next) || (string = JSONObjectProtectorUtils.getString(jSONObject, next)) == null || StringsKt__StringsKt.isBlank(string) || z) {
                    jSONObject.putOpt(next, jSONObject2.get(next));
                }
            }
        }
    }
}
