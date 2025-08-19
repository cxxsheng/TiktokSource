package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409760FvH {
    public static Set<String> LIZ;
    public static String LIZIZ;

    public static String LIZ(String str) {
        JSONObject jSONObjectLIZJ = LIZJ(str);
        String strOptString = jSONObjectLIZJ.optString("effectPath");
        String str2 = LIZIZ;
        if (str2 == null) {
            str2 = "";
        }
        if (strOptString != null && strOptString.length() != 0 && StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "7051300f8518e3e90bc1e4a3b7423932", false, 2, (Object) null) && str2.length() != 0) {
            jSONObjectLIZJ.put("effectPath", str2);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
        }
        return str;
    }

    public static Pair LIZIZ(String str) {
        JSONObject jSONObjectLIZJ = LIZJ(str);
        jSONObjectLIZJ.remove("poiAbtestKey");
        return new Pair(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ), Float.valueOf((float) (0.7d / jSONObjectLIZJ.optDouble("lineMaxWidth", 0.7d))));
    }

    public static JSONObject LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.int3.p.eff37", "strtjsonob", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static String LJ(String str, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.isEmpty()) {
            return str;
        }
        JSONObject jSONObjectLIZJ = LIZJ(str);
        for (Map.Entry entry : map.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                jSONObjectLIZJ.put(str2, value);
            } else {
                jSONObjectLIZJ.remove(str2);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
    }

    public static String LIZLLL(Object obj, String str, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LJ(str, MapsKt__MapsKt.hashMapOf(TuplesKt.to(key, obj)));
    }
}
