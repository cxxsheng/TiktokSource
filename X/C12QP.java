package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import org.json.JSONObject;

/* renamed from: X.12QP, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12QP {
    public static final C12QP LIZ = new C12QP();
    public static final Map<String, Object> LIZIZ = new LinkedHashMap();

    public final synchronized Map<String, Object> LIZIZ() {
        return LIZIZ;
    }

    public final synchronized void LIZLLL() {
        Map<String, Object> map = LIZIZ;
        map.put("world_id", "");
        map.put("room_id", "");
        map.put("to_user_id", "");
        map.put("conversation_short_id", "");
        map.put("pet_base", new JSONObject());
    }

    public final synchronized Map<String, Object> LIZJ() {
        LinkedHashMap linkedHashMap;
        JSONObject jSONObject;
        Object objOpt;
        Object objOpt2;
        linkedHashMap = new LinkedHashMap();
        Map<String, Object> map = LIZIZ;
        linkedHashMap.putAll(map);
        linkedHashMap.remove("pet_base");
        Object obj = ((LinkedHashMap) map).get("pet_base");
        if (obj instanceof JSONObject) {
            jSONObject = (JSONObject) obj;
        } else {
            jSONObject = null;
        }
        if (jSONObject == null || (objOpt = jSONObject.opt("level")) == null) {
            objOpt = -1;
        }
        linkedHashMap.put("level", objOpt);
        if (jSONObject == null || (objOpt2 = jSONObject.opt("id")) == null) {
            objOpt2 = "";
        }
        linkedHashMap.put("pet_type", objOpt2);
        return linkedHashMap;
    }

    public final synchronized void LIZ(Map<String, ? extends Object> map) {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addCommonParams ");
        sb.append(map);
        LogUtil.LIZ("WorldCommonParams", StringBuilderCache.release(sb));
        if (map != null && !map.isEmpty()) {
            for (String str : map.keySet()) {
                Map<String, Object> map2 = LIZIZ;
                Object obj = map.get(str);
                if (obj == null) {
                    obj = "";
                }
                map2.put(str, obj);
            }
            Lazy lazy2 = LogUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Current common params ");
            sb2.append(LIZIZ);
            LogUtil.LIZ("WorldCommonParams", StringBuilderCache.release(sb2));
        }
    }
}
