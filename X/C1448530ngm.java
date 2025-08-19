package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.0ngm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448530ngm {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(int i) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_STICKER_EVENT, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZ(Room room, RoomDecoration roomDecoration) {
        if (room == null || roomDecoration == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("room_id", String.valueOf(room.getId()));
        jSONObject.put("live_type", C0C7G.LIZ(room.getStreamType()));
        jSONObject.put("source", "live_take_detail");
        jSONObject.put("sticker_id", String.valueOf(roomDecoration.getId()));
        if (roomDecoration.isTextSticker()) {
            jSONObject.put("sticker_type", "text");
            jSONObject.put("sticker_content", roomDecoration.getContent());
        } else {
            jSONObject.put("sticker_type", "image");
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_SELECT_STICKER, null, null, null);
        c944660aa5LIZJ.LJ = jSONObject;
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LIZJ(Integer num, String str, Throwable th) {
        int iIntValue;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_DECORATION_LIST, null, null, null);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        c944660aa5LIZJ.LJIILIIL(iIntValue);
        c944660aa5LIZJ.LJIIIIZZ(str, "err_msg");
        c944660aa5LIZJ.LJIILL(th);
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
