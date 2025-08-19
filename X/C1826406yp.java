package X;

import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.06yp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1826406yp {
    public static void LIZ(int i, String str, String str2, HashMap<String, String> map, HashMap<String, Object> map2) throws JSONException {
        if (map == null) {
            map = new HashMap<>();
        }
        for (String str3 : map2.keySet()) {
            if (map2.get(str3) != null) {
                map.put(str3, String.valueOf(map2.get(str3)));
            }
        }
        map.put("follow_action", str2);
        C1862907Bg c1862907Bg = C1862907Bg.LIZ;
        C1862907Bg.LIZLLL("ttlive_follow_result_trace", i, str, map);
        C1862907Bg.LIZJ(i, "ttlive_follow_result_trace", str, map);
    }
}
