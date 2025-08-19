package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleStatsResultFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACT, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ACT {
    public static final /* synthetic */ C0ACT LIZ = new C0ACT();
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
    public static final C21247817yj LJIILIIL;

    public static C21247817yj LIZ() {
        return LJIILIIL;
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("channel_id", 2, c0a2z, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("channel_info", 6, new C21247617yh("webcast.data.ChannelInfo"), new AObjectS15S0000000_5(589));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("battle_settings", 4, new C21247617yh("webcast.data.BattleSettings"), new AObjectS15S0000000_5(607));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("battle_scores", 7, new C1607280rop(new C21247617yh("webcast.data.BattleScore")), new AObjectS15S0000000_5(623));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("battle_armies", 5, new C1607280rop(new C21247617yh("webcast.data.BattleArmy")), new AObjectS15S0000000_5(642));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("skin_type", 11, C260330A2a.LIZJ, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("team_task", 13, new C21247617yh("webcast.data.TeamTask"), new AObjectS15S0000000_5(661));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("team_task_json", 15, C260390A2g.LIZJ, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("skin_config", 20, new C21247617yh("webcast.data.BattleSkinConfig"), new AObjectS15S0000000_5(678));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("breakthrough_info", 21, new C21247617yh("webcast.data.BreakthroughInfo"), new AObjectS15S0000000_5(696));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("rival_anchor_id", 10, c0a2z, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("user_infos", 12, new C1607300ror(c0a2z, new C21247617yh("webcast.data.BattleUserInfo")), new AObjectS15S0000000_5(713));
        LJIIL = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk12, c21247917yk9, c21247917yk8, c21247917yk10, c21247917yk5, c21247917yk3, c21247917yk6, c21247917yk, c21247917yk2, c21247917yk11};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleStatsResultFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.BattleStatsResult.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        LJIILIIL = new C21247817yj(IBattleStatsResultFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
