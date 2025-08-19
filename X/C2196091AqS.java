package X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* renamed from: X.1AqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196091AqS {
    public static HashMap LIZ(HashMap map, C2196101AqT c2196101AqT) {
        String str;
        String str2;
        if (c2196101AqT != null && (((str = c2196101AqT.LIZ) != null && str.length() != 0) || ((str2 = c2196101AqT.LIZIZ) != null && str2.length() != 0))) {
            if (map == null) {
                map = new HashMap();
            }
            String str3 = c2196101AqT.LIZ;
            if (str3 != null) {
                map.put("pop_song_id", str3);
            }
            String str4 = c2196101AqT.LIZIZ;
            if (str4 != null) {
                map.put("pop_song_type", str4);
            }
            List<String> list = c2196101AqT.LIZJ;
            if (list != null) {
                JSONArray jSONArray = new JSONArray();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                map.put("recommend_songs", jSONArray.toString());
                return map;
            }
        }
        return map;
    }
}
