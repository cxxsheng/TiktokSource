package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06U4, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06U4 {
    @JvmStatic
    public static final void LIZ(Room room, boolean z, Map<String, String> map) {
        Long lValueOf;
        HashMap map2 = new HashMap();
        map2.put("layer_show_page", "live_detail");
        map2.put("event_page", "live_detail");
        String ownerUserIdString = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        map2.put("room_id", String.valueOf(lValueOf));
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        }
        map2.put("anchor_id", String.valueOf(ownerUserIdString));
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            if (map != null) {
                map2.putAll(map);
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_click_trans_layer", map2, C274780Aj3.class, Room.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0179  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r13, com.bytedance.ies.sdk.widgets.DataCenter r14, java.util.Map<java.lang.String, java.lang.String> r15, boolean r16, java.util.Map<java.lang.String, java.lang.String> r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C06U4.LIZIZ(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.ies.sdk.widgets.DataCenter, java.util.Map, boolean, java.util.Map):void");
    }
}
