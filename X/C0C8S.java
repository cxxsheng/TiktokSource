package X;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;

/* renamed from: X.0C8S, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C8S {
    public static void LIZ(int i, Context context) {
        boolean zIsWiredHeadsetOn = ((AudioManager) context.getSystemService("audio")).isWiredHeadsetOn();
        HashMap map = new HashMap();
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            map.put("room_id", currentRoom.getIdStr());
        }
        C936910aNa.LJII("ttlive_linkmic_wireheadset_state", (i * 10) + (zIsWiredHeadsetOn ? 1 : 0), map);
    }
}
