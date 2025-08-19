package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleDataScoreFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AXG, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXG {
    public static final /* synthetic */ C0AXG LIZ = new C0AXG();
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
    public static final C21247917yk LJIILLIIL;
    public static final C21247917yk LJIIZILJ;
    public static final C21247817yj LJIJ;

    public static C21247817yj LIZ() {
        return LJIJ;
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("is_large_pk_score", 13, c260360A2d, null);
        LIZIZ = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("score", 1, c260330A2a, null);
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("score_blur_text", 15, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("score_relative_text", 12, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("rank_bonus_score", 3, c260330A2a, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("weekly_rank", 4, c260330A2a, null);
        LJI = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("grade", 10, new C21247617yh("webcast.data.BattleStarActivityGrade"), new AObjectS15S0000000_5(498));
        LJII = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("score_relative", 11, c260360A2d, null);
        LJIIIIZZ = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("room_like_trigger", 14, c260360A2d, null);
        LJIIIZ = c21247917yk9;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("battle_rank", 16, c0a2z, null);
        LJIIJ = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("new_score_open", 17, c260360A2d, null);
        LJIIJJI = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("multi_pk_team_score_text", 18, c260390A2g, null);
        LJIIL = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("multi_pk_team_score", 19, c0a2z, null);
        LJIILIIL = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("multi_pk_team_rank", 20, c0a2z, null);
        LJIILJJIL = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("is_multi_pk_relative_text", 21, c260360A2d, null);
        LJIILL = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("score_version", 24, c0a2z, null);
        LJIILLIIL = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("user_id", 2, c0a2z, null);
        LJIIZILJ = c21247917yk17;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk11, c21247917yk15, c21247917yk12, c21247917yk4, c21247917yk10, c21247917yk8, c21247917yk5, c21247917yk2, c21247917yk14, c21247917yk, c21247917yk17, c21247917yk7, c21247917yk3, c21247917yk13, c21247917yk16, c21247917yk6, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleDataScoreFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleScore");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 17);
        LJIJ = new C21247817yj(IBattleDataScoreFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
