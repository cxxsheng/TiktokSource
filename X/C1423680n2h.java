package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423680n2h {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Sticker sticker, String effectLevel, String interactCount) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(effectLevel, "effectLevel");
        Intrinsics.checkNotNullParameter(interactCount, "interactCount");
        HashMap map = new HashMap();
        map.put("sticker_id", String.valueOf(sticker.getId()));
        map.put("sticker_type", sticker.getStickerType().getTypeName());
        map.put("effect_level", effectLevel);
        map.put("interact_count", interactCount);
        map.put("effect_params", sticker.getInteractRules());
        LIZIZ("livesdk_interact_effect_upgrade", "live_take_detail", map);
    }

    public static void LIZIZ(String eventName, String eventPage, HashMap logMap) {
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
