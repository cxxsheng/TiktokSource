package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07el, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1956807el {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL() {
        HashMap map = new HashMap();
        map.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        C2359291HGy.LIZLLL().sendLog("livesdk_user_screenshift_show", map, Room.class);
    }

    public static void LIZ(String eventType) {
        String str;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual("button", eventType)) {
            eventType = "click";
        } else if (Intrinsics.areEqual("draw", eventType)) {
            eventType = "pull";
        }
        HashMap map = new HashMap();
        map.put("action_type", eventType);
        if (OrientationUtils.LJIIL()) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        map.put("screen_direction", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_close", map, C274780Aj3.class);
    }

    public static void LIZJ(Map logExtra, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        HashMap map = new HashMap();
        if (z) {
            str = "half_to_full";
        } else {
            str = "full_to_half";
        }
        map.put("type", str);
        map.put("is_preview", ProfileManager.VERSION);
        map.putAll(logExtra);
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_turn_full", map, LiveDrawerLog.class, Room.class);
    }

    public static void LIZIZ(String eventType, Map map) {
        String str;
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual("button", eventType)) {
            eventType = "click";
        } else if (Intrinsics.areEqual("draw", eventType)) {
            eventType = "pull";
        }
        HashMap map2 = new HashMap();
        map2.put("action_type", eventType);
        if (OrientationUtils.LJIIL()) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        map2.put("screen_direction", str);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        map2.put("drawer_page", enterFromMerge);
        if (map != null) {
            map2.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_entrance_click", map2, Room.class, C274780Aj3.class);
    }
}
