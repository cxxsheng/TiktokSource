package com.bytedance.android.live.liveinteract.multiscene;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class TeamFightTeamInfoKt {
    public static final boolean LIZ(TeamFightTeamInfo teamFightTeamInfo) {
        Intrinsics.checkNotNullParameter(teamFightTeamInfo, "<this>");
        if (teamFightTeamInfo.getPlayers() != null) {
            Intrinsics.checkNotNull(teamFightTeamInfo.getPlayers());
            if (!r0.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final String getOwnerId(TeamFightTeamInfo teamFightTeamInfo) {
        Long lValueOf;
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        String str = null;
        if (teamFightTeamInfo != null) {
            lValueOf = Long.valueOf(teamFightTeamInfo.get_ownerId());
            str = teamFightTeamInfo.get_ownerOpenId();
        } else {
            lValueOf = null;
        }
        return companion.userId(lValueOf, str);
    }

    public static final ITeamFightPlayer getFightPlayerById(TeamFightTeamInfo teamFightTeamInfo, String userId) {
        Intrinsics.checkNotNullParameter(teamFightTeamInfo, "<this>");
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (LIZ(teamFightTeamInfo)) {
            List<ITeamFightPlayer> players = teamFightTeamInfo.getPlayers();
            Intrinsics.checkNotNull(players);
            for (ITeamFightPlayer iTeamFightPlayer : players) {
                if (iTeamFightPlayer != null && Intrinsics.areEqual(iTeamFightPlayer.getUserIdString(), userId)) {
                    return iTeamFightPlayer;
                }
            }
            return null;
        }
        return null;
    }
}
