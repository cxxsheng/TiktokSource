package X;

import com.ss.android.ecom.pigeon.user.dto.PigeonParticipatorInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0adS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946750adS {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public static PigeonParticipatorInfo LIZ(JSONObject jsonObject, boolean z) {
        ?? EmptyMap;
        long jLongValue;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JSONObject jSONObjectOptJSONObject = jsonObject.optJSONObject("extend");
        if (jSONObjectOptJSONObject != null) {
            EmptyMap = new LinkedHashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                String strOptString = jSONObjectOptJSONObject.optString(key);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(key)");
                EmptyMap.put(key, strOptString);
            }
        } else {
            EmptyMap = MapsKt__MapsKt.emptyMap();
        }
        String strOptString2 = jsonObject.optString("avatar");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObject.optString(\"avatar\")");
        String strOptString3 = jsonObject.optString("nick");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "jsonObject.optString(\"nick\")");
        String strOptString4 = jsonObject.optString("pigeonId");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "jsonObject.optString(\"pigeonId\")");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString4);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String strOptString5 = jsonObject.optString("participatorBizId");
        Intrinsics.checkNotNullExpressionValue(strOptString5, "jsonObject.optString(\"participatorBizId\")");
        int iOptInt = jsonObject.optInt("participatorRoleType");
        String strOptString6 = jsonObject.optString("groupBizId");
        Intrinsics.checkNotNullExpressionValue(strOptString6, "jsonObject.optString(\"groupBizId\")");
        return new PigeonParticipatorInfo(strOptString2, strOptString3, jLongValue, strOptString5, iOptInt, strOptString6, jsonObject.optInt("groupType"), EmptyMap, z);
    }
}
