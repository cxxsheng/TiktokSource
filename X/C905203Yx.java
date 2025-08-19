package X;

import android.util.LruCache;
import com.GlobalProxyLancet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03Yx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C905203Yx {
    public static final LruCache<Long, Long> LIZ = new LruCache<>(10);

    public static String LIZ() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        Map<Long, Long> mapSnapshot = LIZ.snapshot();
        Intrinsics.checkNotNull(mapSnapshot);
        for (Map.Entry<Long, Long> entry : mapSnapshot.entrySet()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("gid", entry.getKey().toString());
            Long value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            jSONObject2.put("duration", value.longValue());
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("recent_live_info", jSONArray);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 600) {
            return "";
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
