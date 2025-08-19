package X;

import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310700Bzt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJ(linkedHashMap, z);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_connection_user_mode_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static void LIZLLL(String requestPage, boolean z) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJ(linkedHashMap, z);
        linkedHashMap.put("request_page", requestPage);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audinece_connection_avatar_model_reset_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static void LIZJ(boolean z, KtvSingMode singMode) {
        String str;
        Intrinsics.checkNotNullParameter(singMode, "singMode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJ(linkedHashMap, z);
        linkedHashMap.put("guest_connection_type", "live_chat");
        int i = C310860C0j.LIZ[singMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "voice";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
        } else {
            str = "avatar";
        }
        linkedHashMap.put("selection", str);
        if (singMode == KtvSingMode.DIGIT_AVATAR) {
            linkedHashMap.put("is_new_avatar_user", "0");
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audinece_connection_set_mode_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }

    public static void LJ(Map map, boolean z) {
        boolean z2;
        String str;
        int iLJ = C309430Bxq.LJ();
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNull(currentUserIdStr);
        List<KtvMusic> listLJJLIIIJJI = C309430Bxq.LJJLIIIJJI(currentUserIdStr);
        if (listLJJLIIIJJI != null && !listLJJLIIIJJI.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        TalkRoomLogUtils.LJLJLLL(iLJ, map);
        TalkRoomLogUtils.LJLJJI(map, Integer.valueOf(iLJ), !z2);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(iLJ), null, map);
        if (z) {
            str = "anchor";
        } else {
            str = "guest";
        }
        map.put("user_type", str);
    }

    public static void LIZ(String item, boolean z, boolean z2) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJ(linkedHashMap, z);
        if (z2) {
            str = "reset";
        } else {
            str = "panel";
        }
        linkedHashMap.put("request_page", str);
        linkedHashMap.put("avatar_selection", item);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audinece_connection_avatar_set_mode_click", linkedHashMap, C274780Aj3.class, IRoom.class);
    }
}
