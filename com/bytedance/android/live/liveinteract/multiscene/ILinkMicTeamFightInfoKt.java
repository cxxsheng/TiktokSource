package com.bytedance.android.live.liveinteract.multiscene;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ILinkMicTeamFightInfoKt {
    public static final boolean isLinkRoomFightInfo(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        if (iLinkMicTeamFightInfo.getFightType() == 2) {
            return true;
        }
        return false;
    }

    public static final boolean isTeamFightInfo(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        if (iLinkMicTeamFightInfo.getFightType() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean useRelativePkBar(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        if (iLinkMicTeamFightInfo.getPkBarStyle() == 2) {
            return true;
        }
        return false;
    }

    public static final String toSimpleString(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamFightInfo{fightId=");
        sb.append(iLinkMicTeamFightInfo.getTeamFightId());
        sb.append(", status=");
        sb.append(iLinkMicTeamFightInfo.getFightStatus());
        sb.append(", duration=");
        sb.append(iLinkMicTeamFightInfo.getDuration());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static final boolean canStartFight(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        if (iLinkMicTeamFightInfo.getTeamInfos() == null) {
            return false;
        }
        List<TeamFightTeamInfo> teamInfos = iLinkMicTeamFightInfo.getTeamInfos();
        Intrinsics.checkNotNull(teamInfos);
        if (teamInfos.size() <= 1) {
            return false;
        }
        List<TeamFightTeamInfo> teamInfos2 = iLinkMicTeamFightInfo.getTeamInfos();
        Intrinsics.checkNotNull(teamInfos2);
        TeamFightTeamInfo teamFightTeamInfo = teamInfos2.get(0);
        Intrinsics.checkNotNull(teamFightTeamInfo);
        if (!TeamFightTeamInfoKt.LIZ(teamFightTeamInfo)) {
            return false;
        }
        List<TeamFightTeamInfo> teamInfos3 = iLinkMicTeamFightInfo.getTeamInfos();
        Intrinsics.checkNotNull(teamInfos3);
        TeamFightTeamInfo teamFightTeamInfo2 = teamInfos3.get(1);
        Intrinsics.checkNotNull(teamFightTeamInfo2);
        if (!TeamFightTeamInfoKt.LIZ(teamFightTeamInfo2)) {
            return false;
        }
        return true;
    }

    public static final List<ITeamFightPlayer> fightPlayers(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        ArrayList arrayList = new ArrayList();
        if (iLinkMicTeamFightInfo.getTeamInfos() != null) {
            List<TeamFightTeamInfo> teamInfos = iLinkMicTeamFightInfo.getTeamInfos();
            Intrinsics.checkNotNull(teamInfos);
            if (!teamInfos.isEmpty()) {
                List<TeamFightTeamInfo> teamInfos2 = iLinkMicTeamFightInfo.getTeamInfos();
                Intrinsics.checkNotNull(teamInfos2);
                for (TeamFightTeamInfo teamFightTeamInfo : teamInfos2) {
                    if (teamFightTeamInfo != null) {
                        List<ITeamFightPlayer> players = teamFightTeamInfo.getPlayers();
                        Intrinsics.checkNotNull(players);
                        for (ITeamFightPlayer iTeamFightPlayer : players) {
                            Intrinsics.checkNotNull(iTeamFightPlayer);
                            iTeamFightPlayer.setServerTeamId(teamFightTeamInfo.getTeamId());
                        }
                        List<ITeamFightPlayer> players2 = teamFightTeamInfo.getPlayers();
                        if (players2 == null) {
                            players2 = new ArrayList<>();
                        }
                        arrayList.addAll(players2);
                    }
                }
            }
        }
        return arrayList;
    }

    public static final ITeamFightPlayer getPlayerByUserId(ILinkMicTeamFightInfo iLinkMicTeamFightInfo, String userId) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        Intrinsics.checkNotNullParameter(userId, "userId");
        for (ITeamFightPlayer iTeamFightPlayer : fightPlayers(iLinkMicTeamFightInfo)) {
            if (iTeamFightPlayer != null && Intrinsics.areEqual(iTeamFightPlayer.getUserIdString(), userId)) {
                return iTeamFightPlayer;
            }
        }
        return null;
    }

    public static final int getUserTeamId(ILinkMicTeamFightInfo iLinkMicTeamFightInfo, String userId) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        Intrinsics.checkNotNullParameter(userId, "userId");
        if (iLinkMicTeamFightInfo.getTeamInfos() != null) {
            List<TeamFightTeamInfo> teamInfos = iLinkMicTeamFightInfo.getTeamInfos();
            Intrinsics.checkNotNull(teamInfos);
            if (!teamInfos.isEmpty()) {
                List<TeamFightTeamInfo> teamInfos2 = iLinkMicTeamFightInfo.getTeamInfos();
                Intrinsics.checkNotNull(teamInfos2);
                for (TeamFightTeamInfo teamFightTeamInfo : teamInfos2) {
                    if (teamFightTeamInfo != null && TeamFightTeamInfoKt.getFightPlayerById(teamFightTeamInfo, userId) != null) {
                        return (int) teamFightTeamInfo.getTeamId();
                    }
                }
            }
        }
        return 0;
    }
}
