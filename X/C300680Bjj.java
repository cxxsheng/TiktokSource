package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveHashTagUseInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;

/* renamed from: X.0Bjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300680Bjj {
    public static void LIZIZ(long j) {
        HashMap map = new HashMap();
        map.put("anchor_id", String.valueOf(j));
        map.put("entrance_type", "live_room");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_challenge_show", map, new C274780Aj3(), Room.class);
    }

    public static void LIZ(String str, long j, String str2, String str3, String str4, LiveHashTagUseInfo liveHashTagUseInfo) {
        HashMap map = new HashMap();
        map.put("anchor_id", String.valueOf(str));
        map.put("room_id", String.valueOf(j));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        map.put("creation_id", str2);
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        map.put("tag_id", str3);
        if (TextUtils.isEmpty(str4)) {
            str4 = "";
        }
        map.put("tag_source", str4);
        if (liveHashTagUseInfo != null) {
            HashMap map2 = new HashMap();
            map2.put("is_recommend_use", LiveHashTagUseInfo.LIZ(liveHashTagUseInfo.a));
            map2.put("is_search_use", LiveHashTagUseInfo.LIZ(liveHashTagUseInfo.b));
            map2.put("is_operation_use", LiveHashTagUseInfo.LIZ(liveHashTagUseInfo.c));
            map2.put("is_self_defined_use", LiveHashTagUseInfo.LIZ(liveHashTagUseInfo.d));
            map2.put("is_db_use", LiveHashTagUseInfo.LIZ(liveHashTagUseInfo.e));
            map2.put("is_challenge_use", LiveHashTagUseInfo.LIZ(liveHashTagUseInfo.f));
            map.putAll(map2);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_tag_use", map, new C274780Aj3(), Room.class);
    }
}
