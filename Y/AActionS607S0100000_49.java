package Y;

import X.C2279001E2d;
import X.C308510BwM;
import X.InterfaceC1162304Zu;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfo;
import com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightPKProgressLayout;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartSessionCache;
import io.reactivex.functions.Action;

/* loaded from: classes46.dex */
public class AActionS607S0100000_49 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public static final void run$4(AActionS607S0100000_49 aActionS607S0100000_49) {
        ((MusicChartSessionCache) aActionS607S0100000_49.l0).LJII().onComplete();
    }

    public static final void run$0(AActionS607S0100000_49 aActionS607S0100000_49) {
        C2279001E2d c2279001E2d = (C2279001E2d) aActionS607S0100000_49.l0;
        ((InterfaceC1162304Zu) c2279001E2d.f.LIZ(c2279001E2d, C2279001E2d.h[1])).setValue(Boolean.FALSE);
    }

    public static final void run$1(AActionS607S0100000_49 aActionS607S0100000_49) {
        C2279001E2d c2279001E2d = (C2279001E2d) aActionS607S0100000_49.l0;
        ((InterfaceC1162304Zu) c2279001E2d.f.LIZ(c2279001E2d, C2279001E2d.h[1])).setValue(Boolean.FALSE);
    }

    public static final void run$2(AActionS607S0100000_49 aActionS607S0100000_49) {
        TeamFightTeamInfo teamFightTeamInfoLJIIIIZZ;
        UtilityKotlinExtentionsKt.LJIJI(((TeamFightPKProgressLayout) aActionS607S0100000_49.l0).u);
        ((TeamFightPKProgressLayout) aActionS607S0100000_49.l0).y.LIZIZ(0);
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = ((TeamFightPKProgressLayout) aActionS607S0100000_49.l0).E;
        if (iLinkMicTeamFightInfo != null && (teamFightTeamInfoLJIIIIZZ = C308510BwM.LJIIIIZZ(iLinkMicTeamFightInfo)) != null) {
            TeamFightPKProgressLayout teamFightPKProgressLayout = (TeamFightPKProgressLayout) aActionS607S0100000_49.l0;
            int score = (int) teamFightTeamInfoLJIIIIZZ.getScore();
            String scoreFuzzy = teamFightTeamInfoLJIIIIZZ.getScoreFuzzy();
            if (scoreFuzzy == null) {
                scoreFuzzy = "";
            }
            teamFightPKProgressLayout.LJIIIIZZ(score, scoreFuzzy, teamFightTeamInfoLJIIIIZZ.getBonusScore());
        }
    }

    public static final void run$3(AActionS607S0100000_49 aActionS607S0100000_49) {
        TeamFightTeamInfo teamFightTeamInfoLIZ;
        UtilityKotlinExtentionsKt.LJIJI(((TeamFightPKProgressLayout) aActionS607S0100000_49.l0).v);
        ((TeamFightPKProgressLayout) aActionS607S0100000_49.l0).y.LIZJ(0);
        ILinkMicTeamFightInfo iLinkMicTeamFightInfo = ((TeamFightPKProgressLayout) aActionS607S0100000_49.l0).E;
        if (iLinkMicTeamFightInfo != null && (teamFightTeamInfoLIZ = C308510BwM.LIZ(iLinkMicTeamFightInfo)) != null) {
            TeamFightPKProgressLayout teamFightPKProgressLayout = (TeamFightPKProgressLayout) aActionS607S0100000_49.l0;
            int score = (int) teamFightTeamInfoLIZ.getScore();
            String scoreFuzzy = teamFightTeamInfoLIZ.getScoreFuzzy();
            if (scoreFuzzy == null) {
                scoreFuzzy = "";
            }
            teamFightPKProgressLayout.LJIIIZ(score, scoreFuzzy, teamFightTeamInfoLIZ.getBonusScore());
        }
    }

    public AActionS607S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
