package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;

/* renamed from: X.0Zry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917310Zry {
    public static HashMap LIZ(Room room) {
        if (room == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        boolean z = true;
        if (room.roomLayout != 1) {
            z = false;
        }
        if (z) {
            map.put("live_type", "game");
            return map;
        }
        if (room.isLiveTypeAudio()) {
            map.put("live_type", "voice_live");
            return map;
        }
        if (room.isThirdParty) {
            map.put("live_type", "thirdparty");
            return map;
        }
        map.put("live_type", "video_live");
        return map;
    }
}
