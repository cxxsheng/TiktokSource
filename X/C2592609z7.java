package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicPlayModeInfoFlexImpl;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09z7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2592609z7 {
    public static final /* synthetic */ C2592609z7 LIZ = new C2592609z7();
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
        C21247917yk c21247917yk = new C21247917yk("guest_battle_info", 2, new C21247617yh("webcast.data.GuestBattleInfo"), new AObjectS15S0000000_5(114));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("teamfight_info", 3, new C21247617yh("webcast.data.LinkmicTeamfightInfo"), new AObjectS15S0000000_5(120));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("normal_paid_linkmic_info", 4, new C21247617yh("webcast.data.NormalPaidLinkmicInfo"), new AObjectS15S0000000_5(122));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("self_discipline_info", 5, new C21247617yh("webcast.data.SelfDisciplineInfo"), new AObjectS15S0000000_5(124));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("screen_cast_info", 6, new C21247617yh("webcast.data.InteractiveScreenCastInfo"), new AObjectS15S0000000_5(125));
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("themed_competition_info", 7, new C21247617yh("webcast.data.ThemedCompetitionInfo"), new AObjectS15S0000000_5(126));
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("chorus_info", 8, new C21247617yh("webcast.data.ChorusInfo"), new AObjectS15S0000000_5(NitaOptAB.OPEN_ALL));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("toast", 1, C260390A2g.LIZJ, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("order_sing_info", 10, new C21247617yh("webcast.data.OrderSingInfoV2"), new AObjectS15S0000000_5(128));
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("linkmic_game_info", 12, new C21247617yh("webcast.data.LinkmicGameInfo"), new AObjectS15S0000000_5(129));
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("star_wish_info", 13, new C21247617yh("webcast.data.LinkmicStarWishInfo"), new AObjectS15S0000000_5(116));
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("enlarge_guest_info", 14, new C21247617yh("webcast.data.EnlargeGuestInfo"), new AObjectS15S0000000_5(118));
        LJIIL = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk8, c21247917yk10, c21247917yk4, c21247917yk9, c21247917yk, c21247917yk7, c21247917yk11, c21247917yk2, c21247917yk5, c21247917yk12};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicPlayModeInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicPlayModeInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        LJIILIIL = new C21247817yj(LinkmicPlayModeInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
