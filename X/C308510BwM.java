package X;

import android.view.View;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.ITeamFightPlayer;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308510BwM {
    public static final boolean LJ() {
        return LJI(null);
    }

    public static final int LIZLLL(int i) {
        if ((i - 1) % 4 < 2) {
            return 1;
        }
        return 2;
    }

    public static final boolean LJFF(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        if (iLinkMicTeamFightInfo == null) {
            TeamFightContext.j.getClass();
            iLinkMicTeamFightInfo = C306630BtK.LIZIZ();
            if (iLinkMicTeamFightInfo == null) {
                return false;
            }
        }
        if (iLinkMicTeamFightInfo.getTeamBattleType() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJI(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        if (iLinkMicTeamFightInfo == null) {
            TeamFightContext.j.getClass();
            iLinkMicTeamFightInfo = C306630BtK.LIZIZ();
            if (iLinkMicTeamFightInfo == null) {
                return false;
            }
        }
        if (iLinkMicTeamFightInfo.getTeamBattleType() == 2) {
            return true;
        }
        return false;
    }

    public static final int LJII(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    public static final TeamFightTeamInfo LIZ(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        List<TeamFightTeamInfo> teamInfos;
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        if (iLinkMicTeamFightInfo.getTeamInfos() != null && ((teamInfos = iLinkMicTeamFightInfo.getTeamInfos()) == null || !teamInfos.isEmpty())) {
            if (iLinkMicTeamFightInfo.getFightType() == 1) {
                List<TeamFightTeamInfo> teamInfos2 = iLinkMicTeamFightInfo.getTeamInfos();
                Intrinsics.checkNotNull(teamInfos2);
                for (TeamFightTeamInfo teamFightTeamInfo : teamInfos2) {
                    if (teamFightTeamInfo != null && teamFightTeamInfo.getTeamId() == 2) {
                        return teamFightTeamInfo;
                    }
                }
            } else if (iLinkMicTeamFightInfo.getFightType() == 2) {
                List<TeamFightTeamInfo> teamInfos3 = iLinkMicTeamFightInfo.getTeamInfos();
                Intrinsics.checkNotNull(teamInfos3);
                for (TeamFightTeamInfo teamFightTeamInfo2 : teamInfos3) {
                    if (teamFightTeamInfo2 != null && teamFightTeamInfo2.getTeamId() != C309430Bxq.LJJJJZ()) {
                        return teamFightTeamInfo2;
                    }
                }
            }
        }
        return null;
    }

    public static final TeamFightTeamInfo LJIIIIZZ(ILinkMicTeamFightInfo iLinkMicTeamFightInfo) {
        Intrinsics.checkNotNullParameter(iLinkMicTeamFightInfo, "<this>");
        if (iLinkMicTeamFightInfo.getTeamInfos() != null) {
            List<TeamFightTeamInfo> teamInfos = iLinkMicTeamFightInfo.getTeamInfos();
            if (teamInfos != null && teamInfos.isEmpty()) {
                return null;
            }
            if (iLinkMicTeamFightInfo.getFightType() == 1) {
                List<TeamFightTeamInfo> teamInfos2 = iLinkMicTeamFightInfo.getTeamInfos();
                Intrinsics.checkNotNull(teamInfos2);
                for (TeamFightTeamInfo teamFightTeamInfo : teamInfos2) {
                    if (teamFightTeamInfo != null && teamFightTeamInfo.getTeamId() == 1) {
                        return teamFightTeamInfo;
                    }
                }
                return null;
            }
            if (iLinkMicTeamFightInfo.getFightType() != 2) {
                return null;
            }
            List<TeamFightTeamInfo> teamInfos3 = iLinkMicTeamFightInfo.getTeamInfos();
            Intrinsics.checkNotNull(teamInfos3);
            for (TeamFightTeamInfo teamFightTeamInfo2 : teamInfos3) {
                if (teamFightTeamInfo2 != null && teamFightTeamInfo2.getTeamId() == C309430Bxq.LJJJJZ()) {
                    return teamFightTeamInfo2;
                }
            }
            return null;
        }
        return null;
    }

    public static final int LIZIZ(int i) {
        int size;
        TeamFightTeamInfo teamFightTeamInfo;
        List<Long> positionList;
        List<TeamFightTeamInfo> teamInfos;
        TeamFightTeamInfo teamFightTeamInfo2;
        TeamFightTeamInfo teamFightTeamInfo3;
        List<Long> positionList2;
        TeamFightTeamInfo teamFightTeamInfo4;
        List<TeamFightTeamInfo> teamInfos2;
        TeamFightContext.j.getClass();
        ILinkMicTeamFightInfo iLinkMicTeamFightInfoLIZIZ = C306630BtK.LIZIZ();
        if (iLinkMicTeamFightInfoLIZIZ != null && (teamInfos2 = iLinkMicTeamFightInfoLIZIZ.getTeamInfos()) != null) {
            size = teamInfos2.size();
        } else {
            size = 0;
        }
        if (size < 2 || iLinkMicTeamFightInfoLIZIZ == null) {
            return -1;
        }
        List<TeamFightTeamInfo> teamInfos3 = iLinkMicTeamFightInfoLIZIZ.getTeamInfos();
        if (teamInfos3 != null && (teamFightTeamInfo3 = teamInfos3.get(0)) != null && (positionList2 = teamFightTeamInfo3.getPositionList()) != null && positionList2.contains(Long.valueOf(i))) {
            List<TeamFightTeamInfo> teamInfos4 = iLinkMicTeamFightInfoLIZIZ.getTeamInfos();
            if (teamInfos4 == null || (teamFightTeamInfo4 = teamInfos4.get(0)) == null) {
                return -1;
            }
            return (int) teamFightTeamInfo4.getTeamId();
        }
        List<TeamFightTeamInfo> teamInfos5 = iLinkMicTeamFightInfoLIZIZ.getTeamInfos();
        if (teamInfos5 == null || (teamFightTeamInfo = teamInfos5.get(1)) == null || (positionList = teamFightTeamInfo.getPositionList()) == null || !positionList.contains(Long.valueOf(i)) || (teamInfos = iLinkMicTeamFightInfoLIZIZ.getTeamInfos()) == null || (teamFightTeamInfo2 = teamInfos.get(1)) == null) {
            return -1;
        }
        return (int) teamFightTeamInfo2.getTeamId();
    }

    public static final int LIZJ(String userId) {
        List<TeamFightTeamInfo> teamInfos;
        TeamFightTeamInfo teamFightTeamInfo;
        List<ITeamFightPlayer> players;
        List<ITeamFightPlayer> players2;
        Intrinsics.checkNotNullParameter(userId, "userId");
        TeamFightContext.j.getClass();
        ILinkMicTeamFightInfo iLinkMicTeamFightInfoLIZIZ = C306630BtK.LIZIZ();
        if (iLinkMicTeamFightInfoLIZIZ == null || (teamInfos = iLinkMicTeamFightInfoLIZIZ.getTeamInfos()) == null || (teamFightTeamInfo = (TeamFightTeamInfo) CollectionsKt___CollectionsKt.getOrNull(teamInfos, 0)) == null || (players = teamFightTeamInfo.getPlayers()) == null) {
            return -1;
        }
        Iterator<ITeamFightPlayer> it = players.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getUserIdString(), userId)) {
                TeamFightTeamInfo teamFightTeamInfo2 = (TeamFightTeamInfo) CollectionsKt___CollectionsKt.getOrNull(teamInfos, 0);
                if (teamFightTeamInfo2 == null) {
                    return -1;
                }
                return (int) teamFightTeamInfo2.getTeamId();
            }
        }
        TeamFightTeamInfo teamFightTeamInfo3 = (TeamFightTeamInfo) CollectionsKt___CollectionsKt.getOrNull(teamInfos, 1);
        if (teamFightTeamInfo3 == null || (players2 = teamFightTeamInfo3.getPlayers()) == null) {
            return -1;
        }
        Iterator<ITeamFightPlayer> it2 = players2.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(it2.next().getUserIdString(), userId)) {
                TeamFightTeamInfo teamFightTeamInfo4 = (TeamFightTeamInfo) CollectionsKt___CollectionsKt.getOrNull(teamInfos, 1);
                if (teamFightTeamInfo4 == null) {
                    return -1;
                }
                return (int) teamFightTeamInfo4.getTeamId();
            }
        }
        return -1;
    }
}
