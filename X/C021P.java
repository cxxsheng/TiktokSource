package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import org.json.JSONArray;
import org.json.JSONObject;

@NoCache
@SettingsKey("search_middle_na_mode_config")
/* renamed from: X.021P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021P {

    @Group(isDefault = true, value = "默认")
    public static final Map<String, Object> LIZ = MapsKt__MapsKt.emptyMap();

    public static BigDecimal LIZIZ(Number number) {
        if (number instanceof BigDecimal) {
            return (BigDecimal) number;
        }
        if (!(number instanceof Integer) && !(number instanceof Long) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Float) {
                return new BigDecimal(String.valueOf(number.floatValue()));
            }
            if (number instanceof Double) {
                return new BigDecimal(String.valueOf(number.doubleValue()));
            }
            if (number instanceof BigInteger) {
                return new BigDecimal((BigInteger) number);
            }
            return new BigDecimal(number.toString());
        }
        return new BigDecimal(number.toString());
    }

    public static boolean LIZJ(JSONArray jSONArray) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)).getAsJsonObject();
                for (String str : asJsonObject.keySet()) {
                    if (!LIZ(asJsonObject.get(str), ConfigCenter.getInstance().getValueByKey(str, false))) {
                        break;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean LIZ(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 == null || obj.getClass() != obj2.getClass()) {
                return false;
            }
            if (obj instanceof Number) {
                return Intrinsics.areEqual(LIZIZ((Number) obj), LIZIZ((Number) obj2));
            }
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                JSONObject jSONObject2 = (JSONObject) obj2;
                if (jSONObject.length() != jSONObject2.length()) {
                    return false;
                }
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                for (String str : SequencesKt__SequencesKt.asSequence(itKeys)) {
                    if (!jSONObject2.has(str) || !LIZ(jSONObject.get(str), jSONObject2.get(str))) {
                        return false;
                    }
                }
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                JSONArray jSONArray2 = (JSONArray) obj2;
                if (jSONArray.length() != jSONArray2.length()) {
                    return false;
                }
                Iterable iterableUntil = RangesKt___RangesKt.until(0, jSONArray.length());
                if (!(iterableUntil instanceof Collection) || !((Collection) iterableUntil).isEmpty()) {
                    Iterator<Integer> it = iterableUntil.iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((IntIterator) it).nextInt();
                        if (!LIZ(jSONArray.get(iNextInt), jSONArray2.get(iNextInt))) {
                            return false;
                        }
                    }
                }
            } else {
                return Intrinsics.areEqual(obj, obj2);
            }
            return true;
        }
        if (obj == obj2) {
            return true;
        }
        return false;
    }
}
