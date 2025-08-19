package X;

import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1425000n4p {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(long j, int i, LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap<String, String> map = new HashMap<>();
        map.put("is_live", String.valueOf(i));
        map.put(Scene.SCENE_SERVICE, "beauty");
        map.put("live_type", "video_live");
        map.put("duration", String.valueOf(System.currentTimeMillis() - j));
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(type).LJII().sendLog("livesdk_performance_anchor_bhv_monitor", map);
    }

    @JvmStatic
    public static final void LIZIZ(String eventName, String eventPage, HashMap logMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        logMap.put("event_page", eventPage);
        if (Intrinsics.areEqual(eventPage, "live_take_page")) {
            logMap.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
            logMap.put("room_id", "");
            C2359291HGy.LIZLLL().sendLog(eventName, logMap, new Object[0]);
            return;
        }
        C2359291HGy.LIZLLL().sendLog(eventName, logMap, Room.class);
    }
}
