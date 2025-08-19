package X;

import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gc2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340031Gc2 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Map<String, Object> LIZ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
            linkedHashMap.put("room_id", liveLocalLifeRoomInfoIl1.getRoomId());
            linkedHashMap.put("anchor_id", liveLocalLifeRoomInfoIl1.getAnchorId());
            linkedHashMap.put("enter_from_merge", liveLocalLifeRoomInfoIl1.getEnterFromMerge());
            linkedHashMap.put("enter_method", liveLocalLifeRoomInfoIl1.getEnterMethod());
            linkedHashMap.put("action_type", liveLocalLifeRoomInfoIl1.getActionType());
            linkedHashMap.put("video_id", liveLocalLifeRoomInfoIl1.getVideoId());
            linkedHashMap.put("request_id", liveLocalLifeRoomInfoIl1.getRequestId());
            linkedHashMap.put("is_anchor", Boolean.valueOf(liveLocalLifeRoomInfoIl1.isAnchor()));
        }
        return linkedHashMap;
    }

    public static void LIZIZ(String uniqueKey, String str, String str2, String str3, String str4, String str5, Map map) {
        String anchorId;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("collect_from", str);
        linkedHashMap.put("from_position", str2);
        linkedHashMap.put("entry_type", str3);
        if (str4 != null) {
            linkedHashMap.put("collect_status", str4);
        }
        if (str5 != null) {
            linkedHashMap.put("collect_status_text", str5);
        }
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            anchorId = liveLocalLifeViewModelLIZ.il1().getAnchorId();
        } else {
            anchorId = null;
        }
        linkedHashMap.put("aweme_user_id", anchorId);
        C2340411Gce.LIZ("live_life_toast_show", linkedHashMap, true);
    }
}
