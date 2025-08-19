package X;

import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import org.json.JSONObject;

/* renamed from: X.0BqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304880BqV {
    public static void LIZ(int i, Room room, String str, String str2) {
        LiveMode liveMode;
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "type", str);
        BaseMonitor.LJIIL(jSONObject, "error_code", i);
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", str2);
        C936910aNa.LJIIIIZZ("ttlive_anchor_close_room", 1, jSONObject);
        if (room.isLiveTypeAudio()) {
            liveMode = LiveMode.AUDIO;
        } else {
            liveMode = LiveMode.VIDEO;
        }
        LiveBroadcastBaseMonitor.LIZ(liveMode, str, i, str2);
    }
}
