package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfoFlexImpl;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AX2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AX2 {
    public static final /* synthetic */ C0AX2 LIZ = new C0AX2();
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
    public static final C21247817yj LJIIL;

    public static C21247817yj LIZ() {
        return LJIIL;
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_unlocked_rank", 1, c260360A2d, null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("enable_season_tab", 11, c260360A2d, null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("rank_info", 2, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.RankSeasonInfo.RankInfo"), new AObjectS15S0000000_5(846));
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("qualify_info", 3, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.RankSeasonInfo.QualifyInfo"), new AObjectS15S0000000_5(864));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("score_info", 6, new C21247617yh("webcast.api.battle.RivalsRecommendResponse.RankSeasonInfo.ScoreInfo"), new AObjectS15S0000000_5(MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE));
        LJFF = c21247917yk5;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk6 = new C21247917yk("rule_scheme", 4, c260390A2g, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("detail_scheme", 9, c260390A2g, null);
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("unlocked_content", 10, c260390A2g, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("season_status", 5, C260330A2a.LIZJ, null);
        LJIIIZ = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("button_text", 7, c260390A2g, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("bg_img", 8, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(899));
        LJIIJJI = c21247917yk11;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk7, c21247917yk3, c21247917yk11, c21247917yk10, c21247917yk9, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IRivalRankSeasonInfoFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.RankSeasonInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        LJIIL = new C21247817yj(IRivalRankSeasonInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
