package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02N3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02N3 {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final SortedMap<String, String> LIZLLL;
    public final SortedMap<String, AbstractC619202Mx<?>> LJ;
    public final SortedMap<String, AbstractC619202Mx<?>> LJFF;
    public final long LJI;
    public final boolean LJII;
    public final Map<String, String> LJIIIIZZ;
    public final Boolean LJIIIZ;

    public C02N3() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hashCode: ");
        sb.append(hashCode());
        sb.append(", ");
        sb.append("url: ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append("method: ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append("expireTimeout: ");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    public C02N3(JSONObject jSONObject) throws JSONException {
        SortedMap<String, String> sortedMapLJFF;
        SortedMap<String, AbstractC619202Mx<?>> sortedMapLJI;
        SortedMap<String, AbstractC619202Mx<?>> sortedMapLJI2;
        SortedMap<String, String> sortedMapLJFF2;
        String strOptString = jSONObject.optString("url");
        Intrinsics.checkExpressionValueIsNotNull(strOptString, "obj.optString(\"url\")");
        String strOptString2 = jSONObject.optString("method", "GET");
        Intrinsics.checkExpressionValueIsNotNull(strOptString2, "obj.optString(\"method\", \"GET\")");
        Locale locale = Locale.ROOT;
        Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
        String lowerCase = strOptString2.toLowerCase(locale);
        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("headers");
        if (jSONObjectOptJSONObject != null) {
            sortedMapLJFF = C619002Mv.LJFF(jSONObjectOptJSONObject);
        } else {
            sortedMapLJFF = null;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
        if (jSONObjectOptJSONObject2 != null) {
            sortedMapLJI = C619002Mv.LJI(jSONObjectOptJSONObject2);
        } else {
            sortedMapLJI = null;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject3 != null) {
            sortedMapLJI2 = C619002Mv.LJI(jSONObjectOptJSONObject3);
        } else {
            sortedMapLJI2 = null;
        }
        long jOptLong = jSONObject.optLong("expire", -1L) * 1000;
        jOptLong = jOptLong < 0 ? 30000L : jOptLong;
        boolean zOptBoolean = jSONObject.optBoolean("needCommonParams", false);
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("extras");
        if (jSONObjectOptJSONObject4 != null) {
            sortedMapLJFF2 = C619002Mv.LJFF(jSONObjectOptJSONObject4);
        } else {
            sortedMapLJFF2 = null;
        }
        Boolean boolValueOf = Boolean.valueOf(jSONObject.optBoolean("ignore_headers", false));
        this.LIZ = strOptString;
        this.LIZIZ = lowerCase;
        this.LIZJ = null;
        this.LIZLLL = sortedMapLJFF;
        this.LJ = sortedMapLJI;
        this.LJFF = sortedMapLJI2;
        this.LJI = jOptLong;
        this.LJII = zOptBoolean;
        this.LJIIIIZZ = sortedMapLJFF2;
        this.LJIIIZ = boolValueOf;
    }
}
