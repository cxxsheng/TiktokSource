package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkmicSysKickOutSource;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.AudienceLeaveSourceEnum;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BK6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BK6 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        if (i != AudienceLeaveSourceEnum.AudienceLeave_Kick_Out.getValue() && i != AudienceLeaveSourceEnum.AudienceLeave_Sys_Kick_Out.getValue()) {
            return "audience";
        }
        return "anchor";
    }

    public static String LIZIZ(int i, Integer num) {
        int source = LinkmicSysKickOutSource.LinkmicKickOutSource_ByAudit.getSource();
        if (num != null && num.intValue() == source) {
            return "byaudit";
        }
        int source2 = LinkmicSysKickOutSource.LinkmicKickOutSource_NotInRtc.getSource();
        if (num != null && num.intValue() == source2) {
            return "not_in_rtc";
        }
        int source3 = LinkmicSysKickOutSource.LinkmicKickOutSource_NotInLinker.getSource();
        if (num != null && num.intValue() == source3) {
            return "not_in_linker";
        }
        int source4 = LinkmicSysKickOutSource.LinkmicKickOutSource_UserOutOfPing.getSource();
        if (num != null && num.intValue() == source4) {
            return "user_out_of_ping";
        }
        int source5 = LinkmicSysKickOutSource.LinkmicKickOutSource_CheckAudienceFail.getSource();
        if (num != null && num.intValue() == source5) {
            return "check_audience_fail";
        }
        if (i != AudienceLeaveSourceEnum.AudienceLeave_Kick_Out.getValue() && i != AudienceLeaveSourceEnum.AudienceLeave_Sys_Kick_Out.getValue()) {
            return "audience_initiate";
        }
        return "anchor_initiate";
    }

    public static void LIZLLL(int i, long j, int i2, String toAnchorId, String recommond, String action) {
        Intrinsics.checkNotNullParameter(toAnchorId, "toAnchorId");
        Intrinsics.checkNotNullParameter(recommond, "recommond");
        Intrinsics.checkNotNullParameter(action, "action");
        HashMap map = new HashMap();
        map.put("to_room_id", String.valueOf(j));
        map.put("to_anchor_id", toAnchorId);
        map.put("recommend", recommond);
        map.put("action", action);
        map.put("connection_over_type", LIZ(i));
        map.put("connection_over_type_detail", LIZIZ(i, Integer.valueOf(i2)));
        map.put("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audience_breakpage_room_click", map, IRoom.class, C274780Aj3.class);
    }
}
