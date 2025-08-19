package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.discover.commodity.pitaya.model.InsertStatus;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("realtime_push_params_setting")
/* renamed from: X.0UVT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVT {
    public static final List<Integer> LIZ;

    @Group(isDefault = true, value = "即时推端智能参数配置")
    public static final Map<String, Object> LIZIZ;

    public static Map LIZ() {
        ABManager aBManager = ABManager.getInstance();
        Map<String, Object> map = LIZIZ;
        Map map2 = (Map) aBManager.getValueSafely(true, "realtime_push_params_setting", 31744, Map.class, map);
        if (map2 != null) {
            return map2;
        }
        return map;
    }

    public static boolean LIZIZ() {
        InsertStatus insertStatus = C901830ZJi.LIZ;
        if (C901830ZJi.LIZLLL(0, LIZ().get("realtime_push_switch")) != 1) {
            return false;
        }
        return true;
    }

    static {
        List<Integer> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{17, 18, 19});
        LIZ = listListOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("realtime_push_switch", 0);
        linkedHashMap.put("realtime_push_impression_item_size", 10);
        linkedHashMap.put("realtime_push_interact_item_size", 10);
        linkedHashMap.put("realtime_push_lock_position_item_result_type", listListOf);
        LIZIZ = linkedHashMap;
    }
}
