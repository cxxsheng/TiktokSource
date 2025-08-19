package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.TeamPlayJoinMode;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19694011uh {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(C19693911ug c19693911ug) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("user_id", HostProxy.getHostService().getUserService().getCurUserId());
        linkedHashMap.put("promote_game_id", c19693911ug.LIZ);
        linkedHashMap.put("creator_id", c19693911ug.LIZIZ);
        linkedHashMap.put("room_id", c19693911ug.LIZJ);
        return linkedHashMap;
    }

    public static String LIZJ(Integer num) {
        TeamPlayJoinMode.Companion.getClass();
        for (TeamPlayJoinMode teamPlayJoinMode : TeamPlayJoinMode.values()) {
            int type = teamPlayJoinMode.getType();
            if (num != null && type == num.intValue()) {
                int i = C19694111ui.LIZ[teamPlayJoinMode.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        return "pay";
                    }
                    return "";
                }
                return LiveAudienceAvatarConfig.DEFAULT;
            }
        }
        return "";
    }

    public static void LIZ(C19693911ug commonParams, Integer num) {
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        IHostLogService logService = HostProxy.getHostService().getLogService();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZIZ(commonParams));
        linkedHashMap.put("teamplay_status", LIZJ(num));
        logService.logV3("livesdk_cg_teamplay_attendance_failed", linkedHashMap);
    }
}
