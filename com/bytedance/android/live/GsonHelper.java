package com.bytedance.android.live;

import X.C0E5W;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public class GsonHelper {
    public static final Map<Class<?>, Map<String, String>> LIZ = new HashMap();

    public static Gson get() {
        return C0E5W.LIZIZ;
    }

    static {
        LIZIZ(Object.class, "user_infos", "open_user_infos");
        LIZIZ(Object.class, "anchor_info_map", "open_anchor_info_map");
        LIZIZ(Object.class, "anchor_effect_map", "open_anchor_effect_map");
        LIZIZ(Object.class, "mic_dress_info", "open_mic_dress_info");
        LIZIZ(Object.class, "user_id_to_score", "user_open_id_to_score");
        LIZIZ(Object.class, "user_armies_map", "open_user_armies_map");
        LIZIZ(Object.class, "grade_changes", "open_grade_changes");
    }

    public static List LIZ(Class cls, String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            Iterator<JsonElement> it = GsonProtectorUtils.parse(C0E5W.LIZLLL, str).getAsJsonArray().iterator();
            while (it.hasNext()) {
                arrayList.add(GsonProtectorUtils.fromJson(C0E5W.LIZJ, it.next(), cls));
            }
        }
        return arrayList;
    }

    public static synchronized void LIZIZ(Class<?> cls, String str, String str2) {
        HashMap map = (HashMap) LIZ;
        Map map2 = (Map) map.get(cls);
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(str2, str);
        map.put(cls, map2);
    }
}
