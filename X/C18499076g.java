package X;

import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;

/* renamed from: X.076g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18499076g {
    public static void LIZ(int i, long j, int i2, String str, String str2) {
        HashMap map = new HashMap();
        map.put("error_msg", str);
        map.put("error_code", String.valueOf(i));
        map.put("error_style", "frame_fail");
        map.put("is_vr_machine", VrUtils.LJIIJJI(null));
        if (j > 0) {
            map.put("room_id", String.valueOf(j));
        }
        if (str2 != null) {
            map.put("anchor_id", str2);
        }
        if (i2 != 2) {
            if (i2 != 3) {
                map.put("source_room_type", LiveAudienceAvatarConfig.DEFAULT);
            } else {
                map.put("source_room_type", "vs_video");
            }
        } else {
            map.put("source_room_type", "replay");
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_play_fail", map, new C274780Aj3(), Room.class);
    }
}
