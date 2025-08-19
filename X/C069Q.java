package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069Q, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, boolean z) {
        String str;
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(j));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_righten", str);
        LIZIZ("livesdk_live_take_high_temperature_degrade_result", map);
    }

    public static void LIZIZ(String eventName, HashMap logMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        logMap.put("event_page", "live_take_detail");
        if (Intrinsics.areEqual("live_take_detail", "live_take_page")) {
            logMap.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            C2359291HGy.LIZLLL().sendLog(eventName, logMap, new Object[0]);
        } else {
            if (!Intrinsics.areEqual("live_take_detail", "live_take_detail")) {
                return;
            }
            C2359291HGy.LIZLLL().sendLog(eventName, logMap, Room.class);
        }
    }
}
