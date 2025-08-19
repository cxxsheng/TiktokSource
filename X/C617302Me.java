package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C617302Me {
    public final String LIZ;
    public final String LIZIZ;
    public final SortedMap<String, String> LIZJ;
    public final SortedMap<String, AbstractC617902Mk<?>> LIZLLL;
    public final SortedMap<String, AbstractC617902Mk<?>> LJ;
    public final Map<String, String> LJFF;

    public C617302Me() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hashCode: ");
        sb.append(hashCode());
        sb.append(", url: ");
        sb.append(this.LIZ);
        sb.append(", method: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C617302Me(JSONObject obj) {
        SortedMap<String, String> sortedMapLJFF;
        SortedMap<String, AbstractC617902Mk<?>> sortedMapLJI;
        SortedMap<String, AbstractC617902Mk<?>> sortedMapLJI2;
        Intrinsics.checkNotNullParameter(obj, "obj");
        String strOptString = obj.optString("url");
        Intrinsics.checkNotNullExpressionValue(strOptString, "obj.optString(\"url\")");
        String strOptString2 = obj.optString("method", "GET");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "obj.optString(\"method\", \"GET\")");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strOptString2.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        JSONObject jSONObjectOptJSONObject = obj.optJSONObject("headers");
        if (jSONObjectOptJSONObject != null) {
            sortedMapLJFF = C618202Mn.LJFF(jSONObjectOptJSONObject);
        } else {
            sortedMapLJFF = null;
        }
        JSONObject jSONObjectOptJSONObject2 = obj.optJSONObject("params");
        if (jSONObjectOptJSONObject2 != null) {
            sortedMapLJI = C618202Mn.LJI(jSONObjectOptJSONObject2);
        } else {
            sortedMapLJI = null;
        }
        JSONObject jSONObjectOptJSONObject3 = obj.optJSONObject("data");
        if (jSONObjectOptJSONObject3 != null) {
            sortedMapLJI2 = C618202Mn.LJI(jSONObjectOptJSONObject3);
        } else {
            sortedMapLJI2 = null;
        }
        JSONObject jSONObjectOptJSONObject4 = obj.optJSONObject("extras");
        SortedMap<String, String> sortedMapLJFF2 = jSONObjectOptJSONObject4 != null ? C618202Mn.LJFF(jSONObjectOptJSONObject4) : null;
        this.LIZ = strOptString;
        this.LIZIZ = lowerCase;
        this.LIZJ = sortedMapLJFF;
        this.LIZLLL = sortedMapLJI;
        this.LJ = sortedMapLJI2;
        this.LJFF = sortedMapLJFF2;
    }
}
