package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.liveinteract.multiscene.TeamFightTeamInfoFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AMA, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMA {
    public static final /* synthetic */ C0AMA LIZ = new C0AMA();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247917yk LJII;
    public static final C21247917yk LJIIIIZZ;
    public static final C21247917yk LJIIIZ;
    public static final C21247917yk LJIIJ;
    public static final C21247917yk LJIIJJI;
    public static final C21247917yk LJIIL;
    public static final C21247917yk LJIILIIL;
    public static final C21247917yk LJIILJJIL;
    public static final C21247917yk LJIILL;
    public static final C21247817yj LJIILLIIL;

    public static C21247817yj LIZ() {
        return LJIILLIIL;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("team_id", 1, c0a2z, null);
        LIZIZ = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("team_id_str", 9, c260390A2g, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("owner_id", 8, c0a2z, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("owner_open_id", 5000, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("score", 2, c0a2z, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("score_str", 3, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("score_fuzzy", 4, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("contributors", 5, new C21247617yh("webcast.data.LinkmicTeamfightContributors"), new AObjectS15S0000000_5(35));
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("position_list", 13, new C1607280rop(c0a2z), null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("players", 6, new C1607280rop(new C21247617yh("webcast.data.LinkmicTeamfightPlayer")), new AObjectS15S0000000_5(36));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("bonus_info", 10, new C21247617yh("webcast.data.LinkmicTeamfightBonusInfo"), new AObjectS15S0000000_5(37));
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("is_score_fuzzy", 7, C260360A2d.LIZJ, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("bonus_score", 11, c260390A2g, null);
        LJIILIIL = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("team_contributor_top_list", 12, new C21247617yh("webcast.data.TeamContributorTopList"), new AObjectS15S0000000_5(38));
        LJIILJJIL = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("max_member", 14, c0a2z, null);
        LJIILL = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk4, c21247917yk3, c21247917yk7, c21247917yk10, c21247917yk15, c21247917yk, c21247917yk14, c21247917yk6, c21247917yk5, c21247917yk12, c21247917yk13, c21247917yk8, c21247917yk2, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TeamFightTeamInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicTeamfightTeamInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        LJIILLIIL = new C21247817yj(TeamFightTeamInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
