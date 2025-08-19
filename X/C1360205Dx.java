package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Dx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1360205Dx {
    public final Room LIZ;

    public final void LIZIZ() {
        String str;
        Resources resources;
        Configuration configuration;
        HashMap map = new HashMap();
        Room room = this.LIZ;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
            Context contextLJI = C1621630sBy.LJI();
            if (contextLJI != null && (resources = contextLJI.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 1) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("room_orientation", str);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_finish_success", map, Room.class, C274780Aj3.class);
    }

    public final void LIZ(String reason) {
        String str;
        Resources resources;
        Configuration configuration;
        Intrinsics.checkNotNullParameter(reason, "reason");
        HashMap map = new HashMap();
        Room room = this.LIZ;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
        }
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null && (resources = contextLJI.getResources()) != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 1) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        map.put(MiPushCommandMessage.KEY_REASON, reason);
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_finish_fail", map, Room.class, C274780Aj3.class);
    }

    public C1360205Dx(Room room, C2294091Ek8 c2294091Ek8) {
        this.LIZ = room;
    }
}
